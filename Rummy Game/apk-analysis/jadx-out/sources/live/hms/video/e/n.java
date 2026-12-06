package live.hms.video.e;

import java.io.Closeable;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.flow.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.v2;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: RtcStatsObserverUseCase.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Closeable {
    private final x<live.hms.video.a.d.i> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f6182b;
    private live.hms.video.a.g.i c;
    private o0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z1 f6183e;

    /* JADX INFO: compiled from: RtcStatsObserverUseCase.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.RtcStatsObserverUseCase$startStatsObserver$1", f = "RtcStatsObserverUseCase.kt", l = {33}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6184b;
        final /* synthetic */ live.hms.video.a.g.i d;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: renamed from: live.hms.video.e.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RtcStatsObserverUseCase.kt */
        static final class C0367a<T> implements kotlinx.coroutines.flow.f {
            final /* synthetic */ live.hms.video.e.c a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ live.hms.video.a.g.i f6185b;
            final /* synthetic */ n c;

            /* JADX INFO: renamed from: live.hms.video.e.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RtcStatsObserverUseCase.kt */
            static final class C0368a extends kotlin.u.d.m implements kotlin.u.c.l<String, live.hms.video.media.tracks.i> {
                final /* synthetic */ n a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0368a(n nVar) {
                    super(1);
                    this.a = nVar;
                }

                @Override // kotlin.u.c.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final live.hms.video.media.tracks.i invoke(String str) {
                    kotlin.u.d.l.e(str, "trackId");
                    return this.a.b().y(str);
                }
            }

            /* JADX INFO: renamed from: live.hms.video.e.n$a$a$b */
            /* JADX INFO: compiled from: RtcStatsObserverUseCase.kt */
            static final class b extends kotlin.u.d.m implements kotlin.u.c.l<String, live.hms.video.sdk.models.l> {
                final /* synthetic */ n a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(n nVar) {
                    super(1);
                    this.a = nVar;
                }

                @Override // kotlin.u.c.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final live.hms.video.sdk.models.l invoke(String str) {
                    kotlin.u.d.l.e(str, "trackId");
                    return this.a.b().r(str);
                }
            }

            /* JADX INFO: renamed from: live.hms.video.e.n$a$a$c */
            /* JADX INFO: compiled from: RtcStatsObserverUseCase.kt */
            static final class c extends kotlin.u.d.m implements kotlin.u.c.a<live.hms.video.sdk.models.h> {
                final /* synthetic */ n a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(n nVar) {
                    super(0);
                    this.a = nVar;
                }

                @Override // kotlin.u.c.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final live.hms.video.sdk.models.h c() {
                    return this.a.b().n();
                }
            }

            C0367a(live.hms.video.e.c cVar, live.hms.video.a.g.i iVar, n nVar) {
                this.a = cVar;
                this.f6185b = iVar;
                this.c = nVar;
            }

            @Override // kotlinx.coroutines.flow.f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object b(live.hms.video.a.d.i iVar, kotlin.t.d<? super kotlin.q> dVar) {
                this.a.a(iVar, this.f6185b, new C0368a(this.c), new b(this.c), new c(this.c));
                return kotlin.q.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(live.hms.video.a.g.i iVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = iVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return n.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6184b;
            if (i == 0) {
                kotlin.m.b(obj);
                c cVar = new c();
                x xVar = n.this.a;
                C0367a c0367a = new C0367a(cVar, this.d, n.this);
                this.f6184b = 1;
                if (xVar.a(c0367a, this) == objD) {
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

    public n(x<live.hms.video.a.d.i> xVar, p pVar, kotlin.u.c.a<Boolean> aVar) {
        kotlin.u.d.l.e(xVar, "statsFlow");
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(aVar, "hasJoined");
        this.a = xVar;
        this.f6182b = pVar;
        this.d = p0.a(v2.b(null, 1, null));
    }

    public final p b() {
        return this.f6182b;
    }

    public final void c() {
        live.hms.video.a.g.i iVar = this.c;
        if (iVar != null) {
            z1 z1Var = this.f6183e;
            if (z1Var != null) {
                z1.a.a(z1Var, null, 1, null);
            }
            this.f6183e = kotlinx.coroutines.j.d(this.d, null, null, new a(iVar, null), 3, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        z1 z1Var = this.f6183e;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        p0.c(this.d, null, 1, null);
        this.c = null;
        this.d = p0.a(v2.b(null, 1, null));
    }
}
