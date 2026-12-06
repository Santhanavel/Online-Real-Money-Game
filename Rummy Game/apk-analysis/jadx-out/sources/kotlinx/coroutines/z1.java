package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface z1 extends kotlin.t.g.b {
    public static final b Q = b.a;

    /* JADX INFO: compiled from: Job.kt */
    public static final class a {
        public static /* synthetic */ void a(z1 z1Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            z1Var.b(cancellationException);
        }

        public static <R> R b(z1 z1Var, R r, kotlin.u.c.p<? super R, ? super kotlin.t.g.b, ? extends R> pVar) {
            return (R) kotlin.t.g.b.a.a(z1Var, r, pVar);
        }

        public static <E extends kotlin.t.g.b> E c(z1 z1Var, kotlin.t.g.c<E> cVar) {
            return (E) kotlin.t.g.b.a.b(z1Var, cVar);
        }

        public static /* synthetic */ f1 d(z1 z1Var, boolean z, boolean z2, kotlin.u.c.l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return z1Var.m(z, z2, lVar);
        }

        public static kotlin.t.g e(z1 z1Var, kotlin.t.g.c<?> cVar) {
            return kotlin.t.g.b.a.c(z1Var, cVar);
        }

        public static kotlin.t.g f(z1 z1Var, kotlin.t.g gVar) {
            return kotlin.t.g.b.a.d(z1Var, gVar);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    public static final class b implements kotlin.t.g.c<z1> {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    static {
        k0.b();
    }

    boolean H();

    t L(v vVar);

    boolean a();

    void b(CancellationException cancellationException);

    boolean isCancelled();

    Object l(kotlin.t.d<? super kotlin.q> dVar);

    f1 m(boolean z, boolean z2, kotlin.u.c.l<? super Throwable, kotlin.q> lVar);

    CancellationException p();

    boolean start();

    f1 x(kotlin.u.c.l<? super Throwable, kotlin.q> lVar);
}
