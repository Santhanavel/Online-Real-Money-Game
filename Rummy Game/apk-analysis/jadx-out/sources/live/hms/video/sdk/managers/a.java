package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.u;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.io.Closeable] */
/* JADX INFO: compiled from: ActiveSpeakerManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Object<live.hms.video.sdk.models.k.x> {
    private final live.hms.video.e.p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private live.hms.video.e.e f6359b;
    private live.hms.video.sdk.models.l c;

    public a(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.x xVar) {
        kotlin.u.d.l.e(xVar, "params");
        live.hms.video.e.e eVar = this.f6359b;
        if (eVar != null) {
            List<u> listA = xVar.a();
            ArrayList arrayList = new ArrayList(kotlin.collections.p.r(listA, 10));
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(((u) it.next()).b(a()));
            }
            Object[] array = arrayList.toArray(new live.hms.video.sdk.models.t[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            eVar.a((live.hms.video.sdk.models.t[]) array);
        }
        ArrayList arrayList2 = new ArrayList();
        live.hms.video.sdk.models.l lVarN = a().n();
        kotlin.q qVar = null;
        if (lVarN != null) {
            if (xVar.a().isEmpty()) {
                arrayList2.add(new x.f(HMSPeerUpdate.NO_DOMINANT_SPEAKER, lVarN));
                this.c = null;
            } else {
                u uVar = xVar.a().get(0);
                if (!kotlin.u.d.l.a(uVar.a(), lVarN == null ? null : lVarN.i())) {
                    lVarN = a().q(uVar.a());
                }
                if (lVarN != null) {
                    if (!kotlin.u.d.l.a(lVarN, this.c)) {
                        arrayList2.add(new x.f(HMSPeerUpdate.BECAME_DOMINANT_SPEAKER, lVarN));
                        this.c = lVarN;
                    }
                    qVar = kotlin.q.a;
                }
                if (qVar == null) {
                    HMSLogger.b("ActiveSpeakerManager", "onActiveSpeakerInfoReceived: no peer found for " + uVar + ", store=" + a());
                }
            }
            qVar = kotlin.q.a;
        }
        if (qVar == null) {
            HMSLogger.b("ActiveSpeakerManager", "Local Peer is null");
        }
        return arrayList2;
    }

    public final void c(live.hms.video.e.e eVar) {
        this.f6359b = eVar;
    }

    public void close() {
        this.f6359b = null;
        this.c = null;
    }
}
