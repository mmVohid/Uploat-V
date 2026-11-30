# Hissa qo'shish

V-Port'ga qo'shgan hissangiz uchun rahmat. Xato haqida xabar berish ham, bitta so'zni tuzatish ham katta yordam.

## Qaerdan boshlash

| Nima qilmoqchisiz | Qanday |
|---|---|
| Xato topdingiz | [Issue ochish](../../issues/new/choose), «Xatolik haqida xabar» shablonini tanlang |
| G'oyangiz bor | [Issue ochish](../../issues/new/choose), «Taklif» shablonini tanlang |
| Savolingiz bor | Telegram kanal: [@Vohidbrend](https://t.me/Vohidbrend) |
| Kodni o'zgartirmoqchisiz | Pastdagi «Pull request» bo'limi |

**Xato haqida yozganda:** ilovada Sozlamalar → Muammolarni tekshirish → Xato jurnali → Nusxalash ni bosib, matnni Issue'ga qo'ying. Shunda sababini tez topamiz. Qurilma va Android versiyasini ham yozing.

**Katta o'zgarishdan oldin** avval Issue ochib kelishib oling: bu sizning vaqtingizni tejaydi.

## Loyihani ishga tushirish

```bash
git clone https://github.com/mmVohid/V-Port.git
cd V-Port
./gradlew testDebugUnitTest   # testlar
./gradlew assembleDebug       # sinov APK
```

JDK 17 va Android SDK 35 kerak. Kod qanday tuzilgani [README](README.md) dagi «Dasturchilar uchun» bo'limida yozilgan.

## Pull request

1. `main` dan yangi tarmoq oching.
2. O'zgarishni kichik va bitta maqsadli qiling.
3. Yangi mantiq uchun unit test yozing (`app/src/test`). Testlar va build CI'da yashil bo'lishi kerak.
4. Ilova matnlari o'zbek tilida, sodda va tushunarli bo'lsin.
5. Foydalanuvchiga ko'rinadigan o'zgarish bo'lsa, [CHANGELOG.md](CHANGELOG.md) ga qisqa qator qo'shing.
6. PR shabloni dagi bandlarni to'ldiring va iloji bo'lsa telefonda sinab ko'ring.

## Qoidalar

- Maxfiy ma'lumot (kalit, token, parol, shaxsiy havola) kodga ham, log va skrinshotlarga ham qo'yilmaydi.
- Ilova hisob, reklama va kuzatuvchi talab qilmaydi. Bunday narsa qo'shilmaydi.
- Xavfsizlik muammosini ochiq Issue'ga yozmang: avval muallifga Telegramda yozing ([@mmVohid](https://t.me/mmVohid)).
- Litsenziya: GPL-3.0. Hissangiz shu litsenziya ostida qabul qilinadi.
