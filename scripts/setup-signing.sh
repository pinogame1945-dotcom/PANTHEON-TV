#!/usr/bin/env bash
# Run on the repository owner's Termux or Linux machine. Private files never enter Git.
set -euo pipefail
umask 077
repo="pinogame1945-dotcom/PANTHEON-TV"
dir="$HOME/.config/pantheon-tv"
key="$dir/release.p12"
pass="$dir/signing-password"
command -v gh >/dev/null || { echo "Install gh first."; exit 1; }
command -v openssl >/dev/null || { echo "Install openssl first."; exit 1; }
gh auth status --hostname github.com >/dev/null 2>&1 || {
    echo "Run: gh auth login --hostname github.com --git-protocol https --web"
    exit 1
}
mkdir -p "$dir"
chmod 700 "$dir"
names="$(gh secret list --repo "$repo" | awk '{print $1}')"
remote_fp="$(gh variable list --repo "$repo" | awk '$1=="SIGNING_CERT_SHA256"{print $2}')"
if [[ -e "$key" || -e "$pass" ]]; then
    [[ -s "$key" && -s "$pass" ]] || { echo "Incomplete local key backup; stop."; exit 1; }
else
    if grep -qx 'SIGNING_KEYSTORE_BASE64' <<< "$names" || grep -qx 'SIGNING_PASSWORD' <<< "$names" || [[ -n "$remote_fp" ]]; then
        echo "A signing configuration already exists remotely. Restore its local backup instead of generating another key."
        exit 1
    fi
    tmp="$(mktemp -d "$dir/.setup.XXXXXXXX")"
    trap 'rm -rf "$tmp"' EXIT
    openssl rand -hex 32 > "$tmp/password"
    openssl req -new -x509 -newkey rsa:3072 -sha256 -days 10000 -nodes \
        -subj "/CN=PANTHEON-TV Release" -keyout "$tmp/private.pem" -out "$tmp/cert.pem" 2>/dev/null
    openssl pkcs12 -export -name pantheon-tv -inkey "$tmp/private.pem" -in "$tmp/cert.pem" \
        -out "$tmp/release.p12" -passout "file:$tmp/password"
    mv "$tmp/release.p12" "$key"
    mv "$tmp/password" "$pass"
    rm -rf "$tmp"
    trap - EXIT
fi
chmod 600 "$key" "$pass"
fp="$(openssl pkcs12 -in "$key" -clcerts -nokeys -passin "file:$pass" | openssl x509 -noout -fingerprint -sha256 | cut -d= -f2 | tr -d ':' | tr '[:upper:]' '[:lower:]')"
[[ "$fp" =~ ^[0-9a-f]{64}$ ]] || { echo "Could not read certificate."; exit 1; }
if [[ -n "$remote_fp" && "$remote_fp" != "$fp" ]]; then
    echo "Local key does not match the repository's pinned certificate. Refusing to rotate it."
    exit 1
fi
# Values travel to GitHub as Actions secrets; no output contains the private key/password.
base64 -w0 "$key" | gh secret set SIGNING_KEYSTORE_BASE64 --repo "$repo"
printf '%s' "$(cat "$pass")" | gh secret set SIGNING_PASSWORD --repo "$repo"
gh variable set SIGNING_CERT_SHA256 --repo "$repo" --body "$fp"
echo "Fixed signing certificate: $fp"
echo "Back up the two files in $dir privately. The password and keystore must both be retained."
gh workflow run build.yml --repo "$repo" --ref main
echo "Signed build requested."
