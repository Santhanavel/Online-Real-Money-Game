package live.hms.video.sdk.managers;

import java.io.Closeable;
import java.util.List;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: TrackDegradationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements Closeable {
    private final live.hms.video.e.p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x<live.hms.video.a.d.i> f6379b;
    private final live.hms.video.sdk.managers.local.muteonphonecall.a c;
    private final kotlin.u.c.l<List<? extends live.hms.video.sdk.models.x>, kotlin.q> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final live.hms.video.a.d.j f6380e;
    private final kotlin.u.c.l<Boolean, kotlin.q> f;
    private live.hms.video.a.d.m g;
    private o0 h;
    private final String i;
    private DegradationRunState j;

    /* JADX INFO: compiled from: TrackDegradationManager.kt */
    public static final class b {
        private final live.hms.video.a.d.d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a f6382b;

        public b(live.hms.video.a.d.d dVar, live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a c0382a) {
            kotlin.u.d.l.e(dVar, "videosToDisplay");
            this.a = dVar;
            this.f6382b = c0382a;
        }

        public final live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a a() {
            return this.f6382b;
        }

        public final live.hms.video.a.d.d b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.u.d.l.a(this.a, bVar.a) && kotlin.u.d.l.a(this.f6382b, bVar.f6382b);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a c0382a = this.f6382b;
            return iHashCode + (c0382a == null ? 0 : c0382a.hashCode());
        }

        public String toString() {
            return "TotalDegradationInfo(videosToDisplay=" + this.a + ", latestTrackInfo=" + this.f6382b + ')';
        }
    }

    /* JADX INFO: compiled from: TrackDegradationManager.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.managers.TrackDegradationManager$executeTrackDegradationParameters$1$1", f = "TrackDegradationManager.kt", l = {78}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6383b;
        Object c;
        int d;
        final /* synthetic */ live.hms.video.sdk.models.z.e f;
        final /* synthetic */ o0 g;

        /* JADX INFO: compiled from: TrackDegradationManager.kt */
        /* synthetic */ class a extends kotlin.u.d.j implements kotlin.u.c.a<DegradationRunState> {
            a(r rVar) {
                super(0, rVar, r.class, "getDegradationRunningState", "getDegradationRunningState()Llive/hms/video/sdk/managers/DegradationRunState;", 0);
            }

            @Override // kotlin.u.c.a
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final DegradationRunState c() {
                return ((r) this.f5852b).x();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(live.hms.video.sdk.models.z.e eVar, o0 o0Var, kotlin.t.d<? super c> dVar) {
            super(2, dVar);
            this.f = eVar;
            this.g = o0Var;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return r.this.new c(this.f, this.g, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            r rVar;
            live.hms.video.a.d.m mVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.d;
            if (i == 0) {
                kotlin.m.b(obj);
                r rVar2 = r.this;
                live.hms.video.a.d.m mVar2 = new live.hms.video.a.d.m(new live.hms.video.a.d.k(rVar2.a, r.this.d, r.this.c, r.this.f6380e, null, 16, null), r.this.f6379b, this.f.b(), 5000L, this.g, (int) this.f.a(), (int) this.f.c(), kotlinx.coroutines.flow.g.s(kotlinx.coroutines.flow.g.o(null), r.this.c.b()), r.this.f, r.this.d, r.this.a);
                a aVar = new a(r.this);
                this.f6383b = mVar2;
                this.c = rVar2;
                this.d = 1;
                if (mVar2.W(1000L, aVar, this) == objD) {
                    return objD;
                }
                rVar = rVar2;
                mVar = mVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (r) this.c;
                mVar = (live.hms.video.a.d.m) this.f6383b;
                kotlin.m.b(obj);
            }
            kotlin.q qVar = kotlin.q.a;
            rVar.g = mVar;
            return kotlin.q.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(live.hms.video.e.p pVar, x<live.hms.video.a.d.i> xVar, live.hms.video.sdk.managers.local.muteonphonecall.a aVar, kotlin.u.c.l<? super List<? extends live.hms.video.sdk.models.x>, kotlin.q> lVar, live.hms.video.a.d.j jVar, kotlin.u.c.l<? super Boolean, kotlin.q> lVar2) {
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(xVar, "flow");
        kotlin.u.d.l.e(aVar, "centralTrackStatus");
        kotlin.u.d.l.e(lVar, "fireUpdates");
        kotlin.u.d.l.e(jVar, "subscribeDegradationAnalyticsGenerator");
        kotlin.u.d.l.e(lVar2, "indicateSubscribeDegradationActive");
        this.a = pVar;
        this.f6379b = xVar;
        this.c = aVar;
        this.d = lVar;
        this.f6380e = jVar;
        this.f = lVar2;
        this.i = "TrackDegradationManager";
        this.j = DegradationRunState.RUNNING;
    }

    private final boolean s(live.hms.video.sdk.models.z.e eVar) {
        if (!(eVar != null && eVar.d())) {
            return false;
        }
        live.hms.video.e.u.a aVarL = this.a.l();
        return !(aVarL != null && aVarL.a(live.hms.video.e.u.b.a.f6268b));
    }

    private final void w(live.hms.video.sdk.models.z.e eVar) {
        close();
        if (!s(eVar)) {
            HMSLogger.a(this.i, kotlin.u.d.l.l("Params were null or invalid: ", eVar));
            return;
        }
        if (eVar == null) {
            return;
        }
        HMSLogger.a(this.i, kotlin.u.d.l.l("Received degradation params, starting track degradation ", eVar));
        o0 o0VarA = p0.a(d1.a());
        kotlinx.coroutines.j.d(o0VarA, live.hms.video.utils.f.a(this.i), null, new c(eVar, o0VarA, null), 2, null);
        kotlin.q qVar = kotlin.q.a;
        this.h = o0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DegradationRunState x() {
        return this.j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        live.hms.video.a.d.m mVar = this.g;
        if (mVar != null) {
            mVar.close();
        }
        o0 o0Var = this.h;
        if (o0Var == null) {
            return;
        }
        p0.c(o0Var, null, 1, null);
    }

    public final void y() {
        w(this.a.x());
    }

    public final void z(DegradationRunState degradationRunState) {
        kotlin.u.d.l.e(degradationRunState, "state");
        this.j = degradationRunState;
    }

    /* JADX INFO: compiled from: TrackDegradationManager.kt */
    public static final class a {
        private final b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Long f6381b;
        private final int c;

        public a(b bVar, Long l, int i) {
            this.a = bVar;
            this.f6381b = l;
            this.c = i;
        }

        public final Long a() {
            return this.f6381b;
        }

        public final int b() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f6381b, aVar.f6381b) && this.c == aVar.c;
        }

        public int hashCode() {
            b bVar = this.a;
            int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
            Long l = this.f6381b;
            return ((iHashCode + (l != null ? l.hashCode() : 0)) * 31) + this.c;
        }

        public String toString() {
            return "CurrentDegradedInfo(pastDegradationInfo=" + this.a + ", lastProcessedTrackId=" + this.f6381b + ", slotDelta=" + this.c + ')';
        }

        public /* synthetic */ a(b bVar, Long l, int i, int i2, kotlin.u.d.g gVar) {
            this((i2 & 1) != 0 ? null : bVar, (i2 & 2) != 0 ? null : l, i);
        }
    }
}
