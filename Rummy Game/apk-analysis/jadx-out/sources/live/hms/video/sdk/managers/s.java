package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$c0>] */
/* JADX INFO: compiled from: TrackUpdateRequestedManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    private final live.hms.video.e.p a;

    public s(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    private final List<x> b(boolean z, String str, live.hms.video.media.tracks.i iVar) {
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.h hVarN = a().n();
        live.hms.video.sdk.models.l lVarQ = a().q(str);
        if (hVarN != null && iVar != null) {
            if (z) {
                if (iVar instanceof live.hms.video.media.tracks.c) {
                    ((live.hms.video.media.tracks.c) iVar).u(z);
                } else if (iVar instanceof live.hms.video.media.tracks.e) {
                    ((live.hms.video.media.tracks.e) iVar).y(z);
                }
                arrayList.add(new x.h(HMSTrackUpdate.TRACK_MUTED, iVar, hVarN));
            }
            arrayList.add(new x.e(iVar, lVarQ, z));
        }
        return arrayList;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    public final List<x> c(live.hms.video.sdk.models.k.c cVar) {
        live.hms.video.media.tracks.i[] iVarArrA;
        ArrayList arrayList;
        kotlin.u.d.l.e(cVar, "params");
        HMSTrackType hMSTrackTypeA = HMSTrackType.Companion.a(cVar.d());
        live.hms.video.sdk.models.h hVarN = a().n();
        ArrayList arrayList2 = null;
        if (hVarN == null || (iVarArrA = hVarN.a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            int length = iVarArrA.length;
            int i = 0;
            while (i < length) {
                live.hms.video.media.tracks.i iVar = iVarArrA[i];
                i++;
                String strC = cVar.c();
                boolean z = true;
                if ((strC == null || strC.length() == 0) || kotlin.u.d.l.a(iVar.c(), cVar.c())) {
                    String strD = cVar.d();
                    if (!(strD == null || strD.length() == 0) && iVar.f() != hMSTrackTypeA) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(iVar);
                }
            }
        }
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                kotlin.collections.t.u(arrayList2, b(cVar.a(), cVar.b(), (live.hms.video.media.tracks.i) it.next()));
            }
        }
        return arrayList2 == null ? kotlin.collections.o.i() : arrayList2;
    }

    public List<x> d(live.hms.video.sdk.models.k.c0 c0Var) {
        live.hms.video.media.tracks.i[] iVarArrA;
        kotlin.u.d.l.e(c0Var, "params");
        live.hms.video.sdk.models.h hVarN = a().n();
        live.hms.video.media.tracks.i iVar = null;
        if (hVarN != null && (iVarArrA = hVarN.a()) != null) {
            int i = 0;
            int length = iVarArrA.length;
            while (i < length) {
                live.hms.video.media.tracks.i iVar2 = iVarArrA[i];
                i++;
                if (kotlin.u.d.l.a(iVar2.e(), c0Var.b())) {
                    iVar = iVar2;
                    break;
                }
            }
        }
        return b(c0Var.c(), c0Var.a(), iVar);
    }
}
