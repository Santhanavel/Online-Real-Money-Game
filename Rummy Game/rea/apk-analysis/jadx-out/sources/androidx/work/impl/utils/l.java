package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.impl.n.p;

/* JADX INFO: compiled from: WorkForegroundRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements Runnable {
    static final String g = androidx.work.m.f("WorkForegroundRunnable");
    final androidx.work.impl.utils.futures.b<Void> a = androidx.work.impl.utils.futures.b.t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f1859b;
    final p c;
    final ListenableWorker d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final androidx.work.f f1860e;
    final androidx.work.impl.utils.p.a f;

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class a implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.b a;

        a(androidx.work.impl.utils.futures.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.r(l.this.d.getForegroundInfoAsync());
        }
    }

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class b implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.b a;

        b(androidx.work.impl.utils.futures.b bVar) {
            this.a = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                androidx.work.e eVar = (androidx.work.e) this.a.get();
                if (eVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", l.this.c.c));
                }
                androidx.work.m.c().a(l.g, String.format("Updating notification for %s", l.this.c.c), new Throwable[0]);
                l.this.d.setRunInForeground(true);
                l.this.a.r(l.this.f1860e.a(l.this.f1859b, l.this.d.getId(), eVar));
            } catch (Throwable th) {
                l.this.a.q(th);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public l(Context context, p pVar, ListenableWorker listenableWorker, androidx.work.f fVar, androidx.work.impl.utils.p.a aVar) {
        this.f1859b = context;
        this.c = pVar;
        this.d = listenableWorker;
        this.f1860e = fVar;
        this.f = aVar;
    }

    public p1.c.b.a.a.a<Void> a() {
        return this.a;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.c.q || androidx.core.os.a.c()) {
            this.a.p(null);
            return;
        }
        androidx.work.impl.utils.futures.b bVarT = androidx.work.impl.utils.futures.b.t();
        this.f.a().execute(new a(bVarT));
        bVarT.e(new b(bVarT), this.f.a());
    }
}
