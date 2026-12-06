package kotlinx.coroutines;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
final class s2 implements Runnable {
    private final i0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<kotlin.q> f6037b;

    /* JADX WARN: Multi-variable type inference failed */
    public s2(i0 i0Var, n<? super kotlin.q> nVar) {
        this.a = i0Var;
        this.f6037b = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f6037b.n(this.a, kotlin.q.a);
    }
}
