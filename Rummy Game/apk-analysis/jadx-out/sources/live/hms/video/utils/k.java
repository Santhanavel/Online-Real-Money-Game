package live.hms.video.utils;

import android.content.Context;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Iterator;
import java.util.List;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HMSPermissionsChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    private final List<e> a = kotlin.collections.o.k(new e("android.permission.RECORD_AUDIO", ErrorFactory.c.b(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "microphone", "RECORD_AUDIO permission not received.", false, null, null, 48, null)), new e("android.permission.CAMERA", ErrorFactory.c.b(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "camera", "CAMERA permission not received.", false, null, null, 48, null)));

    public final void a(Context context, String str) throws HMSException {
        Object next;
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        kotlin.u.d.l.e(str, Labels.System.PERMISSION);
        Iterator<T> it = this.a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.u.d.l.a(((e) next).b(), str));
        kotlin.u.d.l.c(next);
        e eVar = (e) next;
        if (androidx.core.content.d.b(context, eVar.b()) != 0) {
            throw eVar.a();
        }
    }
}
