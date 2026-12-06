package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$o>] */
/* JADX INFO: compiled from: OnPeerLeaveManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private final live.hms.video.e.p a;

    public f(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.o oVar) {
        kotlin.u.d.l.e(oVar, "params");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.l lVarQ = a().q(oVar.a());
        Boolean boolValueOf = null;
        if (lVarQ != null) {
            live.hms.video.sdk.models.n nVar = (live.hms.video.sdk.models.n) lVarQ;
            live.hms.video.media.tracks.f fVarB = nVar.b();
            if (fVarB != null) {
                arrayList.add(new x.h(HMSTrackUpdate.TRACK_REMOVED, fVarB, lVarQ));
                a().E(fVarB);
            }
            live.hms.video.media.tracks.g gVarK = nVar.k();
            if (gVarK != null) {
                arrayList.add(new x.h(HMSTrackUpdate.TRACK_REMOVED, gVarK, lVarQ));
                a().E(gVarK);
            }
            for (live.hms.video.media.tracks.i iVar : lVarQ.c()) {
                arrayList.add(new x.h(HMSTrackUpdate.TRACK_REMOVED, iVar, lVarQ));
                a().E(iVar);
            }
            nVar.s(null);
            nVar.t(null);
            lVarQ.c().clear();
            arrayList.add(new x.f(HMSPeerUpdate.PEER_LEFT, lVarQ));
            boolValueOf = Boolean.valueOf(a().F(lVarQ));
        }
        if (boolValueOf == null) {
            HMSLogger.b("OnPeerLeaveManager", "Received " + oVar + " for non-existent peer, store=" + a());
        }
        return arrayList;
    }
}
