# Ilova ochiq kodli: nomlarni yashirmaymiz, shunda xato jurnalida sinf nomlari o'qiladi (F4.o0 emas)
-dontobfuscate

# Xato hisobotlarida (nusxalangan stack trace) qator raqamlari ko'rinib tursin
-keepattributes SourceFile,LineNumberTable,Signature,InnerClasses,EnclosingMethod,*Annotation*
-renamesourcefileattribute SourceFile

# yt-dlp kutubxonasi: Jackson orqali JSON'ni reflection bilan o'qiydi, native kod JNI orqali chaqiriladi
-keep class com.yausername.** { *; }
-keep class com.fasterxml.jackson.** { *; }

# commons-compress ZIP'ni ochganda qo'shimcha maydon sinflarini reflection (newInstance) orqali yaratadi:
# R8 ularning bo'sh konstruktorini olib tashlasa "AsiExtraField is not a concrete class" xatosi chiqadi
# va dvigatel (Python, yt-dlp) birinchi o'rnatishda ochilmaydi.
-keep class org.apache.commons.compress.** { *; }
-keep class org.apache.commons.io.** { *; }
-keepclassmembers class * { native <methods>; }

# Ixtiyoriy bog'liqliklar (commons-compress va boshqalar) ilovada ishlatilmaydi
-dontwarn org.tukaani.**
-dontwarn com.github.luben.**
-dontwarn org.brotli.**
-dontwarn org.objectweb.asm.**
-dontwarn javax.naming.**
-dontwarn java.lang.management.**
-dontwarn org.apache.commons.compress.**
-dontwarn org.slf4j.**
-dontwarn com.fasterxml.jackson.databind.**
