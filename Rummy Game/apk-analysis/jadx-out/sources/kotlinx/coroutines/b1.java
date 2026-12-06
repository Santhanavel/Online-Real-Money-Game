package kotlinx.coroutines;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {
    public static final <T> void a(a1<? super T> a1Var, int i) {
        if (r0.a()) {
            if (!(i != -1)) {
                throw new AssertionError();
            }
        }
        kotlin.t.d<? super T> dVarB = a1Var.b();
        boolean z = i == 4;
        if (z || !(dVarB instanceof kotlinx.coroutines.internal.i) || b(i) != b(a1Var.c)) {
            d(a1Var, dVarB, z);
            return;
        }
        i0 i0Var = ((kotlinx.coroutines.internal.i) dVarB).d;
        kotlin.t.g context = dVarB.getContext();
        if (i0Var.W(context)) {
            i0Var.N(context, a1Var);
        } else {
            e(a1Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final <T> void d(a1<? super T> a1Var, kotlin.t.d<? super T> dVar, boolean z) {
        Object objE;
        Object objG = a1Var.g();
        Throwable thC = a1Var.c(objG);
        if (thC != null) {
            kotlin.l.a aVar = kotlin.l.a;
            objE = kotlin.m.a(thC);
        } else {
            kotlin.l.a aVar2 = kotlin.l.a;
            objE = a1Var.e(objG);
        }
        kotlin.l.a(objE);
        if (!z) {
            dVar.resumeWith(objE);
            return;
        }
        kotlinx.coroutines.internal.i iVar = (kotlinx.coroutines.internal.i) dVar;
        kotlin.t.d<T> dVar2 = iVar.f6008e;
        Object obj = iVar.g;
        kotlin.t.g context = dVar2.getContext();
        Object objC = kotlinx.coroutines.internal.i0.c(context, obj);
        b3<?> b3VarE = objC != kotlinx.coroutines.internal.i0.a ? h0.e(dVar2, context, objC) : null;
        try {
            iVar.f6008e.resumeWith(objE);
            kotlin.q qVar = kotlin.q.a;
        } finally {
            if (b3VarE == null || b3VarE.R0()) {
                kotlinx.coroutines.internal.i0.a(context, objC);
            }
        }
    }

    private static final void e(a1<?> a1Var) {
        j1 j1VarB = x2.a.b();
        if (j1VarB.z0()) {
            j1VarB.m0(a1Var);
            return;
        }
        j1VarB.x0(true);
        try {
            d(a1Var, a1Var.b(), true);
            do {
            } while (j1VarB.J0());
        } catch (Throwable th) {
            try {
                a1Var.f(th, null);
            } finally {
                j1VarB.a0(true);
            }
        }
    }
}
