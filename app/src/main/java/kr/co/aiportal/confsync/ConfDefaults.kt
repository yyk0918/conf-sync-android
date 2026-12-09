package kr.co.aiportal.confsync

import android.content.Context
import ca.pkay.rcloneexplorer.BuildConfig
import ca.pkay.rcloneexplorer.Items.SyncDirectionObject
import ca.pkay.rcloneexplorer.R

/**
 * Defaults for the "conf" edition (meeting-notes portal uploader).
 *
 * Everything here is switched by BuildConfig fields that are declared in
 * app/conf.gradle. For the upstream flavors (rs, oss) the values keep the
 * original Round Sync behaviour, so these hooks do nothing there.
 */
object ConfDefaults {

    /** Sync direction (SyncDirectionObject constant) preselected for a new task. */
    @JvmStatic
    fun newTaskDirection(): Int = BuildConfig.CONF_DEFAULT_TASK_DIRECTION

    /**
     * Extra warning shown under the direction description when the chosen
     * direction can delete files on the destination. Null when no warning.
     */
    @JvmStatic
    fun syncDeleteWarning(context: Context, direction: Int): String? {
        if (!BuildConfig.CONF_EDITION) {
            return null
        }
        return when (direction) {
            SyncDirectionObject.SYNC_LOCAL_TO_REMOTE,
            SyncDirectionObject.SYNC_REMOTE_TO_LOCAL,
            SyncDirectionObject.SYNC_BIDIRECTIONAL_INITIAL,
            SyncDirectionObject.SYNC_BIDIRECTIONAL -> context.getString(R.string.conf_sync_delete_warning)
            else -> null
        }
    }

    /**
     * Prefill options for a remote that is being created (not edited).
     * Only WebDAV is prefilled, and only when the build was given a portal
     * address (CONF_PORTAL_WEBDAV_URL); the address is never stored in the
     * repository.
     */
    @JvmStatic
    fun applyNewRemoteDefaults(providerName: String?, options: MutableMap<String, String>) {
        if (!BuildConfig.CONF_EDITION) {
            return
        }
        val portalUrl = BuildConfig.CONF_PORTAL_WEBDAV_URL
        if (providerName == "webdav" && portalUrl.isNotBlank()) {
            if (!options.containsKey("url")) {
                options["url"] = portalUrl
            }
            if (!options.containsKey("vendor")) {
                options["vendor"] = "other"
            }
        }
    }
}
