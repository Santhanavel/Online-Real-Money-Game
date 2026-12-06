package in.juspay.hypersdk.core;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ClipboardListener implements ClipboardManager.OnPrimaryClipChangedListener, JuspayDuiHook {
    private static final String LOG_TAG = "ClipboardListener";
    private final Context context;
    private final JuspayServices juspayServices;
    private final OnClipboardChangeListener listener;

    public interface OnClipboardChangeListener {
        void onClipboardChange(ArrayList<String> arrayList);
    }

    public ClipboardListener(OnClipboardChangeListener onClipboardChangeListener, JuspayServices juspayServices) {
        this.listener = onClipboardChangeListener;
        this.context = juspayServices.getContext();
        this.juspayServices = juspayServices;
    }

    public static ArrayList<String> getClipboardItems(ClipboardManager clipboardManager, JuspayServices juspayServices) {
        Context context = juspayServices.getContext();
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        try {
            ClipData primaryClip = clipboardManager.getPrimaryClip();
            ArrayList<String> arrayList = new ArrayList<>();
            if (primaryClip == null) {
                sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, PaymentConstants.LogLevel.WARNING, Labels.System.CLIPBOARD, "missing", "clipdata");
                return new ArrayList<>();
            }
            for (int i = 0; i < primaryClip.getItemCount(); i++) {
                arrayList.add(String.valueOf(primaryClip.getItemAt(i).coerceToText(context)));
            }
            return arrayList;
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.CLIPBOARD, "Error while trying to get clipboard items", e2);
            return new ArrayList<>();
        }
    }

    private ClipboardManager getClipboardManager() {
        return (ClipboardManager) this.context.getSystemService("clipboard");
    }

    @Override // in.juspay.hypersdk.core.JuspayDuiHook
    public void attach(Activity activity) {
        if (getClipboardManager() != null) {
            getClipboardManager().addPrimaryClipChangedListener(this);
        }
    }

    @Override // in.juspay.hypersdk.core.JuspayDuiHook
    public void detach(Activity activity) {
        ClipboardManager clipboardManager = getClipboardManager();
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this);
        }
    }

    @Override // in.juspay.hypersdk.core.JuspayDuiHook
    public String execute(Activity activity, String str, JSONObject jSONObject, String str2) {
        return null;
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        ClipboardManager clipboardManager = getClipboardManager();
        if (clipboardManager != null) {
            this.listener.onClipboardChange(getClipboardItems(clipboardManager, this.juspayServices));
        }
    }
}
