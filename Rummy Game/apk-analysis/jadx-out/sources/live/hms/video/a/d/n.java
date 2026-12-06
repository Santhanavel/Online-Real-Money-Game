package live.hms.video.a.d;

import live.hms.video.media.settings.HMSSimulcastLayer;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;

/* JADX INFO: compiled from: TrackDegrader.kt */
/* JADX INFO: loaded from: classes3.dex */
public class n {
    private final live.hms.video.e.p a;

    public n(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "sdkStore");
        this.a = pVar;
    }

    private final x.h d(live.hms.video.media.tracks.g gVar, boolean z) {
        live.hms.video.media.tracks.i iVarY;
        HMSTrackUpdate hMSTrackUpdate = z ? HMSTrackUpdate.TRACK_DEGRADED : HMSTrackUpdate.TRACK_RESTORED;
        live.hms.video.sdk.models.l lVarR = this.a.r(gVar.e());
        if (lVarR == null || (iVarY = this.a.y(gVar.e())) == null) {
            return null;
        }
        return new x.h(hMSTrackUpdate, iVarY, lVarR);
    }

    private final void e(boolean z, live.hms.video.media.tracks.k kVar) {
        kVar.r(z);
        if (kVar instanceof live.hms.video.media.tracks.g) {
            if (z) {
                ((live.hms.video.media.tracks.g) kVar).A(HMSSimulcastLayer.NONE);
            } else {
                ((live.hms.video.media.tracks.g) kVar).A(HMSSimulcastLayer.HIGH);
            }
        }
    }

    private final boolean f(boolean z, live.hms.video.media.tracks.k kVar) {
        return z != kVar.p();
    }

    public final x.h c(boolean z, live.hms.video.media.tracks.g gVar) {
        kotlin.u.d.l.e(gVar, "track");
        if (!f(z, gVar)) {
            return null;
        }
        e(z, gVar);
        return d(gVar, z);
    }
}
