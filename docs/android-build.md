# Android APK builds · 自动打包

[GitHub Actions](https://github.com/kot1202/aaps-smshelper/actions/workflows/android-build.yml) · [Releases](https://github.com/kot1202/aaps-smshelper/releases) · [Workflow](../.github/workflows/android-build.yml)

| 触发方式 / Trigger | 产物 / Output | GitHub Release |
| --- | --- | --- |
| Push to `dev` | Debug APK | — |
| Push to `master` | Signed APK | — |
| Run workflow | Debug / Signed APK on `master` | — |
| Push tag `v1.0.0` | `AAPS-SMS-Helper-v1.0.0.apk` | 自动生成发布说明 / Generated notes |

## 首次配置

1. 在 GitHub 仓库的 **Settings → Environments** 创建 `android-release`。选择 **Selected branches and tags**，分别添加分支 `master` 和标签 `v*`。限制这两类引用的写入权限。需要人工审核时，可启用环境审批。
2. 在该环境的 **Environment secrets** 中添加下表四项。沿用原版签名证书才能覆盖安装。不要把签名文件、密码或 Base64 文本提交到 Git。
3. 把工作流推送到 GitHub 的 `dev` 分支。在 **Actions → Android Build → Artifacts** 下载测试包。合入 `master` 后下载签名包。请跳过仅供签名任务使用的 `unsigned-apk`。
4. 手动构建需要工作流已进入默认分支。在 **Run workflow** 中选分支和类型，默认构建 Debug。手动构建不会发布。

| Environment secret | 内容 / Value |
| --- | --- |
| `KEYSTORE_BASE64` | 签名文件的单行 Base64 / Base64-encoded keystore |
| `KEYSTORE_PASSWORD` | 密钥库密码 / Keystore password |
| `KEY_ALIAS` | 签名别名 / Signing key alias |
| `KEY_PASSWORD` | 私钥密码 / Key password |

在仓库根目录运行以下 PowerShell 命令可将 Base64 复制到剪贴板。粘贴到 GitHub 后清除剪贴板及历史记录。Base64 可直接还原成密钥库文件。

### Initial setup

Create the **android-release** environment under **Settings → Environments**. Restrict deployments to the `master` branch and `v*` tags, protect those refs, and add the four environment secrets above. Use the existing signing key for compatible upgrades. Optionally require approval.

The PowerShell command below copies the keystore as Base64. Treat it as the keystore itself. Paste it into the secret field and clear your clipboard and history.

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes((Resolve-Path .\release.jks).Path)) | Set-Clipboard
```

Download builds from **Actions → Android Build → select a run → Artifacts**. Skip the intermediate `unsigned-apk`. Manual runs require the workflow on the default branch and never publish a release.

## 发布 / Publish

确认 GitHub 上的 `master` 已包含要发布的提交，再执行以下示例。把 `v1.0.0` 换成未使用的版本号。当前仓库的 `github` 指向 GitHub，`origin` 指向 Gitee。

Tag a reviewed commit on GitHub’s `master` using a fresh version number. This checkout uses the remote named `github`. Check your remote names with `git remote -v` before running these commands.

```bash
git fetch github master
git tag v1.0.0 FETCH_HEAD
git push github refs/tags/v1.0.0
```

标签必须符合 `vX.Y.Z`。正式包的 `versionCode` 为工作流运行编号加一，标签包的 `versionName` 去掉前缀 `v`。本地构建沿用项目默认值。

Use `vX.Y.Z` tags. Signed builds use the workflow run number plus one as `versionCode`. Tagged builds use the tag without `v` as `versionName`. Local builds keep the project defaults.
