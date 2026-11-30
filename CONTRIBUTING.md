# Dasturchilar uchun yo'riqnoma

V-Port'ga kod qo'shmoqchi bo'lsangiz, rahmat. Bu fayl dasturchilar uchun. Xato yoki g'oya bo'lsa, kod yozmasdan ham [Issue ochishingiz](../../issues/new/choose) mumkin.

## Kerakli narsalar

- JDK 17
- Android SDK 35 (minSdk 29)
- Haqiqiy **arm64** telefon yoki emulyator. Ilova faqat `arm64-v8a` uchun yig'iladi, chunki yt-dlp, Python va ffmpeg juda og'ir.

## Ishga tushirish

```bash
git clone https://github.com/mmVohid/V-Port.git
cd V-Port
./gradlew testDebugUnitTest   # unit testlar
./gradlew assembleDebug       # sinov APK (app/build/outputs/apk/debug)
```

- Imzo kaliti shart emas: `assembleDebug` debug kaliti bilan yig'iladi. Reliz kaliti faqat GitHub Actions maxfiy qiymatlarida turadi.
- **x86_64 emulyator** ishlatsangiz: `./gradlew assembleDebug -Pabi=x86_64`. Oddiy buyruq faqat arm64 yig'adi.
- Kod tuzilishi va oqim: [README](README.md) → «Dasturchilar uchun».

## O'zgarish kiritish

1. Katta o'zgarishdan oldin Issue ochib kelishib oling.
2. `main` dan yangi tarmoq oching.
3. O'zgarishni kichik va bitta maqsadli qiling.
4. Yangi mantiq uchun unit test yozing (`app/src/test`). Namuna: `FileNameBuilderTest`, `UrlCleanerTest`.
5. Foydalanuvchiga ko'rinadigan o'zgarish bo'lsa, [CHANGELOG.md](CHANGELOG.md) ga qisqa qator qo'shing.
6. Pull request oching va shablondagi bandlarni to'ldiring. CI (testlar va build) yashil bo'lishi kerak.

## Tekshiruvlar

PR ochilganda CI quyidagilarni ishga tushiradi:

- `testDebugUnitTest`: unit testlar (shart, yashil bo'lishi kerak)
- `lint.yml`: Android Lint, ktlint va detekt (hozircha hisobot rejimida: natijani ko'rib, o'zingiz tuzatib qo'ying). Sozlamalar: `.editorconfig`, `config/detekt/detekt.yml`

Lokal ishga tushirish: `./gradlew lintDebug`

## Kod qoidalari

- Til: Kotlin, ekranlar Jetpack Compose (Material 3) da.
- **Ilova matnlari o'zbek tilida**, sodda va tushunarli. Yangi matnlarni `res/values/strings.xml` ga yozing va `stringResource(R.string.…)` orqali oling: shunda keyinchalik `values-en` qo'shib, ingliz tilini ulash oson bo'ladi. Eski ekranlardagi ayrim matnlar hali kodning o'zida, ularni bosqichma-bosqich ko'chiramiz.
- Mavjud kod uslubiga rioya qiling: yangi fayl yoki papka kerak bo'lsa, [README](README.md) dagi papkalar jadvaliga qarab joyini tanlang.
- Yangi kutubxona qo'shishdan oldin Issue'da so'rang: APK hajmiga ta'sir qiladi.

## Qoidalar

- Maxfiy ma'lumot (kalit, token, parol, shaxsiy havola) kodga ham, log va skrinshotlarga ham qo'yilmaydi.
- Ilova hisob, reklama va kuzatuvchi talab qilmaydi. Bunday narsa qo'shilmaydi.
- Xavfsizlik muammosini ochiq Issue'ga yozmang: avval muallifga Telegramda yozing ([@mmVohid](https://t.me/mmVohid)).
- Litsenziya: GPL-3.0. Hissangiz shu litsenziya ostida qabul qilinadi.
