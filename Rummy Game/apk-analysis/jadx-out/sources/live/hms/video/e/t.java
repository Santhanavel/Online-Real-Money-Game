package live.hms.video.e;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import live.hms.video.media.settings.HMSSimulcastLayer;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;
import live.hms.video.sdk.models.y;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$k>] */
/* JADX INFO: compiled from: TrackLayerUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    private final p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6267b;

    public t(p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
        this.f6267b = "TrackLayerUpdateManager";
    }

    public p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.C0390k c0390k) {
        kotlin.u.d.l.e(c0390k, "params");
        ArrayList arrayList = new ArrayList();
        HMSLogger.a.n(this.f6267b, kotlin.u.d.l.l("OnTrackLayerUpdate params: ", c0390k));
        Map<String, y> mapA = c0390k.a();
        if (mapA != null) {
            for (Map.Entry<String, y> entry : mapA.entrySet()) {
                String key = entry.getKey();
                y value = entry.getValue();
                live.hms.video.media.tracks.i iVarY = a().y(key);
                if (iVarY != null && (iVarY instanceof live.hms.video.media.tracks.g)) {
                    live.hms.video.media.tracks.g gVar = (live.hms.video.media.tracks.g) iVarY;
                    if (value.a() != gVar.w()) {
                        boolean z = value.a() == HMSSimulcastLayer.NONE;
                        boolean zP = gVar.p();
                        gVar.r(z);
                        if (z != zP) {
                            live.hms.video.sdk.models.l lVarR = a().r(iVarY.e());
                            x.h hVar = lVarR == null ? null : new x.h(z ? HMSTrackUpdate.TRACK_DEGRADED : HMSTrackUpdate.TRACK_RESTORED, iVarY, lVarR);
                            if (hVar != null) {
                                arrayList.add(hVar);
                            }
                        }
                    }
                }
            }
        }
        HMSLogger.a.n(this.f6267b, kotlin.u.d.l.l("Updates: ", arrayList));
        return arrayList;
    }
}
