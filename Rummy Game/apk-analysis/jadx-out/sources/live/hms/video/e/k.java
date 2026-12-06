package live.hms.video.e;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import kotlin.collections.g0;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: InconsistencyDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    private final live.hms.video.b.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f6173b;
    private ScheduledFuture<?> c;

    /* JADX INFO: compiled from: InconsistencyDetector.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<live.hms.video.media.tracks.i, Long, kotlin.q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f6174b;
        final /* synthetic */ ArrayList<HMSException> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j, ArrayList<HMSException> arrayList) {
            super(2);
            this.f6174b = j;
            this.c = arrayList;
        }

        public final void a(live.hms.video.media.tracks.i iVar, long j) {
            kotlin.u.d.l.e(iVar, "track");
            p.b bVarZ = k.this.f6173b.z(iVar.e());
            boolean zB = k.this.f6173b.B(iVar.e());
            live.hms.video.sdk.models.l lVarR = k.this.f6173b.r(iVar.e());
            long j2 = j + 5000;
            if (this.f6174b > j2 && !zB) {
                this.c.add(ErrorFactory.a.l(ErrorFactory.a.a, ErrorFactory.Action.NONE, "Could not find track metadata for track=" + iVar + ", peer=" + lVarR, null, k.this.g(), 4, null));
            }
            if (this.f6174b <= j2 || lVarR != null) {
                return;
            }
            this.c.add(ErrorFactory.a.h(ErrorFactory.a.a, ErrorFactory.Action.NONE, "Could not find peer for track=" + iVar + ", trackData=" + bVarZ, null, k.this.g(), 4, null));
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ kotlin.q l(live.hms.video.media.tracks.i iVar, Long l) {
            a(iVar, l.longValue());
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: InconsistencyDetector.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.q<String, live.hms.video.sdk.models.k.z, Long, kotlin.q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f6175b;
        final /* synthetic */ ArrayList<HMSException> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j, ArrayList<HMSException> arrayList) {
            super(3);
            this.f6175b = j;
            this.c = arrayList;
        }

        public final void a(String str, live.hms.video.sdk.models.k.z zVar, long j) {
            kotlin.u.d.l.e(str, "peerId");
            kotlin.u.d.l.e(zVar, "trackData");
            live.hms.video.media.tracks.i iVarY = k.this.f6173b.y(zVar.c());
            live.hms.video.sdk.models.l lVarQ = k.this.f6173b.q(str);
            long j2 = j + 5000;
            if (this.f6175b > j2 && iVarY == null) {
                this.c.add(ErrorFactory.a.j(ErrorFactory.a.a, ErrorFactory.Action.NONE, "Could not find RTC Track for track-data=" + zVar + ", peer=" + lVarQ, null, k.this.g(), 4, null));
            }
            if (this.f6175b <= j2 || lVarQ != null) {
                return;
            }
            this.c.add(ErrorFactory.a.h(ErrorFactory.a.a, ErrorFactory.Action.NONE, "Could not find peer for track-data=" + zVar + ", track=" + iVarY, null, k.this.g(), 4, null));
        }

        @Override // kotlin.u.c.q
        public /* bridge */ /* synthetic */ kotlin.q e(String str, live.hms.video.sdk.models.k.z zVar, Long l) {
            a(str, zVar, l.longValue());
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: InconsistencyDetector.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.InconsistencyDetector$start$1", f = "InconsistencyDetector.kt", l = {}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.l<kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6176b;

        c(kotlin.t.d<? super c> dVar) {
            super(1, dVar);
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(kotlin.t.d<?> dVar) {
            return k.this.new c(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ScheduledFuture scheduledFuture;
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6176b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            if (k.this.e() && (scheduledFuture = k.this.c) != null) {
                kotlin.t.j.a.b.a(scheduledFuture.cancel(false));
            }
            return kotlin.q.a;
        }
    }

    public k(live.hms.video.b.c cVar, p pVar) {
        kotlin.u.d.l.e(cVar, "analyticsService");
        kotlin.u.d.l.e(pVar, "store");
        this.a = cVar;
        this.f6173b = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<HMSException> arrayList = new ArrayList();
        this.f6173b.h(new a(jCurrentTimeMillis, arrayList));
        this.f6173b.g(new b(jCurrentTimeMillis, arrayList));
        HMSLogger.a.n("InconsistencyDetector", "checkForInconsistency: inconsistencies=" + arrayList + " stats=" + g());
        for (HMSException hMSException : arrayList) {
            HMSLogger.a.o("InconsistencyDetector", hMSException.c());
            f(hMSException);
        }
        return !arrayList.isEmpty();
    }

    private final void f(HMSException hMSException) {
        live.hms.video.b.a aVarD = live.hms.video.b.b.a.d(hMSException);
        live.hms.video.b.c cVar = this.a;
        cVar.f(aVarD);
        cVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, Object> g() {
        return g0.e(kotlin.o.a("trackStatesInfo.count", Integer.valueOf(this.f6173b.k())), kotlin.o.a("tracksToProcess.count", Integer.valueOf(this.f6173b.j())), kotlin.o.a("room.peers.count", Integer.valueOf(this.f6173b.i())));
    }

    public static /* synthetic */ void i(k kVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        kVar.h(z);
    }

    public final void h(boolean z) {
        if (this.c == null) {
            this.c = live.hms.video.utils.j.a.e(1000L, live.hms.video.utils.i.a(), new c(null));
        } else if (!z) {
            HMSLogger.a.o("InconsistencyDetector", "start: Ignoring this call as already an old task running");
        } else {
            j();
            i(this, false, 1, null);
        }
    }

    public final void j() {
        ScheduledFuture<?> scheduledFuture = this.c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.c = null;
    }
}
