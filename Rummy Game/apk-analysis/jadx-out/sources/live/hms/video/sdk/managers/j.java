package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$s>] */
/* JADX INFO: compiled from: OnPolicyChangeManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    private final live.hms.video.e.p a;

    public j(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    private final live.hms.video.sdk.models.z.e b(live.hms.video.sdk.models.k.s sVar, live.hms.video.sdk.models.z.b bVar) {
        live.hms.video.sdk.models.z.f fVarE;
        if (bVar == null || (fVarE = bVar.e()) == null) {
            return null;
        }
        return fVarE.b();
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> c(live.hms.video.sdk.models.k.s sVar) {
        live.hms.video.sdk.models.h hVarN;
        live.hms.video.sdk.models.h hVarN2;
        kotlin.u.d.l.e(sVar, "params");
        ArrayList arrayList = new ArrayList();
        if (!a().w().isEmpty()) {
            live.hms.video.sdk.models.z.b bVarV = a().v();
            live.hms.video.sdk.models.z.b bVar = sVar.b().get(sVar.a());
            if (!kotlin.u.d.l.a(bVar == null ? null : bVar.a(), bVarV != null ? bVarV.a() : null) && (hVarN2 = a().n()) != null) {
                kotlin.u.d.l.c(bVar);
                hVarN2.m(bVar);
                arrayList.add(new x.f(HMSPeerUpdate.ROLE_CHANGED, hVarN2));
            }
        }
        a().I(sVar.b().get(sVar.a()));
        a().J(sVar.b());
        live.hms.video.sdk.models.z.b bVarV2 = a().v();
        if (bVarV2 != null && (hVarN = a().n()) != null) {
            hVarN.m(bVarV2);
        }
        a().K(b(sVar, a().v()));
        return arrayList;
    }
}
