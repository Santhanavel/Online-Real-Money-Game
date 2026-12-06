package com.reactnativecommunity.asyncstorage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements Executor {
    private final ArrayDeque<Runnable> a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f5111b;
    private final Executor c;

    /* JADX INFO: compiled from: SerialExecutor.java */
    class a implements Runnable {
        final /* synthetic */ Runnable a;

        a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } finally {
                f.this.a();
            }
        }
    }

    public f(Executor executor) {
        this.c = executor;
    }

    synchronized void a() {
        Runnable runnablePoll = this.a.poll();
        this.f5111b = runnablePoll;
        if (runnablePoll != null) {
            this.c.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.a.offer(new a(runnable));
        if (this.f5111b == null) {
            a();
        }
    }
}
