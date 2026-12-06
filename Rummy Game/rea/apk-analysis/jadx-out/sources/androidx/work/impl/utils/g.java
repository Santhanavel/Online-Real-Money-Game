package androidx.work.impl.utils;

/* JADX INFO: compiled from: PruneWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements Runnable {
    private final androidx.work.impl.j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.c f1853b = new androidx.work.impl.c();

    public g(androidx.work.impl.j jVar) {
        this.a = jVar;
    }

    public androidx.work.o a() {
        return this.f1853b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.w().J().c();
            this.f1853b.a(androidx.work.o.a);
        } catch (Throwable th) {
            this.f1853b.a(new androidx.work.o.b.a(th));
        }
    }
}
