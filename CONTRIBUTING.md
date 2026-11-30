# Hissa qo'shish

V-Port'ga qo'shgan hissangiz uchun rahmat. Quyida qisqa yo'riqnoma.

## Muammo yoki g'oya
- Xato topsangiz: [Issues](../../issues/new/choose) da «bug» shablonini tanlang. Ilovadagi **Sozlamalar → Muammolarni tekshirish → Xato jurnali** dan nusxalangan matnni qo'shing, shunda sababini tez topamiz.
- G'oya bo'lsa, «idea» shablonidan foydalaning. Katta o'zgarishdan oldin avval Issue ochib kelishib oling.

## Loyihani ishga tushirish
```bash
git clone https://github.com/mmVohid/V-Port.git
cd V-Port
./gradlew testDebugUnitTest
./gradlew assembleDebug
```
JDK 17 va Android SDK 35 kerak. Loyiha tuzilishi: [README](README.md) («Dasturchilar uchun» bo'limi).

## Pull request
1. `main` dan yangi tarmoq oching.
2. O'zgarishni kichik va bitta maqsadli qiling.
3. Yangi mantiq uchun unit test yozing (`app/src/test`). CI testlar va build yashil bo'lishi kerak.
4. Ilova matnlari o'zbek tilida, sodda va tushunarli bo'lsin.
5. PR shabloni (`.github/pull_request_template.md`) dagi bandlarni to'ldiring.

## Qoidalar
- Maxfiy ma'lumot (kalit, token, parol, shaxsiy havola) kodga ham, log va skrinshotlarga ham qo'yilmaydi.
- Ilova hisob, reklama va kuzatuvchi talab qilmaydi; bunday narsa qo'shilmaydi.
- Litsenziya: GPL-3.0. Hissangiz shu litsenziya ostida qabul qilinadi.
