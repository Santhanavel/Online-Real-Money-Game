package live.hms.video.e;

import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;

/* JADX INFO: compiled from: SpeedTestUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements Closeable {
    private z1 a;

    /* JADX INFO: compiled from: SpeedTestUseCase.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SpeedTestUseCase", f = "SpeedTestUseCase.kt", l = {48, 58}, m = "run")
    static final class a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6261b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6262e;
        Object f;
        int g;
        /* synthetic */ Object h;
        int j;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.h = obj;
            this.j |= RecyclerView.UNDEFINED_DURATION;
            return r.this.b(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SpeedTestUseCase.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SpeedTestUseCase$run$2", f = "SpeedTestUseCase.kt", l = {}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6263b;
        final /* synthetic */ g c;
        final /* synthetic */ live.hms.video.sdk.models.h d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, live.hms.video.sdk.models.h hVar, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.c = gVar;
            this.d = hVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new b(this.c, this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6263b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            g gVar = this.c;
            if (gVar == null) {
                return null;
            }
            gVar.b(HMSPeerUpdate.NETWORK_QUALITY_UPDATED, this.d);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SpeedTestUseCase.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SpeedTestUseCase$speedTestAndNotify$1", f = "SpeedTestUseCase.kt", l = {25}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6264b;
        final /* synthetic */ live.hms.video.sdk.models.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.signal.c.d f6265e;
        final /* synthetic */ p f;
        final /* synthetic */ g g;
        final /* synthetic */ live.hms.video.b.c h;
        final /* synthetic */ kotlin.u.c.a<kotlin.q> i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(live.hms.video.sdk.models.b bVar, live.hms.video.signal.c.d dVar, p pVar, g gVar, live.hms.video.b.c cVar, kotlin.u.c.a<kotlin.q> aVar, kotlin.t.d<? super c> dVar2) {
            super(2, dVar2);
            this.d = bVar;
            this.f6265e = dVar;
            this.f = pVar;
            this.g = gVar;
            this.h = cVar;
            this.i = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return r.this.new c(this.d, this.f6265e, this.f, this.g, this.h, this.i, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6264b;
            if (i == 0) {
                kotlin.m.b(obj);
                r rVar = r.this;
                live.hms.video.sdk.models.b bVar = this.d;
                live.hms.video.signal.c.d dVar = this.f6265e;
                p pVar = this.f;
                g gVar = this.g;
                live.hms.video.b.c cVar = this.h;
                kotlin.u.c.a<kotlin.q> aVar = this.i;
                this.f6264b = 1;
                if (rVar.b(bVar, dVar, pVar, gVar, cVar, aVar, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(live.hms.video.sdk.models.b bVar, live.hms.video.signal.c.d dVar, p pVar, g gVar, live.hms.video.b.c cVar, kotlin.u.c.a<kotlin.q> aVar, kotlin.t.d<? super kotlin.q> dVar2) throws Throwable {
        a aVar2;
        q qVar;
        int iB;
        live.hms.video.b.c cVar2;
        Double d;
        if (dVar2 instanceof a) {
            aVar2 = (a) dVar2;
            int i = aVar2.j;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar2.j = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar2 = new a(dVar2);
            }
        } else {
            aVar2 = new a(dVar2);
        }
        Object objA = aVar2.h;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar2.j;
        if (i2 != 0) {
            if (i2 == 1) {
                qVar = (q) aVar2.f;
                aVar = (kotlin.u.c.a) aVar2.f6262e;
                cVar = (live.hms.video.b.c) aVar2.d;
                gVar = (g) aVar2.c;
                pVar = (p) aVar2.f6261b;
                dVar = (live.hms.video.signal.c.d) aVar2.a;
                kotlin.m.b(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iB = aVar2.g;
                d = (Double) aVar2.f6261b;
                cVar2 = (live.hms.video.b.c) aVar2.a;
                kotlin.m.b(objA);
            }
            cVar2.f(live.hms.video.b.b.a.j(iB, d));
            cVar2.d();
            return kotlin.q.a;
        }
        kotlin.m.b(objA);
        if (dVar == null || !bVar.b()) {
            return kotlin.q.a;
        }
        qVar = new q();
        aVar2.a = dVar;
        aVar2.f6261b = pVar;
        aVar2.c = gVar;
        aVar2.d = cVar;
        aVar2.f6262e = aVar;
        aVar2.f = qVar;
        aVar2.j = 1;
        objA = qVar.a(dVar, aVar2);
        if (objA == objD) {
            return objD;
        }
        Double d3 = (Double) objA;
        aVar.c();
        iB = qVar.b(d3, dVar.a());
        live.hms.video.sdk.models.h hVarN = pVar.n();
        if (hVarN == null) {
            return kotlin.q.a;
        }
        hVarN.p(new live.hms.video.a.g.j.b(iB));
        k2 k2VarC = d1.c();
        b bVar2 = new b(gVar, hVarN, null);
        aVar2.a = cVar;
        aVar2.f6261b = d3;
        aVar2.c = null;
        aVar2.d = null;
        aVar2.f6262e = null;
        aVar2.f = null;
        aVar2.g = iB;
        aVar2.j = 2;
        if (kotlinx.coroutines.h.g(k2VarC, bVar2, aVar2) == objD) {
            return objD;
        }
        cVar2 = cVar;
        d = d3;
        cVar2.f(live.hms.video.b.b.a.j(iB, d));
        cVar2.d();
        return kotlin.q.a;
    }

    public final void c(live.hms.video.sdk.models.b bVar, live.hms.video.signal.c.d dVar, p pVar, g gVar, live.hms.video.b.c cVar, kotlin.u.c.a<kotlin.q> aVar, o0 o0Var) {
        kotlin.u.d.l.e(bVar, "hmsConfig");
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(cVar, "analyticsEventsService");
        kotlin.u.d.l.e(aVar, "onComplete");
        kotlin.u.d.l.e(o0Var, "scope");
        this.a = kotlinx.coroutines.j.d(o0Var, null, null, new c(bVar, dVar, pVar, gVar, cVar, aVar, null), 3, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        z1 z1Var = this.a;
        if (z1Var == null) {
            return;
        }
        z1.a.a(z1Var, null, 1, null);
    }
}
