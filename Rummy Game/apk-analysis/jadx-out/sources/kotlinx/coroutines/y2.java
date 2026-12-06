package kotlinx.coroutines;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
final class y2<U, T extends U> extends kotlinx.coroutines.internal.c0<T> implements Runnable {
    public final long d;

    public y2(long j, kotlin.t.d<? super U> dVar) {
        super(dVar.getContext(), dVar);
        this.d = j;
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.g2
    public String r0() {
        return super.r0() + "(timeMillis=" + this.d + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        O(z2.a(this.d, this));
    }
}
