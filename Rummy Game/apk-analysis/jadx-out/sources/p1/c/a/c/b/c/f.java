package p1.c.a.c.b.c;

import android.app.PendingIntent;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.r;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements com.google.android.gms.auth.api.credentials.a {
    @Override // com.google.android.gms.auth.api.credentials.a
    public final PendingIntent a(com.google.android.gms.common.api.d dVar, HintRequest hintRequest) {
        r.l(dVar, "client must not be null");
        r.l(hintRequest, "request must not be null");
        com.google.android.gms.auth.api.a.C0219a c0219aQ0 = ((h) dVar.j(com.google.android.gms.auth.api.a.d)).q0();
        return g.a(dVar.k(), c0219aQ0, hintRequest, c0219aQ0.f());
    }
}
