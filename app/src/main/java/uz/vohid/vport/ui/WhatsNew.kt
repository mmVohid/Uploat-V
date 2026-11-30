package uz.vohid.vport.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.PlaylistAddCheck
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.TabletAndroid
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import uz.vohid.vport.R

data class ChangeItem(val icon: ImageVector, val title: String, val text: String)

data class ChangeEntry(val id: String, val title: String, val date: String?, val items: List<ChangeItem>)

/** "Yangiliklar" ro'yxati. Yangi yozuv qo'shilganda [LATEST_ID] o'zgaradi va belgi (nuqta) yana chiqadi. */
object Changelog {
    val entries: List<ChangeEntry> = listOf(
        ChangeEntry(
            id = "v1.2.0",
            title = stringResource(R.string.whats_new_versiya_1_2_0),
            date = "29-noyabr 2026",
            items = listOf(
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Sozlamalar sodda va tushunarli",
                    "Uzun sahifalarda ikkinchi darajali bo'limlar yig'iladi, nomlar oddiylashtirildi. Sarlavhadagi «?» tugmasi har bir bo'lim nima uchunligini ko'rsatadi. Pastda «Hamma sozlamalarni standartga qaytarish» tugmasi bor"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Qo'llanma va Yangiliklar oynalari",
                    "To'liq ekranda ochiladi va pastga tortilganda siljimaydi: ✕ yoki orqaga tugmasi bilan yopiladi"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Xato xabarlari aniqroq",
                    "Xatoning sababi va qayerda yuz bergani ko'rsatiladi, shuning uchun muammoni tezroq topish mumkin. Instagram va boshqa saytlardagi yuklash xatosi tuzatildi"
                ),
                ChangeItem(
                    Icons.Rounded.Speed,
                    "Bildirishnomalar sozlamalari",
                    "Jim soatlar, tugash va xato tovushini tanlash, hamma tugaganda bitta xabar, xabarda Pauza/Bekor qilish/Davom etish va Ochish/Ulashish tugmalari"
                ),
                ChangeItem(
                    Icons.Rounded.Speed,
                    "O'z fayl nomi shabloni",
                    "Yuklash sozlamalarida {uploader} - {title} kabi shablon yozing: oldindan ko'rish va tez qo'shish tugmalari bor"
                ),
                ChangeItem(
                    Icons.Rounded.Speed,
                    "yt-dlp kanallari va qaytish",
                    "Barqaror, Nightly yoki Master kanalini tanlang. Yangi versiya buzsa, oldingi versiyaga qaytish mumkin"
                ),
                ChangeItem(
                    Icons.Rounded.Speed,
                    "cookies.txt import",
                    "Kirish talab qiladigan saytlar uchun brauzerdan saqlangan cookies.txt faylini qo'shing"
                ),
                ChangeItem(
                    Icons.Rounded.Speed,
                    "Ilova tezroq ochiladi",
                    "Og'ir yuklovchi dvigatel birinchi ekran chizilgach ishga tushadi, shuning uchun ochilish yengilroq"
                ),
                ChangeItem(
                    Icons.Rounded.SystemUpdate,
                    "Ilova ichida yangilash",
                    "Yangi versiya chiqsa, «Ilova haqida» da karta paydo bo'ladi: bitta bosishda yuklab, imzosini tekshirib, o'rnatishni boshlaydi. Shuningdek: ko'p so'raladigan savollar va vizual «Tez boshlash»"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Yangilangan «Ilova haqida»",
                    "Chiroyli tepa karta (bosilsa versiya va qurilma ma'lumoti), yuklangan fayllar statistikasi, Telegram kanal, muallif va ochiq manba litsenziyalari. Yordam va aloqa «Muammolarni tekshirish» ga, maxfiylik izohi «Maxfiylik» ga ko'chdi"
                ),
                ChangeItem(
                    Icons.Rounded.Shield,
                    "Yuklashlarni qulflash",
                    "Maxfiylik bo'limida yoqing: Video va Musiqa yuklashlari sahifasi barmoq izi yoki ekran qulfi bilan ochiladi"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Yuklashni pauza qilish",
                    "Yuklanayotgan faylni «Pauza» bilan to'xtating va keyin «Davom ettirish» bosing: yarim fayl saqlanadi, noldan boshlanmaydi"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Ilg'or sozlamalar va yordam",
                    "Yuklovchida qo'shimcha yt-dlp argumentlari va jonli log. «Muammolarni tekshirish» ruxsatlar, internet, joy va dvigatelni tekshiradi. Xato jurnalini Telegramda yuborish mumkin. Standartdan farq qilgan sozlamalar nuqta bilan belgilanadi"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Sozlamalarda yangiliklar",
                    "Qidiruvdan kerakli bo'limga o'tiladi va u ajratib ko'rsatiladi. Har sahifada «Standartga qaytarish» tugmasi, aniq kesish, xato xabarlari, band joy va Pleer sahifasi bor"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Musiqa pleeri",
                    "Alohida pleer: muqova, navbat, aralashtirish, takrorlash, tezlik va uyqu taymeri. Ilovadan chiqsangiz ham, ekran o'chsa ham chalinadi; pastdagi mini-pleer va bildirishnomadan boshqariladi"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Videoning bir qismini yuklash",
                    "Havolani tekshirgach, boshlanish va tugash vaqtini yozing: faqat kerakli lavha tez yuklanadi (kesish joyi bir necha soniyaga farq qilishi mumkin)"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Yuklashlarda qidiruv va tanlash",
                    "Nom yoki muallif bo'yicha qidiring, tartiblang. Faylni uzoq bosib bir nechtasini tanlang va birdan ulashing yoki o'chiring"
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Sozlamalar tartibli va qidiruvli",
                    "Yuklash bo'limi mavzular bo'yicha bo'lindi, tepada qidiruv paydo bo'ldi. Musiqa uchun alohida sahifa: MP3 sifati, muqova rasmi va alohida papka."
                ),
                ChangeItem(
                    Icons.Rounded.MusicNote,
                    "MP3: faqat ovoz",
                    "Ulashish menyusidagi «Tezkor musiqa yuklash» orqali faqat ovozni MP3 qilib yuklang. Musiqalar alohida sahifada ko'rinadi."
                ),
                ChangeItem(
                    Icons.Rounded.MusicNote,
                    "Video va musiqa alohida",
                    "Pastdagi panelda musiqa va video yuklashlari uchun alohida tugma bor. Sozlamalar yuqoriga, yangiliklar yoniga ko'chdi."
                ),
                ChangeItem(
                    Icons.Rounded.Link,
                    "Yangi ulashish variantlari",
                    "Ulashish menyusida «Tezkor video yuklash», «Tezkor musiqa yuklash» va «Ilovani ochish» chiqadi."
                )
            )
        ),
        ChangeEntry(
            id = "v1.1.0",
            title = stringResource(R.string.whats_new_versiya_1_1_0_yangi_imkoniyatlar),
            date = "28-noyabr 2026",
            items = listOf(
                ChangeItem(
                    Icons.Rounded.PlayCircle,
                    "Ilova ichida pleer",
                    "Yuklangan videoni galereyaga o'tmay, Yuklashlar sahifasidagi «Ko'rish» tugmasi bilan ko'ring."
                ),
                ChangeItem(
                    Icons.Rounded.PlayCircle,
                    "Boyitilgan pleer",
                    "Ikki marta bosib 10 soniya oldinga yoki orqaga suring, tezlikni 0,5× dan 2× gacha tanlang. Ekran ustida ijro (PiP) va gorizontal to'liq ekran ham bor."
                ),
                ChangeItem(
                    Icons.Rounded.PlaylistAddCheck,
                    "Playlistdan tanlab yuklash",
                    "Playlistdagi kerakli videolarni belgilab, faqat shularni yuklang."
                ),
                ChangeItem(
                    Icons.Rounded.Link,
                    "Playlist: faqat yangilari",
                    "Playlistni qayta qo'ysangiz, avval yuklangan videolar o'tkazib yuboriladi. Sozlamalar → Yuklash bo'limida boshqariladi."
                ),
                ChangeItem(
                    Icons.Rounded.ContentPaste,
                    "Ko'p havolani birdan joylash",
                    "Bir nechta havola qo'yilsa, ro'yxat chiqadi. Rejimni Sozlamalar → Yuklash bo'limidan tanlang."
                ),
                ChangeItem(
                    Icons.Rounded.SwapVert,
                    "Navbatni boshqarish",
                    "Kutayotgan yuklashlarni sudrab tartiblang yoki «Birinchi» tugmasi bilan oldinga olib chiqing."
                ),
                ChangeItem(
                    Icons.Rounded.ErrorOutline,
                    "Xatolar tushunarli",
                    "Xato sababi oddiy tilda yoziladi, yonida esa kerakli joyga olib boradigan tugma chiqadi."
                ),
                ChangeItem(
                    Icons.Rounded.Link,
                    "Toza havolalar",
                    "Havoladagi kuzatuv qismlari olib tashlanadi, bir xil video qayta yuklanmaydi."
                ),
                ChangeItem(
                    Icons.Rounded.SystemUpdate,
                    "Yangi versiya haqida xabar",
                    "Yangi reliz chiqsa, bosh sahifada bildiriladi."
                ),
                ChangeItem(
                    Icons.Rounded.Notifications,
                    "Yangiliklar oynasi",
                    "Sarlavhadagi qo'ng'iroqcha va Ilova haqida bo'limida o'zgarishlar ro'yxati."
                )
            )
        ),
        ChangeEntry(
            id = "v1.1.0-improve",
            title = stringResource(R.string.whats_new_versiya_1_1_0_qulaylik_va_korinish),
            date = null,
            items = listOf(
                ChangeItem(
                    Icons.Rounded.Palette,
                    "Aksent rang va AMOLED",
                    "Tashqi ko'rinishda ilova rangini tanlang va qorong'i rejimda sof qora fonni yoqing."
                ),
                ChangeItem(
                    Icons.Rounded.Vibration,
                    "Tugash tebranishi",
                    "Hamma yuklashlar tugaganda telefon tebranadi. Sozlamalar → Yuklash bo'limida sozlanadi."
                ),
                ChangeItem(
                    Icons.Rounded.Speed,
                    "Yuklash tezligi",
                    "Parcha oqimlarini 4, 8 yoki 16 qilib tanlang. Bir vaqtda 1–3 ta yuklash va tezlik chegarasi ham bor."
                ),
                ChangeItem(
                    Icons.Rounded.Tune,
                    "Fayl nomi shabloni",
                    "Saqlanadigan fayl nomini o'zingizga moslang. Yuklangan faylni ulashish va o'chirish ham mumkin."
                ),
                ChangeItem(
                    Icons.Rounded.TabletAndroid,
                    "Katta ekran va gorizontal ko'rinish",
                    "Planshet, katlanuvchi telefon va yotiq holatda kontent markazga yig'iladi."
                ),
                ChangeItem(
                    Icons.Rounded.Palette,
                    "Yangilangan Sozlamalar",
                    "Tartibli bo'limlar, ikonkali qatorlar, mavzu ko'rinishi va yuklovchi holat kartasi."
                ),
                ChangeItem(
                    Icons.Rounded.ContentPaste,
                    "Qulayroq bosh sahifa",
                    "Yuklash tugmasi pastda, bitta joylash tugmasi, yuklanish paytida skelet va toza sarlavha."
                )
            )
        ),
        ChangeEntry(
            id = "v1.1.0-tech",
            title = stringResource(R.string.whats_new_versiya_1_1_0_tezlik_va_ishonchlilik),
            date = null,
            items = listOf(
                ChangeItem(
                    Icons.Rounded.Bolt,
                    "Tezroq va yengilroq",
                    "Ilova silliqroq ishlaydi, o'rnatish fayli ancha kichraydi."
                ),
                ChangeItem(
                    Icons.Rounded.Shield,
                    "Play Protect bilan muammo yo'q",
                    "Maxsus imkoniyatlar xizmati olib tashlandi: faqat plitka va doimiy tugma qoldi."
                ),
                ChangeItem(
                    Icons.Rounded.Bolt,
                    "Barqaror ishlash",
                    "Tarix xavfsiz yoziladi, ro'yxatlar kamroq qayta chiziladi, surish foni faqat surish paytida ko'rinadi."
                )
            )
        )
    )

    val LATEST_ID: String = entries.first().id
}

/** Sarlavhadagi "Yangiliklar" tugmasi: yumshoq shisha doira, yangilik bo'lsa kichik nuqta bilan. */
@Composable
fun NewsButton(hasNews: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    val source = remember { MutableInteractionSource() }
    Box(modifier.size(44.dp)) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .pressScale(source)
                .glass(CircleShape, tint = scheme.primaryContainer, tintAlpha = 0.4f)
                .clickable(interactionSource = source, indication = null, role = Role.Button, onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Rounded.Notifications,
                contentDescription = stringResource(R.string.whats_new_xabarlar),
                tint = scheme.primary,
                modifier = Modifier.size(22.dp)
            )
        }
        if (hasNews) {
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 1.dp, end = 1.dp)
                    .size(12.dp)
                    .background(scheme.surface, CircleShape)
                    .padding(2.dp)
                    .background(scheme.primary, CircleShape)
            )
        }
    }
}

/** Elementlar birin-ketin yumshoq paydo bo'ladi (faqat bir marta, yengil). */
@Composable
private fun Modifier.softReveal(index: Int): Modifier {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) { progress.animateTo(1f, tween(durationMillis = 420, delayMillis = 60 + index * 70)) }
    return this.graphicsLayer {
        alpha = progress.value
        translationY = (1f - progress.value) * 24.dp.toPx()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatsNewSheet(onSeen: () -> Unit, onDismiss: () -> Unit) {
    LaunchedEffect(Unit) { onSeen() }
    val scheme = MaterialTheme.colorScheme
    // To'liq ekranli oyna: pastga surib bo'lmaydi. ✕, «Tushunarli» yoki orqaga tugmasi yopadi.
    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = false)
    ) {
        androidx.compose.material3.Surface(modifier = Modifier.fillMaxSize(), color = scheme.surface) {
            Column(Modifier.fillMaxSize()) {
                // Yumshoq rangli sarlavha
                Box(
                    Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(scheme.primaryContainer.copy(alpha = 0.45f), Color.Transparent)))
                        // Oyna to'liq ochilganda holat paneli (soat, batareya) ustiga chiqib ketmasligi uchun
                        .statusBarsPadding()
                        .padding(start = 24.dp, end = 16.dp, top = 16.dp, bottom = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(52.dp).clip(RoundedCornerShape(18.dp)).background(scheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Notifications, contentDescription = null, tint = scheme.onPrimaryContainer, modifier = Modifier.size(28.dp))
                        }
                        Spacer(Modifier.width(16.dp))
                        Column(Modifier.weight(1f)) {
                            Text(stringResource(R.string.whats_new_yangiliklar), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                            Text(
                                stringResource(R.string.whats_new_ilovada_nimalar_ozgardi),
                                style = MaterialTheme.typography.bodyMedium,
                                color = scheme.onSurfaceVariant
                            )
                        }
                        Box(
                            Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(scheme.onSurface.copy(alpha = 0.07f))
                                .clickable(role = Role.Button, onClick = onDismiss),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.common_yopish),
                                tint = scheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    itemsIndexed(Changelog.entries, key = { _, e -> e.id }, contentType = { _, _ -> "entry" }) { index, entry ->
                        EntryCard(entry, isLatest = entry.id == Changelog.LATEST_ID, modifier = Modifier.softReveal(index))
                    }
                }

                FilledTonalButton(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                        .height(52.dp)
                ) {
                    Text(stringResource(R.string.whats_new_tushunarli), style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Composable
private fun EntryCard(entry: ChangeEntry, isLatest: Boolean, modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxWidth()
            .glass(RoundedCornerShape(24.dp), tintAlpha = 0.6f)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(entry.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                entry.date?.let {
                    Text(it, style = MaterialTheme.typography.labelMedium, color = scheme.onSurfaceVariant)
                }
            }
            if (isLatest) {
                Spacer(Modifier.width(10.dp))
                Text(
                    stringResource(R.string.whats_new_yangi),
                    style = MaterialTheme.typography.labelMedium,
                    color = scheme.onPrimaryContainer,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(scheme.primaryContainer)
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }
        }
        // Uzun yozuvlarda dastlab bir nechta band ko'rinadi, qolganini "Hammasini ko'rish" ochadi
        var expanded by remember { mutableStateOf(false) }
        val limit = 5
        val shown = if (expanded || entry.items.size <= limit + 1) entry.items else entry.items.take(limit)
        shown.forEach { item ->
            Row(verticalAlignment = Alignment.Top) {
                Box(
                    Modifier.size(40.dp).clip(RoundedCornerShape(14.dp)).background(scheme.primary.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(item.icon, contentDescription = null, tint = scheme.primary, modifier = Modifier.size(22.dp))
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(item.title, style = MaterialTheme.typography.titleSmall)
                    Spacer(Modifier.height(2.dp))
                    Text(item.text, style = MaterialTheme.typography.bodyMedium, color = scheme.onSurfaceVariant)
                }
            }
        }
        if (entry.items.size > limit + 1) {
            androidx.compose.material3.TextButton(onClick = { expanded = !expanded }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text(if (expanded) "Kamroq ko'rsatish" else "Hammasini ko'rish (${entry.items.size})")
            }
        }
    }
}
