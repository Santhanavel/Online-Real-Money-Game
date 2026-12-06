package live.hms.video.sdk.managers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import live.hms.video.sdk.models.x;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<live.hms.video.sdk.models.k$p>] */
/* JADX INFO: compiled from: ReconnectPeerListManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    private final live.hms.video.e.p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f6377b;
    private final m c;
    private final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f6378e;
    private final n f;
    private final i g;

    /* JADX INFO: compiled from: ReconnectPeerListManager.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.l<live.hms.video.sdk.models.n, Boolean> {
        final /* synthetic */ live.hms.video.sdk.models.k.p a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(live.hms.video.sdk.models.k.p pVar) {
            super(1);
            this.a = pVar;
        }

        public final boolean a(live.hms.video.sdk.models.n nVar) {
            kotlin.u.d.l.e(nVar, "it");
            HashMap<String, live.hms.video.sdk.models.k.l> mapC = this.a.c();
            if (mapC == null) {
                return true;
            }
            return true ^ mapC.containsKey(nVar.i());
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ Boolean invoke(live.hms.video.sdk.models.n nVar) {
            return Boolean.valueOf(a(nVar));
        }
    }

    public o(live.hms.video.e.p pVar, l lVar, m mVar, e eVar, f fVar, n nVar, i iVar) {
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(lVar, "onTrackAddManager");
        kotlin.u.d.l.e(mVar, "onTrackRemoveManager");
        kotlin.u.d.l.e(eVar, "onPeerJoinManager");
        kotlin.u.d.l.e(fVar, "onPeerLeaveManager");
        kotlin.u.d.l.e(nVar, "onTrackUpdateManager");
        kotlin.u.d.l.e(iVar, "onPeerUpdateManager");
        this.a = pVar;
        this.f6377b = lVar;
        this.c = mVar;
        this.d = eVar;
        this.f6378e = fVar;
        this.f = nVar;
        this.g = iVar;
    }

    public live.hms.video.e.p a() {
        return this.a;
    }

    public List<x> b(live.hms.video.sdk.models.k.p pVar) {
        Boolean boolValueOf;
        kotlin.u.d.l.e(pVar, "params");
        ArrayList arrayList = new ArrayList();
        live.hms.video.sdk.models.n[] nVarArrF = a().f(new a(pVar));
        int length = nVarArrF.length;
        int i = 0;
        while (i < length) {
            live.hms.video.sdk.models.n nVar = nVarArrF[i];
            i++;
            arrayList.addAll(this.f6378e.b(new live.hms.video.sdk.models.k.o(nVar.i(), nVar.e().a(), new live.hms.video.sdk.models.k.m(nVar.g(), nVar.f(), ""))));
        }
        live.hms.video.sdk.models.k.l[] lVarArrB = pVar.b();
        int length2 = lVarArrB.length;
        int i2 = 0;
        while (i2 < length2) {
            live.hms.video.sdk.models.k.l lVar = lVarArrB[i2];
            i2++;
            live.hms.video.sdk.models.l lVarQ = a().q(lVar.d());
            if (lVarQ == null) {
                boolValueOf = null;
            } else {
                ArrayList<live.hms.video.media.tracks.i> arrayList2 = new ArrayList(lVarQ.c());
                live.hms.video.media.tracks.a aVarB = lVarQ.b();
                if (aVarB != null) {
                    arrayList2.add(aVarB);
                }
                live.hms.video.media.tracks.k kVarK = lVarQ.k();
                if (kVarK != null) {
                    arrayList2.add(kVarK);
                }
                for (live.hms.video.media.tracks.i iVar : arrayList2) {
                    if (!lVar.a(iVar.e())) {
                        m mVar = this.c;
                        kotlin.u.d.l.d(iVar, "track");
                        arrayList.addAll(mVar.b(iVar));
                    }
                }
                live.hms.video.sdk.models.k.z[] zVarArrF = lVar.f();
                int length3 = zVarArrF.length;
                int i3 = 0;
                while (i3 < length3) {
                    live.hms.video.sdk.models.k.z zVar = zVarArrF[i3];
                    i3++;
                    if (lVarQ.j(zVar.c()) == null) {
                        kotlin.collections.t.v(arrayList, this.f6377b.d(zVar, lVarQ.i()));
                    } else {
                        arrayList.addAll(this.f.b(zVar, lVarQ.i()));
                    }
                }
                boolValueOf = Boolean.valueOf(arrayList.addAll(this.g.b(lVar)));
            }
            if (boolValueOf == null) {
                arrayList.addAll(this.d.b(lVar.g()));
                live.hms.video.sdk.models.k.z[] zVarArrF2 = lVar.f();
                int length4 = zVarArrF2.length;
                int i4 = 0;
                while (i4 < length4) {
                    live.hms.video.sdk.models.k.z zVar2 = zVarArrF2[i4];
                    i4++;
                    kotlin.collections.t.v(arrayList, this.f6377b.d(zVar2, lVar.d()));
                }
            }
        }
        live.hms.video.sdk.models.k.h hVarD = pVar.d();
        if (hVarD != null) {
            hVarD.h(pVar.a());
        }
        arrayList.addAll(new t().a(pVar.d(), a()));
        return arrayList;
    }
}
