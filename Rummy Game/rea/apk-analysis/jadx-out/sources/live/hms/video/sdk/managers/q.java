package live.hms.video.sdk.managers;

import java.util.List;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$v>] */
/* JADX INFO: compiled from: RtmpUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    private final live.hms.video.e.p a;

    public q(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.v vVar) {
        kotlin.u.d.l.e(vVar, "params");
        live.hms.video.sdk.models.q qVarA = a().A();
        if (qVarA == null) {
            return kotlin.collections.o.i();
        }
        if (vVar instanceof live.hms.video.sdk.models.k.v.a) {
            live.hms.video.sdk.models.r rVarI = qVarA.i();
            Long lD = rVarI == null ? null : rVarI.d();
            live.hms.video.sdk.models.k.v.a aVar = (live.hms.video.sdk.models.k.v.a) vVar;
            live.hms.video.sdk.models.k.w wVarA = aVar.a();
            qVarA.s(new live.hms.video.sdk.models.r(true, wVarA != null ? wVarA.a() : null, aVar.b(), lD));
        } else if (vVar instanceof live.hms.video.sdk.models.k.v.b) {
            live.hms.video.sdk.models.r rVarI2 = qVarA.i();
            Long lC = rVarI2 == null ? null : rVarI2.c();
            live.hms.video.sdk.models.k.v.b bVar = (live.hms.video.sdk.models.k.v.b) vVar;
            live.hms.video.sdk.models.k.w wVarA2 = bVar.a();
            qVarA.s(new live.hms.video.sdk.models.r(false, wVarA2 != null ? wVarA2.a() : null, lC, bVar.b()));
        }
        return kotlin.collections.n.d(new x.g(HMSRoomUpdate.RTMP_STREAMING_STATE_UPDATED));
    }
}
