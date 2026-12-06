package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.v;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$e>] */
/* JADX INFO: compiled from: HLSUpdateManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final live.hms.video.e.p a;

    public c(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "store");
        this.a = pVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0131  */
    public List<x> b(live.hms.video.sdk.models.k.e eVar) {
        live.hms.video.sdk.models.f fVar;
        kotlin.u.d.l.e(eVar, "params");
        live.hms.video.sdk.models.q qVarA = a().A();
        if (qVarA == null) {
            return kotlin.collections.o.i();
        }
        ArrayList arrayList = new ArrayList();
        v vVarB = qVarA.b();
        live.hms.video.sdk.models.e eVarC = qVarA.c();
        ArrayList<live.hms.video.sdk.models.f> arrayListC = eVar.c();
        boolean z = false;
        Long lD = (arrayListC == null || (fVar = (live.hms.video.sdk.models.f) kotlin.collections.m.H(arrayListC, 0)) == null) ? null : fVar.d();
        live.hms.video.sdk.models.k.g gVarA = eVar.a();
        boolean z2 = gVarA != null && gVarA.a();
        live.hms.video.sdk.models.k.g gVarA2 = eVar.a();
        boolean z3 = gVarA2 != null && gVarA2.b();
        v vVar = new v(Boolean.valueOf(z2 || z3), lD, new live.hms.video.sdk.models.g(z2, z3));
        if (!kotlin.u.d.l.a(vVarB == null ? null : vVarB.b(), vVar.b()) && (vVarB != null || kotlin.u.d.l.a(vVar.b(), Boolean.TRUE))) {
            arrayList.add(new x.g(HMSRoomUpdate.HLS_RECORDING_STATE_UPDATED));
            qVarA.n(vVar);
        }
        if (eVar.b()) {
            live.hms.video.sdk.models.e eVarC2 = qVarA.c();
            if ((eVarC2 == null ? null : eVarC2.b()) == null) {
                qVarA.o(new live.hms.video.sdk.models.e(eVar.b(), eVar.c()));
            } else {
                live.hms.video.sdk.models.e eVarC3 = qVarA.c();
                ArrayList<live.hms.video.sdk.models.f> arrayListB = eVarC3 == null ? null : eVarC3.b();
                ArrayList<live.hms.video.sdk.models.f> arrayListC2 = eVar.c();
                if (arrayListC2 != null) {
                    for (live.hms.video.sdk.models.f fVar2 : arrayListC2) {
                        if (arrayListB != null) {
                            arrayListB.add(fVar2);
                        }
                    }
                }
                qVarA.o(new live.hms.video.sdk.models.e(eVar.b(), arrayListB));
            }
        } else {
            qVarA.o(new live.hms.video.sdk.models.e(false, null));
        }
        Boolean boolValueOf = eVarC == null ? null : Boolean.valueOf(eVarC.a());
        live.hms.video.sdk.models.e eVarC4 = qVarA.c();
        if (!kotlin.u.d.l.a(boolValueOf, eVarC4 != null ? Boolean.valueOf(eVarC4.a()) : null)) {
            if (eVarC != null) {
                arrayList.add(new x.g(HMSRoomUpdate.HLS_STREAMING_STATE_UPDATED));
            } else {
                live.hms.video.sdk.models.e eVarC5 = qVarA.c();
                if (eVarC5 != null && eVarC5.a()) {
                    z = true;
                }
                if (z) {
                    arrayList.add(new x.g(HMSRoomUpdate.HLS_STREAMING_STATE_UPDATED));
                }
            }
        }
        return arrayList;
    }
}
