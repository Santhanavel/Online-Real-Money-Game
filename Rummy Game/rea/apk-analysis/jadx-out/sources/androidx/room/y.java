package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AutoCloser.java */
/* JADX INFO: loaded from: classes.dex */
final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f1616e;
    final Executor f;
    u.g.a.b i;
    private u.g.a.c a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1615b = new Handler(Looper.getMainLooper());
    Runnable c = null;
    final Object d = new Object();
    int g = 0;
    long h = SystemClock.uptimeMillis();
    private boolean j = false;
    private final Runnable k = new a();
    final Runnable l = new b();

    /* JADX INFO: compiled from: AutoCloser.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y yVar = y.this;
            yVar.f.execute(yVar.l);
        }
    }

    /* JADX INFO: compiled from: AutoCloser.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (y.this.d) {
                if (SystemClock.uptimeMillis() - y.this.h < y.this.f1616e) {
                    return;
                }
                if (y.this.g != 0) {
                    return;
                }
                if (y.this.c == null) {
                    throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                y.this.c.run();
                if (y.this.i != null && y.this.i.isOpen()) {
                    try {
                        y.this.i.close();
                        y.this.i = null;
                    } catch (IOException e2) {
                        androidx.room.b1.e.a(e2);
                        throw null;
                    }
                }
            }
        }
    }

    y(long j, TimeUnit timeUnit, Executor executor) {
        this.f1616e = timeUnit.toMillis(j);
        this.f = executor;
    }

    public void a() throws IOException {
        synchronized (this.d) {
            this.j = true;
            if (this.i != null) {
                this.i.close();
            }
            this.i = null;
        }
    }

    public void b() {
        synchronized (this.d) {
            if (this.g <= 0) {
                throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
            }
            int i = this.g - 1;
            this.g = i;
            if (i == 0) {
                if (this.i == null) {
                } else {
                    this.f1615b.postDelayed(this.k, this.f1616e);
                }
            }
        }
    }

    public <V> V c(u.a.a.c.a<u.g.a.b, V> aVar) {
        try {
            return aVar.apply(e());
        } finally {
            b();
        }
    }

    public u.g.a.b d() {
        u.g.a.b bVar;
        synchronized (this.d) {
            bVar = this.i;
        }
        return bVar;
    }

    public u.g.a.b e() {
        synchronized (this.d) {
            this.f1615b.removeCallbacks(this.k);
            this.g++;
            if (this.j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            if (this.i != null && this.i.isOpen()) {
                return this.i;
            }
            if (this.a == null) {
                throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
            }
            u.g.a.b bVarZ = this.a.Z();
            this.i = bVarZ;
            return bVarZ;
        }
    }

    public void f(u.g.a.c cVar) {
        if (this.a != null) {
            Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
        } else {
            this.a = cVar;
        }
    }

    public boolean g() {
        return !this.j;
    }

    public void h(Runnable runnable) {
        this.c = runnable;
    }
}
