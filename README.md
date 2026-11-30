<p align="center">
  <img src="docs/logo.png" width="120" alt="V-Port logosi">
</p>

<h1 align="center">V-Port</h1>

<p align="center">
  Istalgan saytdan video va audio yuklang: <b>bepul, reklamasiz, hisobsiz</b>.<br>
  Dvigatel: <a href="https://github.com/yt-dlp/yt-dlp">yt-dlp</a> · Kotlin · Jetpack Compose
</p>

<p align="center">
  <a href="../../releases/latest/download/V-Port.apk"><img alt="APK yuklab olish" src="https://img.shields.io/badge/APK_yuklab_olish-V--Port-3DDC84?style=for-the-badge&logo=android&logoColor=white"></a>
</p>

<p align="center">
  <a href="../../releases/latest"><img alt="Versiya" src="https://img.shields.io/github/v/release/mmVohid/V-Port?label=versiya"></a>
  <img alt="Android 10+" src="https://img.shields.io/badge/Android-10%2B-3DDC84?logo=android&logoColor=white">
  <a href="LICENSE"><img alt="Litsenziya" src="https://img.shields.io/github/license/mmVohid/V-Port?label=litsenziya"></a>
  <a href="../../actions/workflows/build.yml"><img alt="Build" src="https://github.com/mmVohid/V-Port/actions/workflows/build.yml/badge.svg"></a>
</p>

<p align="center">
  <a href="../../releases"><img alt="Yuklab olishlar" src="https://img.shields.io/github/downloads/mmVohid/V-Port/total?label=yuklab%20olishlar"></a>
  <a href="../../commits/main"><img alt="Oxirgi yangilanish" src="https://img.shields.io/github/last-commit/mmVohid/V-Port?label=oxirgi%20yangilanish"></a>
  <a href="../../stargazers"><img alt="Yulduzchalar" src="https://img.shields.io/github/stars/mmVohid/V-Port?style=flat&label=yulduzcha"></a>
</p>

<p align="center">
  <a href="https://t.me/Vohidbrend">📣 Telegram kanal</a> ·
  <a href="../../issues/new/choose">🐞 Xato yoki g'oya yuborish</a> ·
  <a href="CHANGELOG.md">📝 O'zgarishlar</a>
</p>

<p align="center">
  <a href="#imkoniyatlar">Imkoniyatlar</a> ·
  <a href="#nega-v-port">Nega V-Port</a> ·
  <a href="#qanday-ishlatiladi">Qanday ishlatiladi</a> ·
  <a href="#qanday-tuzilgan">Tuzilishi</a> ·
  <a href="#ornatish">O'rnatish</a> ·
  <a href="#maxfiylik-va-xavfsizlik">Maxfiylik</a> ·
  <a href="#tez-tez-soraladigan-savollar">Savollar</a> ·
  <a href="#litsenziya">Litsenziya</a>
</p>

---

## Nega V-Port?

- **Reklama yo'q.** Banner ham, obuna ham, majburiy hisob ham yo'q.
- **Ochiq kod.** Butun kod shu repoda: o'qib tekshirish mumkin (GPL-3.0).
- **Ma'lumotingiz sizda.** Hech narsa muallif serveriga yuborilmaydi.
- **Doim ishlaydi.** Sayt o'zgarib yuklash buzilsa, yt-dlp ni ilovaning o'zida yangilaysiz.
- **Tez va qulay.** Boshqa ilovadan «Ulashish» orqali bir bosishda yuklanadi.

## Imkoniyatlar

**Yuklash**
- Havola orqali video yoki faqat ovoz (MP3) yuklash; boshqa ilovadan «Ulashish» ham ishlaydi
- Sifatni tanlash (360p dan 1080p gacha), fayl hajmi oldindan ko'rinadi
- Playlistlar, videoning bir qismini yuklash, fon rejimida yuklash (bir vaqtda 2 tagacha)
- Pauza va davom ettirish; uzilgan yuklash internet qaytganda o'zi davom etadi
- Buferdan yuklash: Tezkor sozlamalardagi plitka yoki bildirishnomadagi tugma

**Qulaylik**
- Video va musiqa uchun alohida sahifalar, ichki pleer (navbat, tezlik, uyqu taymeri)
- Yuklashlarda qidiruv, tartiblash va bir nechta faylni tanlab ulashish yoki o'chirish
- O'z fayl nomi shabloni, jim soatlar, bildirishnoma tovushi va tugmalari
- Yorug' va qorong'i mavzu; sozlamalarda qidiruv va «?» qo'llanma

**Maxfiylik va ishonchlilik**
- Reklama, kuzatuvchi va hisob talab qilinmaydi; yuklashlarni barmoq izi bilan qulflash mumkin
- yt-dlp ni ilovaning o'zida yangilash (Barqaror, Nightly yoki Master kanali) va oldingi versiyaga qaytish
- Kirish talab qiladigan saytlar uchun cookies.txt import
- Ilova ichida yangilash: imzosi tekshirilib o'rnatiladi

## Qanday ishlatiladi

1. Videoning havolasini nusxalang (YouTube, Instagram va boshqa ilovada «Havolani nusxalash»).
2. V-Port'ni oching: nusxalangan havolani ilova o'zi taklif qiladi, yoki o'zingiz joylang. Boshqa ilovadan «Ulashish» → «Tezkor yuklash» ni tanlasangiz, V-Port ochilmasdan fonda yuklaydi.
3. Sifatni tanlab «Yuklash» ni bosing. Tugagach bildirishnoma keladi, video `Download/V-Port` papkasida bo'ladi.

## Qaysi saytlar ishlaydi

YouTube, Instagram, TikTok, Facebook, X (Twitter), Vimeo, Reddit va yt-dlp qo'llab-quvvatlaydigan boshqa ko'plab saytlar ([to'liq ro'yxat](https://github.com/yt-dlp/yt-dlp/blob/master/supportedsites.md)). Saytlar o'zgarib turgani uchun ba'zan biror sayt vaqtincha ishlamay qolishi mumkin: bunday paytda yt-dlp ni yangilash yordam beradi.

<details>
<summary><h2>Tez-tez so'raladigan savollar</h2></summary>

**Instagram yoki boshqa sayt «kirish kerak» deydi.**
Sozlamalar → Cookies bo'limida o'sha saytga kiring yoki brauzerdan saqlangan `cookies.txt` faylini import qiling. Ilova sizning nomingizdan yuklaydi. Parol saqlanmaydi, faqat kirish belgisi (cookie) saqlanadi.

**Video yuklanmayapti yoki «xato» chiqyapti.**
Sozlamalardan yt-dlp ni yangilang (bosh sahifadagi sariq kartochka ham shuni qiladi). Yordam bermasa, Sozlamalar → Muammolarni tekshirish → «Xato jurnali» → Nusxalash va [shu yerga](../../issues/new/choose) yuboring.

**Nega ilova bildirishnoma va batareya ruxsatini so'raydi?**
Bildirishnoma yuklash tugaganini bildirish uchun. Batareya cheklovisiz ishlash esa ekran o'chiq paytda yuklash to'xtab qolmasligi uchun. Ikkalasini ham Sozlamalardan o'chirib qo'yish mumkin.

**Internet uzilib qolsa nima bo'ladi?**
Yuklash to'xtaydi va internet qaytganda o'zi davom etadi, boshidan boshlamaydi.

**Buferdan yuklash qanday ishlaydi?**
Android 10+ orqa fondagi ilovaga buferni o'qishga ruxsat bermaydi, shu sabab xavfsiz yo'l tanlandi: Sozlamalar → Maxfiylik → «Bildirishnomada tugma» ni yoqing yoki Tezkor sozlamalarga «Buferdan yuklash» plitkasini qo'shing. Havolani nusxalab shuni bosasiz va «Yuklaymi?» savoliga «Ha» deysiz.

**Cheklovlar bormi?**
- APK hajmi taxminan 80 MB: ichida yt-dlp va ffmpeg bor.
- Faqat arm64 qurilmalar (deyarli barcha zamonaviy telefonlar) va Android 10 yoki yangisi.
- Instagram kabi saytlar ba'zan kirishni talab qiladi (Sozlamalar → Cookies). Saytlar o'zgarib turgani uchun ba'zan yt-dlp yangilanishini kutish kerak.
- Audio faqat MP3 ko'rinishida yuklanadi.
- Play Market'da yo'q: yangi versiya chiqsa «Ilova haqida» da yangilash kartasi chiqadi yoki APK'ni Releases'dan yuklaysiz.

**Videolar qayerda saqlanadi?**
`Download/V-Port` papkasida. Sozlamalarda boshqa papkani tanlash mumkin.

</details>

## Maxfiylik va xavfsizlik

- Ilovada reklama, statistika yoki xatolarni yig'uvchi kutubxona yo'q. Muallif serveri ham yo'q.
- Internet faqat videoni yuklash uchun (siz bergan havola va uning sayti) hamda yt-dlp va ilova yangilanishini GitHub'dan tekshirish uchun ishlatiladi.
- Cookie, tarix va sozlamalar faqat telefoningizda saqlanadi. Xato jurnalini siz o'zingiz xohlasangiz yuborasiz.
- Yuklashlar sahifasini barmoq izi yoki ekran qulfi bilan yopib qo'yish mumkin.
- Rasmiy APK imzosi quyida «APK haqiqiyligini tekshirish» bo'limida.

## Tillar

O'zbekcha (mavjud) · English (tez orada)

## O'rnatish

1. [**Releases**](../../releases/latest) bo'limidan `V-Port.apk` ni yuklab oling.
2. APK'ni oching va «Noma'lum manbalardan o'rnatish» ruxsatini bering.
3. Birinchi ochilganda ilova bildirishnoma va xotira ruxsatlarini so'raydi.

Talablar: Android 10 va undan yuqori, arm64 qurilma.

<details>
<summary><b>APK haqiqiyligini tekshirish</b></summary>

Rasmiy relizlar doimiy kalit bilan imzolangan. Imzo barmoq izi (SHA-256):

```
CD:2D:5B:34:FD:78:C5:77:71:EC:37:63:94:63:0F:55:DC:0F:56:72:89:E3:90:57:CC:EC:89:A8:78:FD:BD:FD
```

Tekshirish: `apksigner verify --print-certs V-Port.apk`. Boshqa barmoq izi chiqsa, bu rasmiy APK emas, o'rnatmang.

</details>

**Yangilash:** yangi APK'ni yuklab, eskisining ustiga o'rnating. Tarix va sozlamalar saqlanadi.

> Ilova oldin **Uploat-V** deb atalgan. V-Port yangi paket nomi bilan chiqqani uchun u alohida ilova bo'lib o'rnatiladi va eski Uploat-V ning ma'lumotlari ko'chmaydi. Yangisi ishlashini ko'rgach, eskisini o'chirib tashlashingiz mumkin.

## Qanday tuzilgan

Ilova bitta modulli Android loyiha (Kotlin, Jetpack Compose, Material 3). Yuklashni [yt-dlp](https://github.com/yt-dlp/yt-dlp) bajaradi, u [youtubedl-android](https://github.com/JunkFood02/youtubedl-android) orqali ilova ichida ishga tushadi.

| Papka (`app/src/main/java/uz/vohid/vport`) | Vazifasi |
|---|---|
| `ui/` | Ekranlar, sozlamalar sahifalari, ViewModel'lar, mavzu |
| `download/` | Yuklash navbati va xizmati, yt-dlp dvigateli, yangilash, fayl nomi, cookies, xato jurnali |
| `data/` | Sozlamalar modeli va DataStore ombori |
| `media/` | Ichki pleer va fon xizmati (Media3) |
| `quick/` | Tezkor yuklash: ulashish, buferdan yuklash, plitka |
| `notify/` | Bildirishnoma kanallari va jim soatlar |
| `update/` | Ilovaning o'zini yangilash (reliz tekshirish, imzoni tekshirib o'rnatish) |

Yuklash oqimi: havola → `InfoFetcher` (formatlarni olish) → `DownloadManager` (navbat) → `DownloadService` (fon xizmati, bildirishnoma) → yt-dlp. Dvigatel birinchi ekran chizilgach ishga tushadi, shu sabab ilova tez ochiladi.

<details>
<summary><h2>Dasturchilar uchun</h2></summary>

```bash
git clone https://github.com/mmVohid/V-Port.git
cd V-Port
./gradlew testDebugUnitTest   # testlar
./gradlew assembleDebug       # sinov APK
./gradlew assembleRelease     # reliz APK (imzo kaliti kerak)
```

JDK 17 va Android SDK 35 kerak. Imzo kalitlari va tokenlar repoga qo'yilmaydi: reliz imzosi faqat GitHub Actions maxfiy qiymatlarida turadi. Yangi versiya chiqarish: Actions → Build APK → Run workflow, versiyani yozing (masalan `1.2.1`).

Hissa qo'shish tartibi: [CONTRIBUTING.md](CONTRIBUTING.md). O'zgarishlar tarixi: [CHANGELOG.md](CHANGELOG.md).

</details>

## Litsenziya

[GPL-3.0](LICENSE)

V-Port faqat shaxsiy foydalanish uchun. Videolarni yuklashda kontent egalarining huquqlari va saytlarning foydalanish qoidalariga rioya qiling: mas'uliyat foydalanuvchida.

## Minnatdorchilik

[yt-dlp](https://github.com/yt-dlp/yt-dlp), [youtubedl-android](https://github.com/JunkFood02/youtubedl-android), [Haze](https://github.com/chrisbanes/haze), [Coil](https://github.com/coil-kt/coil), [Seal](https://github.com/JunkFood02/Seal) (ilhom manbai).

⭐ Ilova yoqqan bo'lsa, loyihaga **Star** bosib qo'llab-quvvatlang. Oldindan rahmat!
