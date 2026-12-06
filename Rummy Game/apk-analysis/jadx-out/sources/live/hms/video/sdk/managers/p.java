package live.hms.video.sdk.managers;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import live.hms.video.sdk.models.RecordingType;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$t>] */
/* JADX INFO: compiled from: RecordingUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    private final live.hms.video.e.p a;

    /* JADX INFO: compiled from: RecordingUpdateManager.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RecordingType.values().length];
            iArr[RecordingType.SFU.ordinal()] = 1;
            iArr[RecordingType.BROWSER.ordinal()] = 2;
            a = iArr;
        }
    }

    public p(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    private final List<x> c(RecordingType recordingType, boolean z, Long l, live.hms.video.sdk.models.k.w wVar) {
        x.g gVar;
        Long lC;
        live.hms.video.sdk.models.q qVarA = a().A();
        if (qVarA == null) {
            return kotlin.collections.o.i();
        }
        int i = a.a[recordingType.ordinal()];
        if (i == 1) {
            qVarA.t(new live.hms.video.sdk.models.s(z, null, l));
            gVar = new x.g(HMSRoomUpdate.SERVER_RECORDING_STATE_UPDATED);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (z) {
                lC = l;
            } else {
                live.hms.video.sdk.models.a aVarA = qVarA.a();
                lC = aVarA == null ? null : aVarA.c();
            }
            if (z) {
                live.hms.video.sdk.models.a aVarA2 = qVarA.a();
                l = aVarA2 == null ? null : aVarA2.d();
            }
            qVarA.m(new live.hms.video.sdk.models.a(z, wVar != null ? wVar.a() : null, lC, l));
            gVar = new x.g(HMSRoomUpdate.BROWSER_RECORDING_STATE_UPDATED);
        }
        return kotlin.collections.n.d(gVar);
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.t tVar) {
        kotlin.u.d.l.e(tVar, "params");
        if (tVar instanceof live.hms.video.sdk.models.k.t.a) {
            live.hms.video.sdk.models.k.t.a aVar = (live.hms.video.sdk.models.k.t.a) tVar;
            return c(aVar.c(), true, aVar.b(), aVar.a());
        }
        if (!(tVar instanceof live.hms.video.sdk.models.k.t.b)) {
            throw new NoWhenBranchMatchedException();
        }
        live.hms.video.sdk.models.k.t.b bVar = (live.hms.video.sdk.models.k.t.b) tVar;
        return c(bVar.c(), false, bVar.b(), bVar.a());
    }
}
