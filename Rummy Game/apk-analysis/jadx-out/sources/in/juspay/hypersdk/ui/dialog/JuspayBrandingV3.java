package in.juspay.hypersdk.ui.dialog;

import android.app.Dialog;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Deprecated
public abstract class JuspayBrandingV3 implements JuspayBranding {
    public abstract int createWaitingDialogWithLayout();

    public abstract void onWaitingDialogCreated(Dialog dialog);
}
