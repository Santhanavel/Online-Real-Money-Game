package live.hms.video.e;

import java.io.Closeable;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.flow.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.v2;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: NetworkObserverUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements Closeable {
    private final x<live.hms.video.a.d.i> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f6177b;
    private live.hms.video.a.g.j.a c;
    private o0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z1 f6178e;
    private final kotlin.f f;

    /* JADX INFO: compiled from: NetworkObserverUseCase.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<live.hms.video.a.g.j.c> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final live.hms.video.a.g.j.c c() {
            return new live.hms.video.a.g.j.c();
        }
    }

    /* JADX INFO: compiled from: NetworkObserverUseCase.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.NetworkObserverUseCase$startNetworkObserver$1", f = "NetworkObserverUseCase.kt", l = {37}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6179b;
        final /* synthetic */ live.hms.video.a.g.j.a d;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: compiled from: NetworkObserverUseCase.kt */
        static final class a<T> implements kotlinx.coroutines.flow.f {
            final /* synthetic */ l a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ live.hms.video.a.g.j.a f6180b;

            a(l lVar, live.hms.video.a.g.j.a aVar) {
                this.a = lVar;
                this.f6180b = aVar;
            }

            @Override // kotlinx.coroutines.flow.f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object b(live.hms.video.a.d.i iVar, kotlin.t.d<? super kotlin.q> dVar) {
                this.f6180b.a(new live.hms.video.a.g.j.b(this.a.a().a(iVar.c(), iVar.b())), this.a.c().n());
                return kotlin.q.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(live.hms.video.a.g.j.a aVar, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.d = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return l.this.new b(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6179b;
            if (i == 0) {
                kotlin.m.b(obj);
                x<live.hms.video.a.d.i> xVarB = l.this.b();
                a aVar = new a(l.this, this.d);
                this.f6179b = 1;
                if (xVarB.a(aVar, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public l(x<live.hms.video.a.d.i> xVar, p pVar, kotlin.u.c.a<Boolean> aVar) {
        kotlin.u.d.l.e(xVar, "statsFlow");
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(aVar, "hasJoined");
        this.a = xVar;
        this.f6177b = pVar;
        this.d = p0.a(v2.b(null, 1, null));
        this.f = kotlin.h.a(a.a);
    }

    public final live.hms.video.a.g.j.c a() {
        return (live.hms.video.a.g.j.c) this.f.getValue();
    }

    public final x<live.hms.video.a.d.i> b() {
        return this.a;
    }

    public final p c() {
        return this.f6177b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        z1 z1Var = this.f6178e;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        p0.c(this.d, null, 1, null);
        this.c = null;
        this.d = p0.a(v2.b(null, 1, null));
    }

    public final void f() {
        live.hms.video.a.g.j.a aVar = this.c;
        if (aVar != null) {
            z1 z1Var = this.f6178e;
            if (z1Var != null) {
                z1.a.a(z1Var, null, 1, null);
            }
            this.f6178e = kotlinx.coroutines.j.d(this.d, null, null, new b(aVar, null), 3, null);
        }
    }
}
