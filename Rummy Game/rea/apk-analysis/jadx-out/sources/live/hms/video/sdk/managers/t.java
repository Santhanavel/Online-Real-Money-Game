package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.v;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: UseCaseUpdateHmsRoom.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    private final String a = "UseCaseUpdateRecordingStreaming";

    public final List<x> a(live.hms.video.sdk.models.k.h hVar, live.hms.video.e.p pVar) {
        live.hms.video.e.v.a.d dVarC;
        Boolean boolA;
        live.hms.video.e.v.a.a aVarA;
        Boolean boolA2;
        live.hms.video.sdk.models.k.u uVarB;
        live.hms.video.sdk.models.k.f fVarA;
        live.hms.video.e.v.a.b bVarB;
        Boolean boolA3;
        live.hms.video.sdk.models.k.f fVarA2;
        live.hms.video.sdk.models.k.u uVarB2;
        live.hms.video.sdk.models.k.u uVarB3;
        live.hms.video.e.v.a.a aVarA2;
        live.hms.video.e.v.a.a aVarA3;
        live.hms.video.e.v.a.d dVarC2;
        kotlin.u.d.l.e(pVar, "store");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.q qVarA = pVar.A();
        if (hVar == null || qVarA == null) {
            HMSLogger.a.n(this.a, "Did NOT room values");
        } else {
            qVarA.v(Long.valueOf(hVar.f()));
            live.hms.video.e.v.a.c cVarC = hVar.c();
            boolean zBooleanValue = (cVarC == null || (dVarC = cVarC.c()) == null || (boolA = dVarC.a()) == null) ? false : boolA.booleanValue();
            live.hms.video.e.v.a.c cVarC2 = hVar.c();
            boolean zBooleanValue2 = (cVarC2 == null || (aVarA = cVarC2.a()) == null || (boolA2 = aVarA.a()) == null) ? false : boolA2.booleanValue();
            live.hms.video.sdk.models.k.y yVarG = hVar.g();
            boolean zA = (yVarG == null || (uVarB = yVarG.b()) == null) ? false : uVarB.a();
            live.hms.video.sdk.models.k.y yVarG2 = hVar.g();
            boolean zA2 = (yVarG2 == null || (fVarA = yVarG2.a()) == null) ? false : fVarA.a();
            live.hms.video.e.v.a.c cVarC3 = hVar.c();
            boolean zBooleanValue3 = (cVarC3 == null || (bVarB = cVarC3.b()) == null || (boolA3 = bVarB.a()) == null) ? false : boolA3.booleanValue();
            live.hms.video.sdk.models.k.y yVarG3 = hVar.g();
            ArrayList<live.hms.video.sdk.models.f> arrayListB = (yVarG3 == null || (fVarA2 = yVarG3.a()) == null) ? null : fVarA2.b();
            String strA = hVar.a();
            int iB = hVar.b();
            String strD = hVar.d();
            live.hms.video.sdk.models.a aVarA4 = qVarA.a();
            boolean z = aVarA4 != null && aVarA4.b();
            live.hms.video.sdk.models.r rVarI = qVarA.i();
            boolean z2 = rVarI != null && rVarI.b();
            live.hms.video.sdk.models.s sVarJ = qVarA.j();
            boolean z3 = sVarJ != null && sVarJ.b();
            live.hms.video.sdk.models.e eVarC = qVarA.c();
            boolean z4 = zBooleanValue3;
            boolean z5 = eVarC != null && eVarC.a();
            v vVarB = qVarA.b();
            boolean zA3 = vVarB == null ? false : kotlin.u.d.l.a(vVarB.b(), Boolean.TRUE);
            String strE = qVarA.e();
            boolean z6 = zA3;
            int iF = qVarA.f();
            String strH = qVarA.h();
            live.hms.video.sdk.models.k.y yVarG4 = hVar.g();
            Long lB = (yVarG4 == null || (uVarB2 = yVarG4.b()) == null) ? null : uVarB2.b();
            live.hms.video.sdk.models.k.y yVarG5 = hVar.g();
            qVarA.s(new live.hms.video.sdk.models.r(zA, null, lB, (yVarG5 == null || (uVarB3 = yVarG5.b()) == null) ? null : uVarB3.c()));
            live.hms.video.e.v.a.c cVarC4 = hVar.c();
            Long lB2 = (cVarC4 == null || (aVarA2 = cVarC4.a()) == null) ? null : aVarA2.b();
            live.hms.video.e.v.a.c cVarC5 = hVar.c();
            qVarA.m(new live.hms.video.sdk.models.a(zBooleanValue2, null, lB2, (cVarC5 == null || (aVarA3 = cVarC5.a()) == null) ? null : aVarA3.c()));
            live.hms.video.e.v.a.c cVarC6 = hVar.c();
            qVarA.t(new live.hms.video.sdk.models.s(zBooleanValue, null, (cVarC6 == null || (dVarC2 = cVarC6.c()) == null) ? null : dVarC2.b()));
            qVarA.o(new live.hms.video.sdk.models.e(zA2, arrayListB));
            live.hms.video.e.v.a.c cVarC7 = hVar.c();
            qVarA.n(new v(cVarC7 != null ? cVarC7.b() : null));
            qVarA.u(hVar.e());
            HMSLogger.a.n(this.a, "Set room values");
            if (z != zBooleanValue2) {
                arrayList.add(new x.g(HMSRoomUpdate.BROWSER_RECORDING_STATE_UPDATED));
            }
            if (z3 != zBooleanValue) {
                arrayList.add(new x.g(HMSRoomUpdate.SERVER_RECORDING_STATE_UPDATED));
            }
            if (z2 != zA) {
                arrayList.add(new x.g(HMSRoomUpdate.RTMP_STREAMING_STATE_UPDATED));
            }
            if (z5 != zA2) {
                arrayList.add(new x.g(HMSRoomUpdate.HLS_STREAMING_STATE_UPDATED));
            }
            if (!kotlin.u.d.l.a(strH, strD)) {
                arrayList.add(new x.g(HMSRoomUpdate.ROOM_ID_UPDATED));
                live.hms.video.sdk.models.q qVarA2 = pVar.A();
                if (qVarA2 != null) {
                    qVarA2.r(strD);
                }
            }
            if (!kotlin.u.d.l.a(strE, strA)) {
                arrayList.add(new x.g(HMSRoomUpdate.ROOM_NAME_UPDATED));
                live.hms.video.sdk.models.q qVarA3 = pVar.A();
                if (qVarA3 != null) {
                    qVarA3.p(strA);
                }
            }
            if (iF != iB) {
                arrayList.add(new x.g(HMSRoomUpdate.ROOM_PEER_COUNT_UPDATED));
                live.hms.video.sdk.models.q qVarA4 = pVar.A();
                if (qVarA4 != null) {
                    qVarA4.q(iB);
                }
            }
            if (z6 != z4) {
                arrayList.add(new x.g(HMSRoomUpdate.HLS_RECORDING_STATE_UPDATED));
            }
        }
        return arrayList;
    }
}
