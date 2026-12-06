package live.hms.video.sdk.managers;

import in.juspay.hypersdk.core.Labels;
import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$a0>] */
/* JADX INFO: compiled from: OnTrackUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    private final live.hms.video.e.p a;

    public n(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public final List<x> b(live.hms.video.sdk.models.k.z zVar, String str) {
        Object objValueOf;
        kotlin.u.d.l.e(zVar, Labels.Device.DATA);
        kotlin.u.d.l.e(str, "peerId");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.l lVarQ = a().q(str);
        Object objValueOf2 = null;
        if (lVarQ != null) {
            boolean z = true;
            if (!(!lVarQ.l())) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            live.hms.video.media.tracks.i iVarY = a().y(zVar.c());
            if (iVarY == null) {
                objValueOf = null;
            } else {
                if (!(iVarY instanceof live.hms.video.media.tracks.f) && !(iVarY instanceof live.hms.video.media.tracks.g)) {
                    z = false;
                }
                if (!z) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (iVarY.h() != zVar.e()) {
                    arrayList.add(new x.h(zVar.e() ? HMSTrackUpdate.TRACK_MUTED : HMSTrackUpdate.TRACK_UNMUTED, iVarY, lVarQ));
                }
                if (!kotlin.u.d.l.a(iVarY.a(), zVar.a())) {
                    arrayList.add(new x.h(HMSTrackUpdate.TRACK_DESCRIPTION_CHANGED, iVarY, lVarQ));
                }
                objValueOf = Boolean.valueOf(a().M(zVar));
            }
            if (objValueOf == null) {
                objValueOf2 = a().z(zVar.c()) != null ? Boolean.valueOf(a().N(str, zVar)) : null;
                if (objValueOf2 == null) {
                    HMSLogger.b("OnTrackUpdateManager", "onTrackUpdateNotification: Cannot find track for " + zVar + ", peer=" + lVarQ);
                    objValueOf2 = kotlin.q.a;
                }
            } else {
                objValueOf2 = objValueOf;
            }
        }
        if (objValueOf2 == null) {
            HMSLogger.b("OnTrackUpdateManager", "onTrackUpdateNotification: Cannot find respective peer for track=" + zVar + " , store=" + a());
        }
        return arrayList;
    }

    public List<x> c(live.hms.video.sdk.models.k.a0 a0Var) {
        kotlin.u.d.l.e(a0Var, "params");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.k.z[] zVarArrB = a0Var.b();
        int length = zVarArrB.length;
        int i = 0;
        while (i < length) {
            live.hms.video.sdk.models.k.z zVar = zVarArrB[i];
            i++;
            arrayList.addAll(b(zVar, a0Var.a().a()));
        }
        return arrayList;
    }
}
