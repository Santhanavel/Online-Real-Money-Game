package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e2 {
    public static final z a(z1 z1Var) {
        return new b2(z1Var);
    }

    public static /* synthetic */ z b(z1 z1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z1Var = null;
        }
        return c2.a(z1Var);
    }

    public static final void c(kotlin.t.g gVar, CancellationException cancellationException) {
        z1 z1Var = (z1) gVar.get(z1.Q);
        if (z1Var == null) {
            return;
        }
        z1Var.b(cancellationException);
    }

    public static final f1 d(z1 z1Var, f1 f1Var) {
        return z1Var.x(new h1(f1Var));
    }

    public static final void e(kotlin.t.g gVar) {
        z1 z1Var = (z1) gVar.get(z1.Q);
        if (z1Var == null) {
            return;
        }
        c2.g(z1Var);
    }

    public static final void f(z1 z1Var) {
        if (!z1Var.a()) {
            throw z1Var.p();
        }
    }
}
