# PANTHEON-TV

TCL Android TV 12向けの軽量ホーム画面。 [zhengnanli/tv-launcher](https://github.com/zhengnanli/tv-launcher) を MIT License に基づき改変した日本語プレビュー版です。元の著作権表示は LICENSE に保持しています。

## プレビュー v0.1.1
- リモコンの十字キー・決定・長押しでアプリ選択と並び替え。
- 5列の共通ガイドに沿ったレイアウト。画面寸法に合わせて全体を等倍拡縮。
- 初期順はテレビ、YouTube、TVer、Netflix、Prime Video、Lemino、ABEMA、U-NEXT、Disney+、DMM TV、DAZN（インストール済みのみ）。その他は日本語順。手動並び替えは保持。HDMIは入力切替へ集約。
- 日本語の時刻・日付・設定・テレビ入力表示。
- Open-Meteoの天気（東京既定、設定から主要都市を選択、30分ごと更新）。
- Bingの日替わり写真（日本向け）または黒背景。写真は1280×720程度、キャッシュ8枚。
- 日本語システムフォント。Android 12以上。Java/AndroidX、ネイティブライブラリなし。
- 地域指定は市単位。位置情報取得は天気には不要。Wi-Fiは接続状態のみ表示。
- 純正ホーム置換・READ_LOGS・アクセシビリティサービス・CEC自動切替はプレビューで除外。クイック設定はアプリ内から利用可能。HDMI・テレビ入力は機種依存で実機確認が必要。

## インストール（Termux）
Actionsの最新成功ビルドから APK artifact を取得し、ZIPを解凍して Termux のホームディレクトリに置きます。スマホとテレビを同じ信頼できるネットワークに接続し、許可済みADBで以下を実行します。

```sh
adb devices
adb install -r ~/PANTHEON-TV.apk
adb shell am start -n com.pantheon.tv/.HomeActivity
```

純正ホームに戻る：リモコンのホームボタン。削除：`adb uninstall com.pantheon.tv`。

署名用シークレット未設定時はCIごとにデバッグ鍵が変わるため、更新時は旧APKのアンインストールが必要になる場合があります。

## 地域
設定 → 天気の地域（札幌、仙台、東京、さいたま、横浜、名古屋、大阪、広島、福岡、那覇、手動設定）。
手動設定では端末のアプリ専用外部ファイル領域に `config.json` を置き、`lat` と `lon` を指定します。任意で `icsUrls`（HTTPSのカレンダーURL配列）、`unsplashKey`（写真APIキー）も指定可能。公開リポジトリに秘密や実住所を保存しないでください。

## Build
Android SDK 34 / Build Tools 34.0.0 / JDK 17。 `bash build.sh` で APK を生成します。GitHub Actionsも同じスクリプトを実行します。

## License
MIT — Copyright (c) 2026 Zhengnan Li. See LICENSE. 日本語化・設定・軽量化などは PANTHEON-TV の変更です。
Weather: [Open-Meteo](https://open-meteo.com/).
