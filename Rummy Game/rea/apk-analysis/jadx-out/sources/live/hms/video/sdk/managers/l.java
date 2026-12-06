package live.hms.video.sdk.managers;

import in.juspay.hypersdk.core.Labels;
import java.util.ArrayList;
import java.util.List;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$a0>] */
/* JADX INFO: compiled from: OnTrackAddManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    private final live.hms.video.e.p a;

    /* JADX INFO: compiled from: OnTrackAddManager.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSTrackType.values().length];
            iArr[HMSTrackType.AUDIO.ordinal()] = 1;
            iArr[HMSTrackType.VIDEO.ordinal()] = 2;
            a = iArr;
        }
    }

    public l(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    private final void a(live.hms.video.sdk.models.n nVar, live.hms.video.media.tracks.i iVar) {
        if (!kotlin.u.d.l.a(iVar.c(), "regular")) {
            nVar.c().add(iVar);
            return;
        }
        int i = a.a[iVar.f().ordinal()];
        if (i == 1) {
            nVar.s((live.hms.video.media.tracks.f) iVar);
        } else {
            if (i != 2) {
                return;
            }
            nVar.t((live.hms.video.media.tracks.g) iVar);
        }
    }

    public live.hms.video.e.p b() {
        return this.a;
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
            kotlin.collections.t.v(arrayList, d(zVar, a0Var.a().a()));
        }
        return arrayList;
    }

    public final x[] d(live.hms.video.sdk.models.k.z zVar, String str) {
        kotlin.u.d.l.e(zVar, Labels.Device.DATA);
        kotlin.u.d.l.e(str, "peerId");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.l lVarQ = b().q(str);
        Boolean boolValueOf = null;
        if (lVarQ != null) {
            live.hms.video.sdk.models.n nVar = (live.hms.video.sdk.models.n) lVarQ;
            live.hms.video.media.tracks.i iVarY = b().y(zVar.c());
            if (iVarY != null) {
                b().M(zVar);
                a(nVar, iVarY);
                boolValueOf = Boolean.valueOf(arrayList.add(new x.h(HMSTrackUpdate.TRACK_ADDED, iVarY, lVarQ)));
            }
            if (boolValueOf == null) {
                b().c(zVar, str);
                kotlin.q qVar = kotlin.q.a;
            }
        }
        Object[] array = arrayList.toArray(new x[0]);
        if (array != null) {
            return (x[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
