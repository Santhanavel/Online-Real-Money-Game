package p1.c.a.c.b.c;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.r;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static PendingIntent a(Context context, com.google.android.gms.auth.api.a.C0219a c0219a, HintRequest hintRequest, String str) {
        String strA;
        r.l(context, "context must not be null");
        r.l(hintRequest, "request must not be null");
        if (TextUtils.isEmpty(str)) {
            strA = c.a();
        } else {
            r.k(str);
            strA = str;
        }
        Intent intentPutExtra = new Intent("com.google.android.gms.auth.api.credentials.PICKER").putExtra("claimedCallingPackage", (String) null);
        intentPutExtra.putExtra("logSessionId", strA);
        com.google.android.gms.common.internal.safeparcel.d.d(hintRequest, intentPutExtra, "com.google.android.gms.credentials.HintRequest");
        return PendingIntent.getActivity(context, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, intentPutExtra, d.a | 134217728);
    }
}
