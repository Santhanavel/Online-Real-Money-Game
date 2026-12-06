package live.hms.video.sdk.managers;

import java.util.List;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$n>] */
/* JADX INFO: compiled from: OnPeerJoinManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private final live.hms.video.e.p a;

    public e(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.n nVar) {
        kotlin.u.d.l.e(nVar, "params");
        return kotlin.collections.n.d(new x.f(HMSPeerUpdate.PEER_JOINED, a().a(nVar)));
    }
}
