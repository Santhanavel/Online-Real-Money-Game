package kotlinx.coroutines;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
final class c1 implements Executor {
    public final i0 a;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.N(kotlin.t.h.a, runnable);
    }

    public String toString() {
        return this.a.toString();
    }
}
