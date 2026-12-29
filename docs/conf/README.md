# 회의 Sync (conf 판) — 안내

Round Sync(GPLv3)를 바탕으로, 휴대폰 녹음 파일을 회의록 포털 계정 폴더로 올리는 용도에 맞춘 판입니다.
원본 코드는 가능한 한 그대로 두고, 바꾼 것은 `conf` 빌드 종류(flavor)와 별도 파일에 모았습니다.
라이선스와 원저작자 표기는 `LICENSE`, `NOTICE.md`를 보세요.

## 원본과 다른 점

| 항목 | 내용 | 위치 |
|---|---|---|
| 앱 이름·아이콘 | "회의 Sync", 남색 아이콘(소리 막대 + 동기화 화살표) | `app/src/conf/res/` (아이콘 원본 `docs/conf/icon.svg`) |
| 패키지 ID | `kr.co.aiportal.confsync` (원본 Round Sync와 같이 설치 가능) | `app/conf.gradle` |
| 한국어 | 원본 문자열 리소스 전체 번역(첫 실행 안내, 설명, 오류, 설정, 알림 포함). 휴대폰 언어가 한국어일 때 적용 | `app/src/conf/res/values-ko/strings.xml`, `values-ko/conf_strings.xml` |
| 새 작업 기본값 | "복사: 휴대폰 → 저장소" (원본은 "동기화") | `app/conf.gradle`, `ConfDefaults.kt` |
| 동기화 경고 | 동기화 방향을 고르면 "받을 곳에만 있는 파일을 지운다"는 경고를 설명 아래 표시 | `ConfDefaults.kt` |
| 포털 주소 미리 입력 | WebDAV 저장소를 새로 만들 때 주소 칸을 채움(빌드 때 값을 줄 때만) | `ConfDefaults.kt` |

원본 화면에 글자를 직접 박아 둔 곳 4군데(작업 화면 "Run on Failure/Success", 알림 설정 스위치 제목, 프록시 프로토콜 설명)는 번역할 수 있게 문자열 리소스로 바꿨습니다(영어 문구는 원본 그대로).

번역하지 않은 것: 저장소 종류별 설정 항목 설명(rclone이 영어로 제공), 코드에 직접 쓴 드문 안내 4개(디버그·권한 관련), FTP·HTTP 같은 고유 명칭. 원본에 새 문자열이 생기면 `values/strings.xml`과 `values-ko/strings.xml`의 이름을 비교해 빠진 것을 채우세요.

원본 기능과 메뉴는 그대로이며, 이 판에서 메뉴를 새로 추가하지 않았습니다.

## 빌드

필요한 것: JDK 17, Go(버전은 `gradle.properties`의 goVersion), Android SDK + NDK(ndkVersion).

```bash
# 시험용(디버그) APK
./gradlew assembleConfDebug
# 결과: app/build/outputs/apk/conf/debug/*-conf-universal-debug.apk
```

포털 WebDAV 주소를 미리 넣으려면 빌드할 때만 값을 줍니다(저장소에 적지 않습니다).

```bash
CONF_PORTAL_WEBDAV_URL="https://example.com/dav/" ./gradlew assembleConfDebug
```

GitHub Actions(`conf edition build`)는 PR과 master에 올라온 커밋마다 시험·디버그 APK를 만듭니다.
주소는 저장소 설정의 Actions 변수 `CONF_PORTAL_WEBDAV_URL`에서 읽습니다. APK는 실행 결과의 Artifacts에서 내려받습니다.

정식 배포(release) APK는 서명 없이 빌드한 뒤, 키를 보관한 곳에서 서명합니다. 키는 저장소와 GitHub에 넣지 않습니다.

```bash
./gradlew assembleConfRelease -Pconf.unsigned      # GitHub Actions 결과물: conf-arm64-release-unsigned-apk
zipalign -p -f 4 unsigned.apk aligned.apk
apksigner sign --ks <키 파일> --out conf-sync.apk aligned.apk
apksigner verify --print-certs conf-sync.apk
```

늘 같은 키로 서명해야 새 버전을 덮어 설치할 수 있습니다. 키를 잃으면 사용자가 앱을 지우고 다시 깔아야 하므로 백업해 두세요.
새 버전을 낼 때는 `versionCode`도 올립니다.

## 원본 업데이트 받기

```bash
git remote add upstream https://github.com/newhinton/Round-Sync.git
git fetch upstream
git merge upstream/master   # 충돌은 대개 위 "수정한 원본 파일" 3개에서만 납니다
```

원본의 GitHub Actions 파일(android, lint, translations, dependencies)은 병합을 쉽게 하려고 그대로 둡니다. 이 판의 검사는 `conf edition build`이며, 원본 것은 저장소 Actions 화면에서 꺼 두는 것을 권합니다(dependencies는 외부 액션 tj-actions/changed-files를 씁니다).
