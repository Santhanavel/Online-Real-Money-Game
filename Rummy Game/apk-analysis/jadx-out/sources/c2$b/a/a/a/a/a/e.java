package c2$b.a.a.a.a.a;

import android.content.Context;
import app.notifee.core.Logger;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static Context a;

    public static void a(Context context) {
        Logger.d(PaymentConstants.LogCategory.CONTEXT, "received application context");
        a = context;
    }
}
