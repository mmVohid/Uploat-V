package uz.vohid.vport.ui

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import uz.vohid.vport.R

/** Sozlamalar ichidagi qidiruv natijasi: bosilganda tegishli sahifa ochiladi. */
data class SettingsEntry(
    val title: String,
    val path: String,
    val route: String,
    val keywords: String = "",
    /** Sahifa ichidagi bo'lim sarlavhasi: qidiruvdan ochilganda shu joyga o'tkazilib, ajratib ko'rsatiladi. */
    val section: String = ""
)

/** Qidiruvdan ochilgan sahifada qaysi bo'lim ajratib ko'rsatilishi (bir martalik). */
/** Indeks yozuvi: matnlar resurs ID si sifatida saqlanadi, qidirishda tanlangan tilda o'qiladi. */
data class SettingsEntryDef(
    @StringRes val titleRes: Int,
    @StringRes val pathRes: Int,
    val route: String,
    @StringRes val keywordsRes: Int = 0,
    @StringRes val sectionRes: Int = 0
)

object SettingsFocus {
    var section by androidx.compose.runtime.mutableStateOf<String?>(null)
}

object SettingsIndex {
    val entries: List<SettingsEntryDef> = listOf(
        SettingsEntryDef(R.string.settings_download_standart_video_sifati, R.string.search_path_yuklash_video, SettingsRoutes.DL_VIDEO, keywordsRes = R.string.search_kw_standart_video_sifati, sectionRes = R.string.settings_download_video),
        SettingsEntryDef(R.string.search_saqlash_joyi_video, R.string.search_path_yuklash_video, SettingsRoutes.DL_VIDEO, keywordsRes = R.string.search_kw_saqlash_joyi_video, sectionRes = R.string.settings_download_video),
        SettingsEntryDef(R.string.settings_download_mp3_sifati, R.string.search_path_yuklash_musiqa, SettingsRoutes.DL_MUSIC, keywordsRes = R.string.search_kw_mp3_sifati, sectionRes = R.string.search_section_sifat),
        SettingsEntryDef(R.string.search_muqova_rasmi, R.string.search_path_yuklash_musiqa, SettingsRoutes.DL_MUSIC, keywordsRes = R.string.search_kw_muqova_rasmi, sectionRes = R.string.search_section_muqova_va_malumot),
        SettingsEntryDef(R.string.settings_download_musiqa_papkasi, R.string.search_path_yuklash_musiqa, SettingsRoutes.DL_MUSIC, keywordsRes = R.string.search_kw_musiqa_papkasi, sectionRes = R.string.settings_download_saqlash_joyi),
        SettingsEntryDef(R.string.search_tarmoq_wi_fi_yoki_mobil, R.string.search_path_yuklash_tarmoq_va_tezlik, SettingsRoutes.DL_NETWORK, keywordsRes = R.string.search_kw_tarmoq_wi_fi_yoki_mobil, sectionRes = R.string.search_section_tarmoq),
        SettingsEntryDef(R.string.search_bir_vaqtda_yuklashlar_soni, R.string.search_path_yuklash_tarmoq_va_tezlik, SettingsRoutes.DL_NETWORK, keywordsRes = R.string.search_kw_bir_vaqtda_yuklashlar_soni, sectionRes = R.string.search_section_tarmoq),
        SettingsEntryDef(R.string.settings_download_tezlik_chegarasi, R.string.search_path_yuklash_tarmoq_va_tezlik, SettingsRoutes.DL_NETWORK, keywordsRes = R.string.search_kw_tezlik_chegarasi, sectionRes = R.string.music_player_screen_tezlik),
        SettingsEntryDef(R.string.search_parcha_oqimlari, R.string.search_path_yuklash_tarmoq_va_tezlik, SettingsRoutes.DL_NETWORK, keywordsRes = R.string.search_kw_parcha_oqimlari, sectionRes = R.string.music_player_screen_tezlik),
        SettingsEntryDef(R.string.search_kop_havola_rejimi, R.string.search_path_yuklash_havolalar_va_fayl_nomi, SettingsRoutes.DL_LINKS, keywordsRes = R.string.search_kw_kop_havola_rejimi, sectionRes = R.string.search_section_kop_havola),
        SettingsEntryDef(R.string.search_playlist_yuklanganlarini_otkaz, R.string.search_path_yuklash_havolalar_va_fayl_nomi, SettingsRoutes.DL_LINKS, keywordsRes = R.string.search_kw_playlist_yuklanganlarini_otkaz, sectionRes = R.string.search_section_playlist),
        SettingsEntryDef(R.string.search_yodlangan_videolarni_tozalash, R.string.search_path_yuklash_havolalar_va_fayl_nomi, SettingsRoutes.DL_LINKS, keywordsRes = R.string.search_kw_yodlangan_videolarni_tozalash, sectionRes = R.string.search_section_playlist),
        SettingsEntryDef(R.string.search_fayl_nomi_shabloni, R.string.search_path_yuklash_havolalar_va_fayl_nomi, SettingsRoutes.DL_LINKS, keywordsRes = R.string.search_kw_fayl_nomi_shabloni, sectionRes = R.string.search_section_fayl_nomi),
        SettingsEntryDef(R.string.settings_download_batareya_cheklovisiz_ishlash, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_batareya_cheklovisiz_ishlash, sectionRes = R.string.search_section_qulaylik),
        SettingsEntryDef(R.string.search_bildirishnomada_buferdan_yukla, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_bildirishnomada_buferdan_yukla, sectionRes = R.string.search_section_qulaylik),
        SettingsEntryDef(R.string.search_bildirishnomalar, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_bildirishnomalar, sectionRes = R.string.search_bildirishnomalar),
        SettingsEntryDef(R.string.search_bildirishnoma_tovushi, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_bildirishnoma_tovushi, sectionRes = R.string.search_section_tovush),
        SettingsEntryDef(R.string.settings_notifications_jim_soatlar, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_jim_soatlar, sectionRes = R.string.settings_notifications_jim_soatlar),
        SettingsEntryDef(R.string.settings_notifications_hamma_tugaganda_bitta_xabar, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_hamma_tugaganda_bitta_xabar, sectionRes = R.string.search_section_xabar_korinishi),
        SettingsEntryDef(R.string.search_xabarda_tugmalar_pauza_ochish, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_xabarda_tugmalar_pauza_ochish, sectionRes = R.string.search_section_xabar_korinishi),
        SettingsEntryDef(R.string.search_tugash_signali_tebranish, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_tugash_signali_tebranish, sectionRes = R.string.search_section_tugash_signali),
        SettingsEntryDef(R.string.settings_download_keshni_tozalash, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_keshni_tozalash, sectionRes = R.string.search_section_kesh),
        SettingsEntryDef(R.string.search_inkognito_rejimi, R.string.common_maxfiylik, SettingsRoutes.PRIVACY, keywordsRes = R.string.search_kw_inkognito_rejimi),
        SettingsEntryDef(R.string.search_tarixni_saqlash_muddati, R.string.common_maxfiylik, SettingsRoutes.PRIVACY, keywordsRes = R.string.search_kw_tarixni_saqlash_muddati, sectionRes = R.string.search_section_tarix),
        SettingsEntryDef(R.string.settings_privacy_yuklashlarni_qulflash, R.string.common_maxfiylik, SettingsRoutes.PRIVACY, keywordsRes = R.string.search_kw_yuklashlarni_qulflash, sectionRes = R.string.search_section_qulf),
        SettingsEntryDef(R.string.search_cookies_va_akkauntlar, R.string.search_path_maxfiylik_cookies, SettingsRoutes.COOKIES, keywordsRes = R.string.search_kw_cookies_va_akkauntlar),
        SettingsEntryDef(R.string.search_mavzu_yorug_yoki_qorongi, R.string.common_tashqi_korinish, SettingsRoutes.APPEARANCE, keywordsRes = R.string.search_kw_mavzu_yorug_yoki_qorongi),
        SettingsEntryDef(R.string.search_aksent_rangi, R.string.common_tashqi_korinish, SettingsRoutes.APPEARANCE, keywordsRes = R.string.search_kw_aksent_rangi, sectionRes = R.string.search_aksent_rangi),
        SettingsEntryDef(R.string.search_amoled_sof_qora_fon, R.string.common_tashqi_korinish, SettingsRoutes.APPEARANCE, keywordsRes = R.string.search_kw_amoled_sof_qora_fon, sectionRes = R.string.search_section_qorongi_rejim),
        SettingsEntryDef(R.string.search_yangilanish_kanali_barqaror_ni, R.string.common_yuklovchi, SettingsRoutes.ENGINE, keywordsRes = R.string.search_kw_yangilanish_kanali_barqaror_ni, sectionRes = R.string.search_section_yangilanish_kanali),
        SettingsEntryDef(R.string.search_oldingi_yt_dlp_versiyasiga_qay, R.string.common_yuklovchi, SettingsRoutes.ENGINE, keywordsRes = R.string.search_kw_oldingi_yt_dlp_versiyasiga_qay, sectionRes = R.string.search_section_yangilanish_kanali),
        SettingsEntryDef(R.string.search_cookies_txt_import, R.string.search_path_maxfiylik_cookies, SettingsRoutes.COOKIES, keywordsRes = R.string.search_kw_cookies_txt_import, sectionRes = R.string.search_section_fayldan_import),
        SettingsEntryDef(R.string.main_activity_yt_dlp_yangilash, R.string.common_yuklovchi, SettingsRoutes.ENGINE, keywordsRes = R.string.search_kw_yt_dlp_yangilash, sectionRes = R.string.search_section_yangilanish),
        SettingsEntryDef(R.string.search_aniq_kesish_qismni_yuklash, R.string.search_path_yuklash_video, SettingsRoutes.DL_VIDEO, keywordsRes = R.string.search_kw_aniq_kesish_qismni_yuklash, sectionRes = R.string.search_section_qismni_yuklash),
        SettingsEntryDef(R.string.settings_notifications_xatolik_haqida_xabar, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_xatolik_haqida_xabar, sectionRes = R.string.search_bildirishnomalar),
        SettingsEntryDef(R.string.search_band_joy_video_va_musiqa_hajmi, R.string.search_path_yuklash_qulaylik_va_xotira, SettingsRoutes.DL_COMFORT, keywordsRes = R.string.search_kw_band_joy_video_va_musiqa_hajmi, sectionRes = R.string.search_section_xotira),
        SettingsEntryDef(R.string.search_pleer_standart_tezlik, R.string.common_pleer, SettingsRoutes.PLAYER, keywordsRes = R.string.search_kw_pleer_standart_tezlik, sectionRes = R.string.search_section_standart_tezlik),
        SettingsEntryDef(R.string.search_pleer_takrorlash, R.string.common_pleer, SettingsRoutes.PLAYER, keywordsRes = R.string.search_kw_pleer_takrorlash, sectionRes = R.string.music_player_screen_takrorlash),
        SettingsEntryDef(R.string.search_pleer_aralashtirish, R.string.common_pleer, SettingsRoutes.PLAYER, keywordsRes = R.string.search_kw_pleer_aralashtirish, sectionRes = R.string.search_section_tartib),
        SettingsEntryDef(R.string.search_qoshimcha_yt_dlp_argumentlari, R.string.common_yuklovchi, SettingsRoutes.ENGINE, keywordsRes = R.string.search_kw_qoshimcha_yt_dlp_argumentlari, sectionRes = R.string.search_section_qoshimcha_argumentlar),
        SettingsEntryDef(R.string.search_jonli_log_yt_dlp_chiqishi, R.string.common_yuklovchi, SettingsRoutes.ENGINE, keywordsRes = R.string.search_kw_jonli_log_yt_dlp_chiqishi, sectionRes = R.string.engine_log_screen_jonli_log),
        SettingsEntryDef(R.string.search_sozlamalar_qanday_tuzilgan_tus, R.string.common_sozlamalar, SettingsRoutes.MAIN, keywordsRes = R.string.search_kw_sozlamalar_qanday_tuzilgan_tus),
        SettingsEntryDef(R.string.common_muammolarni_tekshirish, R.string.common_sozlamalar, SettingsRoutes.DIAG, keywordsRes = R.string.search_kw_muammolarni_tekshirish),
        SettingsEntryDef(R.string.search_telegramda_xato_yuborish, R.string.search_path_muammolarni_tekshirish_xato_ju, SettingsRoutes.DIAG, keywordsRes = R.string.search_kw_telegramda_xato_yuborish, sectionRes = R.string.search_section_yordam_va_aloqa),
        SettingsEntryDef(R.string.settings_about_telegram_kanal, R.string.search_path_ilova_haqida_yangilanishlar, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_telegram_kanal, sectionRes = R.string.search_section_yangilanishlar),
        SettingsEntryDef(R.string.search_loyihani_qollab_quvvatlash, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_loyihani_qollab_quvvatlash, sectionRes = R.string.search_loyihani_qollab_quvvatlash),
        SettingsEntryDef(R.string.search_kop_soraladigan_savollar_faq, R.string.search_path_muammolarni_tekshirish_yordam, SettingsRoutes.FAQ, keywordsRes = R.string.search_kw_kop_soraladigan_savollar_faq),
        SettingsEntryDef(R.string.search_ilovani_yangilash_apk_yuklash, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_ilovani_yangilash_apk_yuklash),
        SettingsEntryDef(R.string.settings_about_ochiq_manba_litsenziyalari, R.string.common_ilova_haqida, SettingsRoutes.LICENSES, keywordsRes = R.string.search_kw_ochiq_manba_litsenziyalari),
        SettingsEntryDef(R.string.search_maxfiylik_malumotlar_qayerda, R.string.common_maxfiylik, SettingsRoutes.PRIVACY, keywordsRes = R.string.search_kw_maxfiylik_malumotlar_qayerda, sectionRes = R.string.search_section_dastur_maxfiyligi),
        SettingsEntryDef(R.string.search_statistika_yuklangan_fayllar_s, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_statistika_yuklangan_fayllar_s, sectionRes = R.string.search_section_statistika),
        SettingsEntryDef(R.string.search_versiya_tafsiloti_qurilma_malu, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_versiya_tafsiloti_qurilma_malu),
        SettingsEntryDef(R.string.search_muallif, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_muallif, sectionRes = R.string.search_muallif),
        SettingsEntryDef(R.string.whats_new_yangiliklar, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_yangiliklar),
        SettingsEntryDef(R.string.search_ilova_yangilanishini_tekshiris, R.string.common_ilova_haqida, SettingsRoutes.ABOUT, keywordsRes = R.string.search_kw_ilova_yangilanishini_tekshiris, sectionRes = R.string.search_section_yangilanishlar),
        SettingsEntryDef(R.string.search_yordam_va_qollanma, R.string.search_path_muammolarni_tekshirish_yordam, SettingsRoutes.GUIDE, keywordsRes = R.string.search_kw_yordam_va_qollanma, sectionRes = R.string.search_section_yordam_va_aloqa),
        SettingsEntryDef(R.string.diagnostics_screen_xato_jurnali, R.string.common_muammolarni_tekshirish, SettingsRoutes.DIAG, keywordsRes = R.string.search_kw_xato_jurnali, sectionRes = R.string.search_section_yordam_va_aloqa),
        SettingsEntryDef(R.string.search_muammo_haqida_xabar_berish_iss, R.string.search_path_muammolarni_tekshirish_yordam, SettingsRoutes.DIAG, keywordsRes = R.string.search_kw_muammo_haqida_xabar_berish_iss, sectionRes = R.string.search_section_yordam_va_aloqa)
    )

    /** Apostrof, tire va registr farqlarini yo'qotadi: "Ko'p" va "kop" bir xil topiladi. */
    fun normalize(s: String): String = s.lowercase().replace(Regex("[\\u0027\\u2019\\u02BB\\u02BC\\u2018`\\-\\u2011]"), "").replace("o\u02BB", "o")

    /**
     * Har bir so'z sarlavha, yo'l yoki kalit so'zlar ichida bo'lsa, qator mos keladi. Sarlavhadan boshlanganlar oldinda.
     * [resolve] resurs ID sini joriy til matniga aylantiradi (ilovada `context::getString`).
     */
    fun search(query: String, resolve: (Int) -> String): List<SettingsEntry> {
        val tokens = normalize(query).split(' ', '\t').filter { it.isNotBlank() }
        if (tokens.isEmpty()) return emptyList()
        fun str(id: Int) = if (id == 0) "" else resolve(id)
        return entries
            .map { SettingsEntry(str(it.titleRes), str(it.pathRes), it.route, str(it.keywordsRes), str(it.sectionRes)) }
            .filter { e ->
                val haystack = normalize("${e.title} ${e.path} ${e.keywords}")
                tokens.all { it in haystack }
            }
            .sortedBy { e -> if (normalize(e.title).startsWith(tokens.first())) 0 else 1 }
    }
}
