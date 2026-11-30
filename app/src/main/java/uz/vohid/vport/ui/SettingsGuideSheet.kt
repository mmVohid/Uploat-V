package uz.vohid.vport.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import uz.vohid.vport.R

/** Sozlamalar bo'limi haqida qisqa tushuntirish: nima uchun va ichida nima bor. */
internal data class GuideSection(
    val icon: ImageVector,
    val title: String,
    val purpose: String,
    val inside: List<String>,
    val route: String
)

internal val SETTINGS_GUIDE = listOf(
    GuideSection(
        Icons.Rounded.Download,
        "Yuklash",
        "Videolar va musiqa qanday, qayerga va qanday tezlikda yuklanishi.",
        listOf(
            "Video va musiqa sifati, saqlash papkasi",
            "Tarmoq: faqat Wi‑Fi yoki mobil, tezlik chegarasi",
            "Ko'p havola, playlist va fayl nomi",
            "Bildirishnomalar, tovush, jim soatlar, xotira va kesh"
        ),
        SettingsRoutes.DOWNLOAD
    ),
    GuideSection(
        Icons.Rounded.Shield,
        "Maxfiylik",
        "Yuklashlaringizni yashirish va akkauntlar bilan ishlash.",
        listOf(
            "Inkognito: tarix saqlanmaydi",
            "Yuklashlarni barmoq izi yoki ekran qulfi bilan yopish",
            "Cookies: Instagram kabi saytlarga kirib yuklash"
        ),
        SettingsRoutes.PRIVACY
    ),
    GuideSection(
        Icons.Rounded.MusicNote,
        "Pleer",
        "Yuklangan musiqani ilova ichida tinglash qoidalari.",
        listOf("Tezlik", "Takrorlash va aralashtirish"),
        SettingsRoutes.PLAYER
    ),
    GuideSection(
        Icons.Rounded.Palette,
        "Tashqi ko'rinish",
        "Ilova qanday ko'rinishi.",
        listOf("Yorug' yoki qorong'i tema", "Asosiy rang", "AMOLED: to'q qora fon"),
        SettingsRoutes.APPEARANCE
    ),
    GuideSection(
        Icons.Rounded.Memory,
        "Yuklovchi",
        "Videolarni aslida yuklab beradigan dvigatel (yt-dlp). Video yuklanmasa, avval shu yerda yangilang.",
        listOf("Versiya va yangilash", "Yangilanish kanali va oldingi versiyaga qaytish", "Mutaxassislar uchun qo'shimcha buyruqlar"),
        SettingsRoutes.ENGINE
    ),
    GuideSection(
        Icons.Rounded.Build,
        "Muammolarni tekshirish",
        "Biror narsa ishlamasa, birinchi shu yerga kiring.",
        listOf("Ruxsatlar, internet va xotirani tekshirish", "Qo'llanma va ko'p so'raladigan savollar", "Xato jurnali va xabar berish"),
        SettingsRoutes.DIAG
    ),
    GuideSection(
        Icons.Rounded.Info,
        "Ilova haqida",
        "Versiya, yangilanishlar va dasturchi haqida.",
        listOf("Yangi versiyani yuklab o'rnatish", "Yuklashlar statistikasi", "Telegram kanal va litsenziyalar"),
        SettingsRoutes.ABOUT
    )
)

@Composable
internal fun SettingsGuideSheet(onDismiss: () -> Unit, onOpen: (String) -> Unit) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = false)
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
            Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.systemBars)) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 20.dp, end = 8.dp, top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(R.string.settings_guide_sheet_sozlamalar_qanday_tuzilgan), style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.common_yopish))
                    }
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp)
                        .padding(top = 8.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        stringResource(R.string.settings_guide_sheet_har_bir_bolim_nima_uchun_ekanini_bil),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    SETTINGS_GUIDE.forEach { s ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh, RoundedCornerShape(20.dp))
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    Modifier.size(40.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(s.icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(22.dp))
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(s.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                                TextButton(onClick = { onOpen(s.route) }) { Text(stringResource(R.string.common_ochish)) }
                            }
                            Text(s.purpose, style = MaterialTheme.typography.bodyMedium)
                            s.inside.forEach { line ->
                                Row {
                                    Text("•", color = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.width(8.dp))
                                    Text(line, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                    Text(
                        stringResource(R.string.settings_guide_sheet_maslahat_hamma_narsa_chalkashib_kets),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
