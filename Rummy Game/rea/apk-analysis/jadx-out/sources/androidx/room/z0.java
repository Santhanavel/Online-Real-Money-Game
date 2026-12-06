package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TransactionExecutor.java */
/* JADX INFO: loaded from: classes.dex */
class z0 implements Executor {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<Runnable> f1621b = new ArrayDeque<>();
    private Runnable c;

    /* JADX INFO: compiled from: TransactionExecutor.java */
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
                z0.this.a();
            }
        }
    }

    z0(Executor executor) {
        this.a = executor;
    }

    synchronized void a() {
        Runnable runnablePoll = this.f1621b.poll();
        this.c = runnablePoll;
        if (runnablePoll != null) {
            this.a.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f1621b.offer(new a(runnable));
        if (this.c == null) {
            a();
        }
    }
}
