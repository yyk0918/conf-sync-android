# NOTICE

This repository is a modified version of **Round Sync**
(https://github.com/newhinton/Round-Sync), an rclone-based file manager for
Android. It is distributed under the same license, the
**GNU General Public License v3.0** (see `LICENSE`).

## Original authors

- Round Sync, maintained by Felix Nüsse (github.com/newhinton) and contributors
- Previous maintainer x0b (github.com/x0b), author of RCX
- rcloneExplorer by Patryk Kaczmarkiewicz (github.com/patrykcoding),
  MIT license (see `LICENSE_rcloneExplorer-1.7.4`)
- rclone (https://rclone.org), MIT license, bundled as a native library

The in-app "About" screen keeps the original credits and license screens.

## What this fork changes (since 2026-12-09)

This fork adds a separate build flavor, `conf`, with its own app name, icon
and package ID (`kr.co.aiportal.confsync`), so it is not confused with, and
can be installed next to, the official Round Sync. It is not endorsed by the
Round Sync authors.

Added files (fork only):

- `app/conf.gradle` – the `conf` flavor and its build settings
- `app/src/conf/` – app name, launcher icon, Korean translation
- `app/src/main/java/kr/co/aiportal/confsync/` – defaults used by the `conf` flavor
- `app/src/main/res/values*/conf_strings.xml` – strings for those defaults
- `.github/workflows/conf-build.yml` – CI build for the `conf` flavor
- `docs/conf/` – fork documentation, `NOTICE.md`

Modified upstream files (small hooks, no behaviour change for the `rs` and
`oss` flavors):

- `app/build.gradle` – applies `conf.gradle`
- `app/src/main/res/layout/content_task.xml`,
  `app/src/main/res/xml/settings_general_preferences.xml`,
  `app/src/main/res/xml/settings_notification_preferences.xml` – hardcoded
  text moved to string resources (same English wording) so it can be translated
- `app/src/main/java/ca/pkay/rcloneexplorer/Activities/TaskActivity.kt` –
  default direction for a new task, warning text for sync directions
- `app/src/main/java/ca/pkay/rcloneexplorer/RemoteConfig/DynamicRemoteConfigFragment.kt` –
  optional prefill of a new WebDAV remote

The source code of every distributed build is available from this repository.
