package de.markusfisch.android.binaryeye.oacp

import android.content.Context
import android.content.Intent
import org.oacp.android.OacpParams
import org.oacp.android.OacpReceiver
import org.oacp.android.OacpResult

class OacpActionReceiver : OacpReceiver() {
    override fun onAction(
        context: Context,
        action: String,
        params: OacpParams,
        requestId: String?
    ): OacpResult? {
        return when {
            action.endsWith(".oacp.ACTION_SCAN_BARCODE") -> {
                launchApp(context)
                OacpResult.success("Opening BinaryEye to scan")
            }
            action.endsWith(".oacp.ACTION_SCAN_FROM_IMAGE") -> {
                launchApp(context)
                OacpResult.success("Opening BinaryEye image scanner")
            }
            action.endsWith(".oacp.ACTION_CREATE_BARCODE") -> {
                launchApp(context)
                OacpResult.success("Opening BinaryEye barcode creator")
            }
            else -> null
        }
    }

    private fun launchApp(context: Context) {
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }
}
