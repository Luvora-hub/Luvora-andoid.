# LUVORA Android V1 — chanzo cha programu

Huu ni mradi wa Android wa mwanzo (Kotlin + Jetpack Compose), wenye muonekano wa LUVORA na kurasa za:
- Welcome
- Sign Up / Login (demo tu)
- Home
- Learn
- Connect
- Marketplace
- Profile

## Muhimu
Hii bado SI APK na si mfumo kamili wa mtandaoni. Login/Sign Up ni demo ya ndani tu; hakuna server, database, uthibitishaji wa email/simu, malipo, chat, calls, tutor assessment au marketplace transactions.

## Jinsi ya kupata APK kwa kutumia cloud build
1. Fungua akaunti ya GitHub kwenye simu.
2. Tengeneza repository mpya iitwayo `luv ora-android` (bila nafasi: `luvora-android`).
3. Pakia mafaili yote ya folder hii kwenye repository, ukihifadhi folder `.github/workflows`.
4. Fungua kichupo cha Actions kwenye repository.
5. Chagua `Build LUVORA Android APK`, kisha `Run workflow`.
6. Ikimaliza bila makosa, fungua build hiyo na pakua artifact `LUVORA-Android-Debug-APK`.
7. Ndani ya ZIP iliyopakuliwa utapata `app-debug.apk`; iguse ili kusakinisha.

## Mahitaji ya build
- JDK 17
- Android SDK Platform 35
- Gradle 8.9

APK ya debug ni ya majaribio. Kabla ya kusambaza rasmi, tunahitaji release signing, backend, privacy/security review na majaribio.
