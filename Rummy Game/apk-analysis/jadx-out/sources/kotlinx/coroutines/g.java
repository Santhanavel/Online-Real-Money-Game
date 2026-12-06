package kotlinx.coroutines;

/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends k1 {
    private final Thread g;

    public g(Thread thread) {
        this.g = thread;
    }

    @Override // kotlinx.coroutines.l1
    protected Thread L0() {
        return this.g;
    }
}
