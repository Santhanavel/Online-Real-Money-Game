package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$q>] */
/* JADX INFO: compiled from: OnPeerNetworkUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private final live.hms.video.e.p a;

    public g(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.q qVar) {
        kotlin.u.d.l.e(qVar, "params");
        ArrayList arrayList = new ArrayList();
        for (live.hms.video.sdk.models.k.l lVar : qVar.a()) {
            live.hms.video.sdk.models.l lVarQ = a().q(lVar.d());
            if (lVarQ != null) {
                Integer numB = lVar.b();
                boolean z = false;
                if (numB != null) {
                    live.hms.video.a.g.j.b bVarH = lVarQ.h();
                    if (!numB.equals(bVarH == null ? null : Integer.valueOf(bVarH.a()))) {
                        z = true;
                    }
                }
                if (z) {
                    Integer numB2 = lVar.b();
                    lVarQ.p(new live.hms.video.a.g.j.b(numB2 == null ? -1 : numB2.intValue()));
                    arrayList.add(new x.f(HMSPeerUpdate.NETWORK_QUALITY_UPDATED, lVarQ));
                }
            }
        }
        return arrayList;
    }
}
