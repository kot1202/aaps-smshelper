# AAPS 短信助手

[English](README.md) · **简体中文**

[![Android 构建状态](https://github.com/kot1202/aaps-smshelper/actions/workflows/android-build.yml/badge.svg?branch=dev)](https://github.com/kot1202/aaps-smshelper/actions/workflows/android-build.yml)
[![最新版本](https://img.shields.io/github/v/release/kot1202/aaps-smshelper)](https://github.com/kot1202/aaps-smshelper/releases/latest)
[下载签名 APK](https://github.com/kot1202/aaps-smshelper/releases/latest) · [构建与签名配置](docs/android-build.md)

在 Android 手机上选择 AAPS 命令、填写参数、预览短信。助手把接收号码和正文带到系统短信应用，由你核对并手动发送。

[图解使用指南（PDF）](docs/guide.pdf) · [GitHub](https://github.com/kot1202/aaps-smshelper) · [Gitee](https://gitee.com/kot1202/ApsSmsHelper) · [AAPS 短信通信文档](https://wiki.aaps.app/en/latest/RemoteFeatures/SMSCommands.html)

> **使用前请核对 PIN 长度。** 当前助手仅接受 3 位数字 PIN。[AAPS 最新文档](https://wiki.aaps.app/en/latest/RemoteFeatures/SMSCommands.html)要求至少 6 位。若接收端使用更长的 PIN，当前版本无法匹配，请勿截短 PIN 或降低认证要求。

## 从选择设备到发送短信

| ① 核对设备和号码 | ② 选择中文命令 | ③ 核对短信正文 |
| :---: | :---: | :---: |
| ![远程设备列表](docs/screenshots/Devices.png) | ![按功能分组的命令列表](docs/screenshots/Commands.png) | ![血糖状态查询草稿](docs/screenshots/WithoutAuth.png) |

### 第一次使用

1. **接收端**　在运行 AAPS 的手机上启用短信通信插件，将助手手机实际发送短信的号码加入授权列表。
2. **助手端**　点「添加设备」，填写设备名称、接收端手机号和匹配的 PIN。扫描 AAPS 认证器二维码导入密钥，核对后保存。
3. **查询验证**　点「选择命令」→「血糖状态」，确认正文为 `BG`。点「发送命令」，在系统短信应用中核对收件人和发信 SIM 卡，手动发送并查看回复。

查询成功只能说明短信可以往返。请勿用给药或暂停闭环命令测试连接。

## 参数选择与命令帮助

| 调整数值 | 选择临时目标 | 查询命令用法 |
| :---: | :---: | :---: |
| ![血糖单位切换与刻度尺](docs/screenshots/Glucose.png) | ![进餐、活动和低血糖预设](docs/screenshots/Target.png) | ![中文帮助分组](docs/screenshots/Help.png) |

- **数值与时间**　滑动刻度、点加减或直接输入。补记碳水时，可选助手手机当天零点至当前时刻。短信不带日期，请留意接收端时间。
- **大剂量**　普通和延长大剂量的输入范围均为 0.01–50.00 U，步长 0.01 U。临时基础率单独设置。
- **命令帮助**　选「全部命令」生成 `HELP`，选「配置文件」生成 `HELP PROFILE`。发送后在短信应用中查看回复。

截图为界面示例。输入范围仅用于格式校验，不能用来判断个人适用剂量或泵支持的步长。

## 收到认证请求后

**发送命令 → 等待 AAPS 请求 → 核对操作和参数 → 发送认证短信 → 查看执行结果**

「发送认证短信」按钮点亮只表示助手打开过命令草稿。助手无法判断短信是否发出或命令是否执行。

仅在收到本人发起且内容一致的请求后，返回控制台点「发送认证短信」，再到系统短信应用核对并发送。结果不明时，先在接收端核实，切勿重复发送。

## 数据与隐私

- 设备记录保存在本机 Room 数据库中。PIN 和认证密钥使用 Android Keystore 管理的密钥加密保存。设备名称和手机号以明文保存在应用私有数据库中。
- 数据库不参与系统云备份和设备迁移。换机后需要重新配置。删除本机设备记录后，如需撤销授权，还要在 AAPS 端移除对应号码。
- 扫码导入需要相机权限。认证短信可能留在系统短信会话中。反馈问题时请遮挡手机号、二维码、密钥、PIN 和验证码。

## 从源码构建

GitHub Actions 在 `dev` 构建调试包，在 `master` 构建签名正式包。只有推送 `v1.0.0` 这样的版本标签才会发布 GitHub Release。首次发布后，可在发布页的 **Assets** 下下载 APK。

支持 Android 7.0（API 24）及以上。使用 Android Studio 打开仓库根目录，配置 JDK 21 和 Android SDK 37.1，完成 Gradle 同步后运行 `app` 模块。

| 平台 | 构建调试版 |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat :app:assembleDebug` |
| macOS / Linux | `sh ./gradlew :app:assembleDebug` |

生成的 APK 位于 `app/build/outputs/apk/debug/`。
