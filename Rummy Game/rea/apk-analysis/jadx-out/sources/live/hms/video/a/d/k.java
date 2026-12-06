package live.hms.video.a.d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: SubscribeVideoTrackDegrader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends n implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final live.hms.video.e.p f6082b;
    private final kotlin.u.c.l<List<? extends x>, kotlin.q> c;
    private final live.hms.video.sdk.managers.local.muteonphonecall.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f6083e;
    private final p f;
    private final String g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SubscribeVideoTrackDegrader.kt */
    public /* synthetic */ class a extends kotlin.u.d.j implements kotlin.u.c.a<Collection<? extends live.hms.video.media.tracks.g>> {
        a(live.hms.video.sdk.managers.local.muteonphonecall.a aVar) {
            super(0, aVar, live.hms.video.sdk.managers.local.muteonphonecall.a.class, "getAllActiveVideoTracks", "getAllActiveVideoTracks()Ljava/util/Collection;", 0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Collection<live.hms.video.media.tracks.g> c() {
            return ((live.hms.video.sdk.managers.local.muteonphonecall.a) this.f5852b).a();
        }
    }

    public /* synthetic */ k(live.hms.video.e.p pVar, kotlin.u.c.l lVar, live.hms.video.sdk.managers.local.muteonphonecall.a aVar, j jVar, p pVar2, int i, kotlin.u.d.g gVar) {
        this(pVar, lVar, aVar, jVar, (i & 16) != 0 ? new p(new a(aVar)) : pVar2);
    }

    @Override // live.hms.video.a.d.f
    public Object a(int i, kotlin.t.d<? super kotlin.q> dVar) {
        HMSLogger.a(this.g, kotlin.u.d.l.l("The allowed videos is ", kotlin.t.j.a.b.c(i)));
        List<live.hms.video.media.tracks.g> listD = this.f.d(this.f6082b);
        HMSLogger.a(this.g, "Tracks sorted by priority");
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (live.hms.video.media.tracks.g gVar : listD) {
            if (i2 < i) {
                x.h hVarC = c(false, gVar);
                if (hVarC != null) {
                    kotlin.t.j.a.b.a(arrayList.add(hVarC));
                }
                i2++;
                HMSLogger.a(gVar.y(), "Setting not degraded");
                this.f6083e.c(System.currentTimeMillis(), false, gVar.e());
            } else {
                x.h hVarC2 = c(true, gVar);
                if (hVarC2 != null) {
                    kotlin.t.j.a.b.a(arrayList.add(hVarC2));
                }
                HMSLogger.a(gVar.y(), "Setting degraded");
                this.f6083e.c(System.currentTimeMillis(), true, gVar.e());
            }
            HMSLogger.a(this.g, "Degradation/Restoration applied.");
        }
        this.c.invoke(arrayList);
        this.f6083e.d();
        return kotlin.q.a;
    }

    @Override // live.hms.video.a.d.f
    public Object b(kotlin.t.d<? super Integer> dVar) {
        HMSLogger.a(this.g, "Getting total videos");
        Collection<live.hms.video.media.tracks.g> collectionA = this.d.a();
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(collectionA, 10));
        Iterator<T> it = collectionA.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            HMSLogger.a(this.g, kotlin.u.d.l.l("Including track ", (live.hms.video.media.tracks.g) it.next()));
            arrayList.add(kotlin.q.a);
        }
        HMSLogger.a(this.g, kotlin.u.d.l.l("Videos found: ", kotlin.t.j.a.b.c(i)));
        return kotlin.t.j.a.b.c(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(live.hms.video.e.p pVar, kotlin.u.c.l<? super List<? extends x>, kotlin.q> lVar, live.hms.video.sdk.managers.local.muteonphonecall.a aVar, j jVar, p pVar2) {
        super(pVar);
        kotlin.u.d.l.e(pVar, "sdkStore");
        kotlin.u.d.l.e(lVar, "fireUpdates");
        kotlin.u.d.l.e(aVar, "centralTrackStatus");
        kotlin.u.d.l.e(jVar, "subscribeDegradationAnalyticsGenerator");
        kotlin.u.d.l.e(pVar2, "videoTrackPrioritization");
        this.f6082b = pVar;
        this.c = lVar;
        this.d = aVar;
        this.f6083e = jVar;
        this.f = pVar2;
        this.g = "ActiveVideoCounter";
    }
}
