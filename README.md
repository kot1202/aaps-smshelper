# AAPS SMS Helper

**English** · [简体中文](README.zh-CN.md)

[![Android build](https://github.com/kot1202/aaps-smshelper/actions/workflows/android-build.yml/badge.svg?branch=dev)](https://github.com/kot1202/aaps-smshelper/actions/workflows/android-build.yml)
[![Latest release](https://img.shields.io/github/v/release/kot1202/aaps-smshelper)](https://github.com/kot1202/aaps-smshelper/releases/latest)
[Download a signed APK](https://github.com/kot1202/aaps-smshelper/releases/latest) · [Build and signing setup](docs/android-build.md)

Choose an AAPS command, enter its parameters, and preview the message on Android. The helper opens your SMS app with the recipient and message filled in. You review and send each text yourself.

[Illustrated guide (PDF, Chinese)](docs/guide.pdf) · [GitHub](https://github.com/kot1202/aaps-smshelper) · [Gitee](https://gitee.com/kot1202/ApsSmsHelper) · [AAPS SMS documentation](https://wiki.aaps.app/en/latest/RemoteFeatures/SMSCommands.html)

> **Check PIN compatibility before setup.** This version accepts only a 3-digit PIN. The [current AAPS documentation](https://wiki.aaps.app/en/latest/RemoteFeatures/SMSCommands.html) specifies at least 6 digits. If your AAPS installation uses a longer PIN, this version is incompatible. Do not shorten your PIN or weaken authentication.

## From device selection to a message draft

| ① Check the device and number | ② Choose a command | ③ Review the message |
| :---: | :---: | :---: |
| ![Saved devices](docs/screenshots/Devices.png) | ![Commands grouped by function](docs/screenshots/Commands.png) | ![Blood glucose status query](docs/screenshots/WithoutAuth.png) |

### Send your first query

1. **On the AAPS phone**, enable the SMS Communicator plugin. Authorize the number that the helper phone will use to send messages.
2. **On the helper phone**, tap **Add device** (添加设备). Enter a device name, the AAPS phone number, and the matching PIN. Scan the AAPS authenticator QR code to import the secret, then review and save.
3. **Check the connection.** Tap **Choose command** (选择命令) → **Blood glucose status** (血糖状态). Check that the message reads `BG`, then tap **Send command** (发送命令). In your SMS app, verify the recipient and outgoing SIM, send the message, and wait for a reply.

A successful query confirms two-way SMS communication only. Never test connectivity by sending a command that delivers insulin or suspends the loop.

## Parameters and command help

| Adjust a value | Select a temporary target | Look up a command |
| :---: | :---: | :---: |
| ![Glucose units and adjustable scale](docs/screenshots/Glucose.png) | ![Meal, activity, and low glucose presets](docs/screenshots/Target.png) | ![Help topics in Chinese](docs/screenshots/Help.png) |

- **Values and times.** Swipe the scale, tap plus or minus, or type a value. For an earlier carb entry, select a time between midnight and now on the helper phone. The message carries no date, so check the date and time on the AAPS phone.
- **Bolus amounts.** Standard and extended boluses accept 0.01–50.00 U in 0.01 U increments. Temporary basal rates have separate settings.
- **Command help.** Choose **All commands** (全部命令) for `HELP` or **Profile** (配置文件) for `HELP PROFILE`. Send the query and read the reply in your SMS app.

The screenshots show sample values. The input limits do not determine a safe dose for you or the increments your pump supports.

## When AAPS requests authentication

**Send the command → Wait for the AAPS request → Verify the action and parameters → Send the authentication text → Check the result**

An enabled **Send authentication SMS** (发送认证短信) button means only that the helper opened a command draft. The helper cannot tell whether you sent the text or AAPS executed the command.

Proceed only if the request matches a command you initiated. Return to the console, tap **Send authentication SMS**, then verify the recipient and send the text in your SMS app. If the outcome is unclear, check the AAPS phone before taking further action. Do not resend the command.

## Data and privacy

- Device records stay in a local Room database. The app encrypts PINs and authenticator secrets with a key managed by Android Keystore. Device names and phone numbers remain in plain text in the app’s private database.
- The database is excluded from cloud backup and device transfer. Set up your devices again when changing phones. To revoke access, remove the authorized number in AAPS as well as deleting the local record.
- Scanning a QR code requires camera permission. Authentication texts may remain in your SMS history. Before sharing screenshots or filing an issue, hide phone numbers, QR codes, secrets, PINs, and verification codes.

## Build from source

GitHub Actions builds debug APKs on `dev` and signed APKs on `master`. Only version tags such as `v1.0.0` publish a GitHub Release. Use the APK under **Assets** once the first release is available.

Requires Android 7.0 (API 24) or later. Open the repository root in Android Studio, configure JDK 21 and Android SDK 37.1, sync Gradle, and run the `app` module.

| Platform | Build a debug APK |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat :app:assembleDebug` |
| macOS / Linux | `sh ./gradlew :app:assembleDebug` |

The APK is generated in `app/build/outputs/apk/debug/`.
