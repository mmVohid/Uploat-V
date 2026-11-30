package uz.vohid.vport.download

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** Xabardagi tugmalar: hamma yuklashni pauza qilish, davom ettirish yoki bekor qilish. */
class NotificationActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val items = DownloadManager.items.value
        when (intent.action) {
            ACTION_PAUSE -> items.filter { it.isActive }.forEach { DownloadManager.pause(it.id) }
            ACTION_CANCEL -> items.filter { it.isActive }.forEach { DownloadManager.cancel(it.id) }
            ACTION_RESUME -> {
                items.filter { it.paused }.forEach { DownloadManager.resume(it.id) }
                context.getSystemService(NotificationManager::class.java).cancel(DownloadService.PAUSED_ID)
            }
        }
    }

    companion object {
        const val ACTION_PAUSE = "uz.vohid.vport.action.PAUSE_ALL"
        const val ACTION_CANCEL = "uz.vohid.vport.action.CANCEL_ALL"
        const val ACTION_RESUME = "uz.vohid.vport.action.RESUME_ALL"
    }
}
