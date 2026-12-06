package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f1854b;
    private volatile Runnable d;
    private final ArrayDeque<a> a = new ArrayDeque<>();
    private final Object c = new Object();

    /* JADX INFO: compiled from: SerialExecutor.java */
    static class a implements Runnable {
        final h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f1855b;

        a(h hVar, Runnable runnable) {
            this.a = hVar;
            this.f1855b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1855b.run();
            } finally {
                this.a.b();
            }
        }
    }

    public h(Executor executor) {
        this.f1854b = executor;
    }

    public boolean a() {
        boolean z;
        synchronized (this.c) {
            z = !this.a.isEmpty();
        }
        return z;
    }

    void b() {
        synchronized (this.c) {
            a aVarPoll = this.a.poll();
            this.d = aVarPoll;
            if (aVarPoll != null) {
                this.f1854b.execute(this.d);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.c) {
            this.a.add(new a(this, runnable));
            if (this.d == null) {
                b();
            }
        }
    }
}
