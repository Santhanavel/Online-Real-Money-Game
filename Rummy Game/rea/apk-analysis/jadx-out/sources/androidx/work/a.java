package androidx.work;

import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f1751b;
    final v c;
    final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final r f1752e;
    final g f;
    final String g;
    final int h;
    final int i;
    final int j;
    final int k;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.java */
    class ThreadFactoryC0088a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f1753b;

        ThreadFactoryC0088a(a aVar, boolean z) {
            this.f1753b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f1753b ? "WM.task-" : "androidx.work-") + this.a.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public static final class b {
        Executor a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        v f1754b;
        i c;
        Executor d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        r f1755e;
        g f;
        String g;
        int h = 4;
        int i = 0;
        int j = Integer.MAX_VALUE;
        int k = 20;

        public a a() {
            return new a(this);
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public interface c {
        a a();
    }

    a(b bVar) {
        Executor executor = bVar.a;
        if (executor == null) {
            this.a = a(false);
        } else {
            this.a = executor;
        }
        Executor executor2 = bVar.d;
        if (executor2 == null) {
            this.f1751b = a(true);
        } else {
            this.f1751b = executor2;
        }
        v vVar = bVar.f1754b;
        if (vVar == null) {
            this.c = v.c();
        } else {
            this.c = vVar;
        }
        i iVar = bVar.c;
        if (iVar == null) {
            this.d = i.c();
        } else {
            this.d = iVar;
        }
        r rVar = bVar.f1755e;
        if (rVar == null) {
            this.f1752e = new androidx.work.impl.a();
        } else {
            this.f1752e = rVar;
        }
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.f = bVar.f;
        this.g = bVar.g;
    }

    private Executor a(boolean z) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z));
    }

    private ThreadFactory b(boolean z) {
        return new ThreadFactoryC0088a(this, z);
    }

    public String c() {
        return this.g;
    }

    public g d() {
        return this.f;
    }

    public Executor e() {
        return this.a;
    }

    public i f() {
        return this.d;
    }

    public int g() {
        return this.j;
    }

    public int h() {
        return Build.VERSION.SDK_INT == 23 ? this.k / 2 : this.k;
    }

    public int i() {
        return this.i;
    }

    public int j() {
        return this.h;
    }

    public r k() {
        return this.f1752e;
    }

    public Executor l() {
        return this.f1751b;
    }

    public v m() {
        return this.c;
    }
}
