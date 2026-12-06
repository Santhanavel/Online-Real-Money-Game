package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x2;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    private static final e0 a = new e0("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f6010b = new e0("REUSABLE_CLAIMED");

    public static final <T> void b(kotlin.t.d<? super T> dVar, Object obj, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        boolean z;
        if (!(dVar instanceof i)) {
            dVar.resumeWith(obj);
            return;
        }
        i iVar = (i) dVar;
        Object objB = kotlinx.coroutines.e0.b(obj, lVar);
        if (iVar.d.W(iVar.getContext())) {
            iVar.f = objB;
            iVar.c = 1;
            iVar.d.N(iVar.getContext(), iVar);
            return;
        }
        r0.a();
        j1 j1VarB = x2.a.b();
        if (j1VarB.z0()) {
            iVar.f = objB;
            iVar.c = 1;
            j1VarB.m0(iVar);
            return;
        }
        j1VarB.x0(true);
        try {
            z1 z1Var = (z1) iVar.getContext().get(z1.Q);
            if (z1Var == null || z1Var.a()) {
                z = false;
            } else {
                CancellationException cancellationExceptionP = z1Var.p();
                iVar.a(objB, cancellationExceptionP);
                kotlin.l.a aVar = kotlin.l.a;
                Object objA = kotlin.m.a(cancellationExceptionP);
                kotlin.l.a(objA);
                iVar.resumeWith(objA);
                z = true;
            }
            if (!z) {
                kotlin.t.d<T> dVar2 = iVar.f6008e;
                Object obj2 = iVar.g;
                kotlin.t.g context = dVar2.getContext();
                Object objC = i0.c(context, obj2);
                b3<?> b3VarE = objC != i0.a ? kotlinx.coroutines.h0.e(dVar2, context, objC) : null;
                try {
                    iVar.f6008e.resumeWith(obj);
                    kotlin.q qVar = kotlin.q.a;
                    if (b3VarE == null || b3VarE.R0()) {
                        i0.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (b3VarE == null || b3VarE.R0()) {
                        i0.a(context, objC);
                    }
                    throw th;
                }
            }
            while (j1VarB.J0()) {
            }
        } catch (Throwable th2) {
            try {
                iVar.f(th2, null);
            } finally {
                j1VarB.a0(true);
            }
        }
    }

    public static /* synthetic */ void c(kotlin.t.d dVar, Object obj, kotlin.u.c.l lVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            lVar = null;
        }
        b(dVar, obj, lVar);
    }

    public static final boolean d(i<? super kotlin.q> iVar) {
        kotlin.q qVar = kotlin.q.a;
        r0.a();
        j1 j1VarB = x2.a.b();
        if (j1VarB.A0()) {
            return false;
        }
        if (j1VarB.z0()) {
            iVar.f = qVar;
            iVar.c = 1;
            j1VarB.m0(iVar);
            return true;
        }
        j1VarB.x0(true);
        try {
            iVar.run();
            do {
            } while (j1VarB.J0());
        } catch (Throwable th) {
            try {
                iVar.f(th, null);
            } finally {
                j1VarB.a0(true);
            }
        }
        return false;
    }
}
