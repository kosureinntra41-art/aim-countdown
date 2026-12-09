# aim入試カウントダウン Android版
GitHubのリポジトリに、このZIPの中身を展開して配置します（隠しフォルダ .github も必要）。Actions の Build Android APK を実行し、成功後 Artifacts の aim-countdown-apk をダウンロードして展開します。app-debug.apk を Android 端末で開きインストールします。端末の許可設定が必要な場合があります。デバッグ署名の個人利用版です。Android Studio / Gradle 8.9 でも :app:assembleDebug で生成できます。
この環境では Android SDK がなく、ビルド・実機試験は未実施です。日程は元のHTMLを継承しています。
