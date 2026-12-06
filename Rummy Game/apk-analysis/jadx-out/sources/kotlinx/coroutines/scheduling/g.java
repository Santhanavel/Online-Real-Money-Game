package kotlinx.coroutines.scheduling;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g implements Runnable {
    public long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f6045b;

    public g(long j, h hVar) {
        this.a = j;
        this.f6045b = hVar;
    }

    public g() {
        this(0L, k.f);
    }
}
