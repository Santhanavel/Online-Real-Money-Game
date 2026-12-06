package in.juspay.hypersdk.ui.dialog;

import android.app.Dialog;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Deprecated
public abstract class JuspayBrandingV2 implements JuspayBranding {
    public abstract int createEndWaitingDialogWithLayout();

    public abstract int createStartWaitingDialogWithLayout();

    public abstract void onEndWaitingDialogCreated(Dialog dialog);

    public abstract void onStartWaitingDialogCreated(Dialog dialog);
}
