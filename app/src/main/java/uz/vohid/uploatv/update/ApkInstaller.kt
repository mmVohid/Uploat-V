package uz.vohid.uploatv.update

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.core.content.FileProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

/** Yangi versiya APK'sini GitHub Releases'dan yuklab, imzosini tekshiradi va o'rnatishni boshlaydi. */
object ApkInstaller {
    sealed interface State {
        data object Idle : State
        data class Downloading(val progress: Float) : State
        data class Ready(val file: File) : State
        data class Failed(val message: String) : State
    }

    /** Releaselarda APK doim shu nom bilan yuklanadi, shuning uchun havola o'zgarmaydi. */
    private const val APK_URL = "https://github.com/mmVohid/Uploat-V/releases/latest/download/Uploat-V.apk"
    private const val MIN_BYTES = 1_000_000L

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var job: Job? = null
    private val _state = MutableStateFlow<State>(State.Idle)
    val state: StateFlow<State> = _state.asStateFlow()

    fun start(context: Context) {
        if (job?.isActive == true) return
        val app = context.applicationContext
        _state.value = State.Downloading(0f)
        job = scope.launch {
            _state.value = runCatching { download(app) }.fold(
                onSuccess = { State.Ready(it) },
                onFailure = { State.Failed(it.message ?: "Yuklab bo'lmadi") },
            )
        }
    }

    fun reset() {
        if (job?.isActive != true) _state.value = State.Idle
    }

    private fun download(app: Context): File {
        val dir = File(app.cacheDir, "updates").apply { mkdirs() }
        val part = File(dir, "Uploat-V.apk.part")
        val target = File(dir, "Uploat-V.apk")
        part.delete()
        target.delete()
        val conn = URL(APK_URL).openConnection() as HttpURLConnection
        try {
            conn.connectTimeout = 15_000
            conn.readTimeout = 20_000
            conn.instanceFollowRedirects = true
            conn.setRequestProperty("User-Agent", "Uploat-V")
            if (conn.responseCode != 200) throw IllegalStateException("Server javobi: ${conn.responseCode}")
            val total = conn.contentLengthLong
            var read = 0L
            var lastUi = 0L
            conn.inputStream.use { input ->
                part.outputStream().use { out ->
                    val buf = ByteArray(64 * 1024)
                    while (true) {
                        val n = input.read(buf)
                        if (n < 0) break
                        out.write(buf, 0, n)
                        read += n
                        val now = System.currentTimeMillis()
                        if (total > 0 && now - lastUi > 200) {
                            lastUi = now
                            _state.value = State.Downloading((read.toFloat() / total).coerceIn(0f, 1f))
                        }
                    }
                }
            }
            if (part.length() < MIN_BYTES || (total > 0 && part.length() != total)) {
                part.delete()
                throw IllegalStateException("Fayl to'liq yuklanmadi")
            }
        } finally {
            conn.disconnect()
        }
        if (!part.renameTo(target)) throw IllegalStateException("Faylni saqlab bo'lmadi")
        verify(app, target)
        return target
    }

    private fun sha(bytes: ByteArray) = MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }

    /** APK shu ilovaniki ekanini va o'rnatilgan versiya bilan bir xil kalit bilan imzolanganini tekshiradi. */
    private fun verify(app: Context, file: File) {
        val pm = app.packageManager
        val archive = pm.getPackageArchiveInfo(file.absolutePath, PackageManager.GET_SIGNING_CERTIFICATES)
            ?: throw IllegalStateException("APK fayli buzuq")
        if (archive.packageName != app.packageName) {
            file.delete()
            throw IllegalStateException("Bu boshqa ilovaning fayli")
        }
        val newSigs = archive.signingInfo?.apkContentsSigners?.map { sha(it.toByteArray()) }.orEmpty()
        val ownSigs = pm.getPackageInfo(app.packageName, PackageManager.GET_SIGNING_CERTIFICATES)
            .signingInfo?.apkContentsSigners?.map { sha(it.toByteArray()) }.orEmpty()
        if (newSigs.isEmpty() || newSigs.intersect(ownSigs.toSet()).isEmpty()) {
            file.delete()
            throw IllegalStateException("Imzo mos kelmadi: shu qurilmadagi versiya boshqa kalit bilan imzolangan. Yuklab olish sahifasidan o'rnating")
        }
    }

    /** O'rnatish oynasini ochadi; «noma'lum manba» ruxsati yo'q bo'lsa, avval shu sozlama ochiladi. */
    fun install(context: Context, file: File): Boolean {
        if (!context.packageManager.canRequestPackageInstalls()) {
            context.startActivity(
                Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${context.packageName}"))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            )
            return false
        }
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        context.startActivity(
            Intent(Intent.ACTION_VIEW)
                .setDataAndType(uri, "application/vnd.android.package-archive")
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK),
        )
        return true
    }
}
