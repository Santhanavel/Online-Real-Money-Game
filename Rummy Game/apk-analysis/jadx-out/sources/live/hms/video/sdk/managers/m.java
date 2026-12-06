package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.media.tracks.i>] */
/* JADX INFO: compiled from: OnTrackRemoveManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    private final live.hms.video.e.p a;

    /* JADX INFO: compiled from: OnTrackRemoveManager.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSTrackType.values().length];
            iArr[HMSTrackType.AUDIO.ordinal()] = 1;
            iArr[HMSTrackType.VIDEO.ordinal()] = 2;
            a = iArr;
        }
    }

    public m(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.media.tracks.i iVar) {
        kotlin.u.d.l.e(iVar, "params");
        ArrayList arrayList = new ArrayList();
        live.hms.video.e.p.b bVarZ = a().z(iVar.e());
        if (bVarZ != null) {
            live.hms.video.sdk.models.l lVarQ = a().q(bVarZ.a());
            Boolean boolValueOf = null;
            if (lVarQ != null) {
                live.hms.video.sdk.models.n nVar = (live.hms.video.sdk.models.n) lVarQ;
                if (kotlin.u.d.l.a(iVar.c(), "regular")) {
                    int i = a.a[iVar.f().ordinal()];
                    if (i == 1) {
                        nVar.s(null);
                    } else if (i == 2) {
                        nVar.t(null);
                    }
                } else {
                    lVarQ.c().remove(iVar);
                }
                boolValueOf = Boolean.valueOf(arrayList.add(new x.h(HMSTrackUpdate.TRACK_REMOVED, iVar, lVarQ)));
            }
            if (boolValueOf == null) {
                HMSLogger.b("OnTrackRemoveManager", kotlin.u.d.l.l("No peer found ", iVar));
            }
        }
        a().E(iVar);
        return arrayList;
    }
}
