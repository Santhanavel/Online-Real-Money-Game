package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p0 {
    public static final o0 a(kotlin.t.g gVar) {
        if (gVar.get(z1.Q) == null) {
            gVar = gVar.plus(e2.b(null, 1, null));
        }
        return new kotlinx.coroutines.internal.g(gVar);
    }

    public static final void b(o0 o0Var, CancellationException cancellationException) {
        z1 z1Var = (z1) o0Var.j().get(z1.Q);
        if (z1Var == null) {
            throw new IllegalStateException(kotlin.u.d.l.l("Scope cannot be cancelled because it does not have a job: ", o0Var).toString());
        }
        z1Var.b(cancellationException);
    }

    public static /* synthetic */ void c(o0 o0Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        b(o0Var, cancellationException);
    }

    public static final <R> Object d(kotlin.u.c.p<? super o0, ? super kotlin.t.d<? super R>, ? extends Object> pVar, kotlin.t.d<? super R> dVar) {
        kotlinx.coroutines.internal.c0 c0Var = new kotlinx.coroutines.internal.c0(dVar.getContext(), dVar);
        Object objC = kotlinx.coroutines.f3.b.c(c0Var, c0Var, pVar);
        if (objC == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objC;
    }
}
