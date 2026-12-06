package p1.b.d.b;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: StatefulRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e<T> implements Runnable {
    protected final AtomicInteger a = new AtomicInteger(0);

    public void a() {
        if (this.a.compareAndSet(0, 2)) {
            d();
        }
    }

    protected abstract void b(T t2);

    protected abstract T c() throws Exception;

    protected abstract void d();

    protected abstract void e(Exception exc);

    protected abstract void f(T t2);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.compareAndSet(0, 1)) {
            try {
                T tC = c();
                this.a.set(3);
                try {
                    f(tC);
                } finally {
                    b(tC);
                }
            } catch (Exception e2) {
                this.a.set(4);
                e(e2);
            }
        }
    }
}
