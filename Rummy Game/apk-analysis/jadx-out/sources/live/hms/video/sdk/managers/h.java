package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$r>] */
/* JADX INFO: compiled from: OnPeerRemovedManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    private final live.hms.video.e.p a;

    public h(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.r rVar) {
        kotlin.u.d.l.e(rVar, "params");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new x.c(rVar.a(), a().q(rVar.b()), rVar.c()));
        return arrayList;
    }
}
