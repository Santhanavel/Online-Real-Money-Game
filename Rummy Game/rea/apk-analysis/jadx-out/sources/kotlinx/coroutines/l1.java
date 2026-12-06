package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l1 extends j1 {
    protected abstract Thread L0();

    protected void M0(long j, k1.c cVar) {
        t0.g.W0(j, cVar);
    }

    protected final void N0() {
        kotlin.q qVar;
        Thread threadL0 = L0();
        if (Thread.currentThread() != threadL0) {
            b bVarA = c.a();
            if (bVarA == null) {
                qVar = null;
            } else {
                bVarA.f(threadL0);
                qVar = kotlin.q.a;
            }
            if (qVar == null) {
                LockSupport.unpark(threadL0);
            }
        }
    }
}
