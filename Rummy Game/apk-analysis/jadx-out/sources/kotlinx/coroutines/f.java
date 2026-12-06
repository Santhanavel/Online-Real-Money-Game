package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
final class f<T> extends a<T> {
    private final Thread c;
    private final j1 d;

    public f(kotlin.t.g gVar, Thread thread, j1 j1Var) {
        super(gVar, true, true);
        this.c = thread;
        this.d = j1Var;
    }

    @Override // kotlinx.coroutines.g2
    protected void K(Object obj) {
        kotlin.q qVar;
        if (kotlin.u.d.l.a(Thread.currentThread(), this.c)) {
            return;
        }
        Thread thread = this.c;
        b bVarA = c.a();
        if (bVarA == null) {
            qVar = null;
        } else {
            bVarA.f(thread);
            qVar = kotlin.q.a;
        }
        if (qVar == null) {
            LockSupport.unpark(thread);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T Q0() throws Throwable {
        kotlin.q qVar;
        b bVarA = c.a();
        if (bVarA != null) {
            bVarA.c();
        }
        try {
            j1 j1Var = this.d;
            if (j1Var != null) {
                j1.y0(j1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    j1 j1Var2 = this.d;
                    long jF0 = j1Var2 == null ? Long.MAX_VALUE : j1Var2.F0();
                    if (H()) {
                        j1 j1Var3 = this.d;
                        if (j1Var3 != null) {
                            j1.i0(j1Var3, false, 1, null);
                        }
                        b bVarA2 = c.a();
                        if (bVarA2 != null) {
                            bVarA2.g();
                        }
                        T t2 = (T) h2.h(g0());
                        b0 b0Var = t2 instanceof b0 ? (b0) t2 : null;
                        if (b0Var == null) {
                            return t2;
                        }
                        throw b0Var.a;
                    }
                    b bVarA3 = c.a();
                    if (bVarA3 == null) {
                        qVar = null;
                    } else {
                        bVarA3.b(this, jF0);
                        qVar = kotlin.q.a;
                    }
                    if (qVar == null) {
                        LockSupport.parkNanos(this, jF0);
                    }
                } catch (Throwable th) {
                    j1 j1Var4 = this.d;
                    if (j1Var4 != null) {
                        j1.i0(j1Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            O(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            b bVarA4 = c.a();
            if (bVarA4 != null) {
                bVarA4.g();
            }
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.g2
    protected boolean k0() {
        return true;
    }
}
