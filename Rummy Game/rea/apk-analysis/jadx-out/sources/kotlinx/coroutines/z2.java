package kotlinx.coroutines;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z2 {
    public static final TimeoutCancellationException a(long j, z1 z1Var) {
        return new TimeoutCancellationException("Timed out waiting for " + j + " ms", z1Var);
    }

    private static final <U, T extends U> Object b(y2<U, ? super T> y2Var, kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super T>, ? extends Object> pVar) {
        c2.e(y2Var, y0.b(y2Var.c.getContext()).y(y2Var.d, y2Var, y2Var.getContext()));
        return kotlinx.coroutines.f3.b.d(y2Var, y2Var, pVar);
    }

    public static final <T> Object c(long j, kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super T>, ? extends Object> pVar, kotlin.t.d<? super T> dVar) {
        if (j <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objB = b(new y2(j, dVar), pVar);
        if (objB == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objB;
    }
}
