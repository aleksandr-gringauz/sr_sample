# sr_sample

## Configure Datadog credentials

Add your Datadog `client_token` and RUM `application_id` to `local.properties` at
the project root (the same file that holds `sdk.dir`):

```properties
dd_client_token=pubXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
dd_rum_application_id=XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX
```

`local.properties` is git-ignored. Values are exposed to the app via
`BuildConfig.DD_CLIENT_TOKEN` / `BuildConfig.DD_RUM_APPLICATION_ID`.

## Build

```sh
./gradlew :app:assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Install & run

With a device/emulator connected:

```sh
./gradlew :app:installDebug
adb shell am start -n com.example.sr_sample/.MainActivity
```

Or open the project in Android Studio and run the `app` configuration.
