package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$l>] */
/* JADX INFO: compiled from: OnPeerUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    private final live.hms.video.e.p a;

    public i(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.l lVar) {
        live.hms.video.sdk.models.z.b bVarE;
        kotlin.u.d.l.e(lVar, "remotePeer");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.l lVarQ = a().q(lVar.d());
        String strA = (lVarQ == null || (bVarE = lVarQ.e()) == null) ? null : bVarE.a();
        String strE = lVar.e();
        String strG = lVarQ == null ? null : lVarQ.g();
        String strC = lVar.c().c();
        String strF = lVarQ != null ? lVarQ.f() : null;
        String strB = lVar.c().b();
        if (lVarQ != null) {
            Map<String, live.hms.video.sdk.models.z.b> mapW = a().w();
            if (!(mapW == null || mapW.isEmpty())) {
                live.hms.video.sdk.models.z.b bVar = a().w().get(strE);
                kotlin.u.d.l.c(bVar);
                lVarQ.m(bVar);
                if (!kotlin.u.d.l.a(strE, strA)) {
                    arrayList.add(new x.f(HMSPeerUpdate.ROLE_CHANGED, lVarQ));
                }
                if (!kotlin.u.d.l.a(strF, strB) && strB != null) {
                    lVarQ.n(strB);
                    arrayList.add(new x.f(HMSPeerUpdate.METADATA_CHANGED, lVarQ));
                }
                if (!kotlin.u.d.l.a(strG, strC)) {
                    lVarQ.o(strC);
                    arrayList.add(new x.f(HMSPeerUpdate.NAME_CHANGED, lVarQ));
                }
            }
        }
        return arrayList;
    }
}
