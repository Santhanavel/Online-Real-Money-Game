package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.List;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$p>] */
/* JADX INFO: compiled from: InitialPeerListManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private final live.hms.video.e.p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f6360b;
    private final e c;
    private final String d;

    public d(live.hms.video.e.p pVar, l lVar, e eVar) {
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(lVar, "onTrackAddManager");
        kotlin.u.d.l.e(eVar, "onPeerJoinManager");
        this.a = pVar;
        this.f6360b = lVar;
        this.c = eVar;
        this.d = d.class.getSimpleName();
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.p pVar) {
        kotlin.u.d.l.e(pVar, "params");
        ArrayList arrayList = new ArrayList();
        String str = this.d;
        kotlin.u.d.l.d(str, "TAG");
        live.hms.video.sdk.models.k.h hVarD = pVar.d();
        HMSLogger.a(str, kotlin.u.d.l.l("session id : ", hVarD == null ? null : hVarD.e()));
        String str2 = this.d;
        kotlin.u.d.l.d(str2, "TAG");
        live.hms.video.sdk.models.k.h hVarD2 = pVar.d();
        HMSLogger.a(str2, kotlin.u.d.l.l("room id : ", hVarD2 != null ? hVarD2.d() : null));
        live.hms.video.sdk.models.k.l[] lVarArrB = pVar.b();
        int length = lVarArrB.length;
        int i = 0;
        while (i < length) {
            live.hms.video.sdk.models.k.l lVar = lVarArrB[i];
            i++;
            arrayList.addAll(this.c.b(lVar.g()));
            live.hms.video.sdk.models.k.z[] zVarArrF = lVar.f();
            int length2 = zVarArrF.length;
            int i2 = 0;
            while (i2 < length2) {
                live.hms.video.sdk.models.k.z zVar = zVarArrF[i2];
                i2++;
                kotlin.collections.t.v(arrayList, this.f6360b.d(zVar, lVar.d()));
            }
        }
        arrayList.addAll(new t().a(pVar.d(), a()));
        return arrayList;
    }
}
