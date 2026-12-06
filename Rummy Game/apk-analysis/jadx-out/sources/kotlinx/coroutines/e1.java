package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
final class e1 implements f1 {
    private final Future<?> a;

    public e1(Future<?> future) {
        this.a = future;
    }

    @Override // kotlinx.coroutines.f1
    public void dispose() {
        this.a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
