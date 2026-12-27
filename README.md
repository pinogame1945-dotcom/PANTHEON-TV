# PANTHEON-TV

TCL Android TV 12向けの軽量ホーム画面。 [zhengnanli/tv-launcher](https://github.com/zhengnanli/tv-launcher) を MIT License に基づき改変した日本語プレビュー版です。元の著作権表示は LICENSE に保持しています。

## v0.1.2
- リモコンの十字キー・決定・長押しでアプリ選択と並び替え。
- 5列の共通ガイドに沿ったレイアウト。画面寸法に合わせて全体を等倍拡縮。
- 初期順はテレビ、YouTube、TVer、Netflix、Prime Video、Lemino、ABEMA、U-NEXT、Disney+、DMM TV、DAZN（インストール済みのみ）。その他は日本語順。手動並び替えは保持。HDMIは入力切替へ集約。
- 日本語の時刻・日付・設定・テレビ入力表示。
- Open-Meteoの天気（東京既定、設定から主要都市を選択、30分ごと更新）。
- Bingの日替わり写真（日本向け）または黒背景。写真は1280×720程度、キャッシュ8枚。
- 日本語システムフォント。Android 12以上。Java/AndroidX、ネイティブライブラリなし。
- 地域指定は市単位。位置情報取得は天気には不要。Wi-Fiは接続状態のみ表示。
- 標準のHOMEロールに対応。純正ホーム・セットアップ・READ_LOGS・アクセシビリティサービス・CEC自動切替には手を加えない。クイック設定はアプリ内から利用可能。HDMI・テレビ入力は機種依存で実機確認が必要。

## インストール（Termux）
Actionsの最新成功ビルドから APK artifact を取得し、ZIPを解凍して Termux のホームディレクトリに置きます。スマホとテレビを同じ信頼できるネットワークに接続し、許可済みADBで以下を実行します。

```sh
adb devices
adb install -r ~/PANTHEON-TV.apk
adb shell am start -n com.pantheon.tv/.HomeActivity
```

### ホームボタンで起動する
インストール後、手動起動とリモコン操作を確認し、現在の純正ホームのコンポーネントを記録する。

```sh
adb shell cmd package resolve-activity --brief --user 0 -a android.intent.action.MAIN -c android.intent.category.HOME
```

表示された純正ホームのコンポーネント（package/activity）を控える。ResolverActivity や No activity found の場合は候補一覧を確認し、純正ホームを特定してから変更する。

```sh
adb shell cmd package set-home-activity --user 0 com.pantheon.tv/.HomeActivity
adb shell input keyevent 3
adb shell cmd package resolve-activity --brief --user 0 -a android.intent.action.MAIN -c android.intent.category.HOME
```

純正ホームへ戻すには、控えた純正コンポーネントを `set-home-activity --user 0` に指定する。機種のファームウェアによりデフォルト変更が制限されている場合がある。純正アプリを無効化・アンインストールする操作は含めない。

### 固定署名（リポジトリ所有者、一度だけ）
Termux で `pkg install gh openssl`、`gh auth login --hostname github.com --git-protocol https --web` を実行し、認証後 `bash scripts/setup-signing.sh` を実行。秘密鍵とパスワードは端末のアプリ専用領域に保存し、Actions Secrets に登録する。公開リポジトリに鍵を入れない。公開の証明書フィンガープリントを Actions Variable に固定するため、署名が異なるビルドは失敗する。設定後は同一鍵で更新できる。以前のランダムなデバッグ署名の APK から切り替える際には一度のみアンインストールが必要。秘密鍵・パスワードは個別に安全にバックアップすること。

## 地域
設定 → 天気の地域（札幌、仙台、東京、さいたま、横浜、名古屋、大阪、広島、福岡、那覇、手動設定）。
手動設定では端末のアプリ専用外部ファイル領域に `config.json` を置き、`lat` と `lon` を指定します。任意で `icsUrls`（HTTPSのカレンダーURL配列）、`unsplashKey`（写真APIキー）も指定可能。公開リポジトリに秘密や実住所を保存しないでください。

## Build
Android SDK 34 / Build Tools 34.0.0 / JDK 17。 `bash build.sh` で APK を生成します。GitHub Actionsも同じスクリプトを実行します。

## License
MIT — Copyright (c) 2026 Zhengnan Li. See LICENSE. 日本語化・設定・軽量化などは PANTHEON-TV の変更です。
Weather: [Open-Meteo](https://open-meteo.com/).
