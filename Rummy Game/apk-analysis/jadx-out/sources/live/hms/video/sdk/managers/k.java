package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$j>] */
/* JADX INFO: compiled from: OnRoleChangeRequestManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    private final live.hms.video.e.p a;

    public k(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.j jVar) {
        kotlin.u.d.l.e(jVar, "params");
        ArrayList arrayList = new ArrayList();
        String strC = jVar.c();
        String strB = jVar.b();
        live.hms.video.sdk.models.l lVarQ = a().q(jVar.a());
        live.hms.video.sdk.models.z.b bVar = a().w().get(strB);
        if (bVar != null) {
            arrayList.add(new x.d(lVarQ, bVar, strC));
        }
        return arrayList;
    }
}
