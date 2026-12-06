package kotlinx.coroutines;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CoroutineExceptionHandlerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {
    private static final List<j0> a = kotlin.y.j.j(kotlin.y.h.a(defpackage.a.a()));

    public static final void a(kotlin.t.g gVar, Throwable th) {
        Iterator<j0> it = a.iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(gVar, th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, l0.b(th, th2));
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final void b() {
        j0.a aVar = j0.P;
    }
}
