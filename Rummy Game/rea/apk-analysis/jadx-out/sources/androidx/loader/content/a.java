package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import androidx.core.util.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncTaskLoader.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<D> extends c<D> {
    private final Executor j;
    volatile a<D>.RunnableC0063a k;
    volatile a<D>.RunnableC0063a l;
    long m;
    long n;
    Handler o;

    /* JADX INFO: renamed from: androidx.loader.content.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTaskLoader.java */
    final class RunnableC0063a extends ModernAsyncTask<Void, Void, D> implements Runnable {
        private final CountDownLatch j = new CountDownLatch(1);
        boolean k;

        RunnableC0063a() {
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void h(D d) {
            try {
                a.this.C(this, d);
            } finally {
                this.j.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        protected void i(D d) {
            try {
                a.this.D(this, d);
            } finally {
                this.j.countDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.loader.content.ModernAsyncTask
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D b(Void... voidArr) {
            try {
                return (D) a.this.I();
            } catch (OperationCanceledException e2) {
                if (f()) {
                    return null;
                }
                throw e2;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.k = false;
            a.this.E();
        }
    }

    public a(Context context) {
        this(context, ModernAsyncTask.h);
    }

    public void B() {
    }

    void C(a<D>.RunnableC0063a runnableC0063a, D d) {
        H(d);
        if (this.l == runnableC0063a) {
            w();
            this.n = SystemClock.uptimeMillis();
            this.l = null;
            f();
            E();
        }
    }

    void D(a<D>.RunnableC0063a runnableC0063a, D d) {
        if (this.k != runnableC0063a) {
            C(runnableC0063a, d);
            return;
        }
        if (k()) {
            H(d);
            return;
        }
        d();
        this.n = SystemClock.uptimeMillis();
        this.k = null;
        g(d);
    }

    void E() {
        if (this.l != null || this.k == null) {
            return;
        }
        if (this.k.k) {
            this.k.k = false;
            this.o.removeCallbacks(this.k);
        }
        if (this.m <= 0 || SystemClock.uptimeMillis() >= this.n + this.m) {
            this.k.c(this.j, null);
        } else {
            this.k.k = true;
            this.o.postAtTime(this.k, this.n + this.m);
        }
    }

    public boolean F() {
        return this.l != null;
    }

    public abstract D G();

    public void H(D d) {
    }

    protected D I() {
        return G();
    }

    @Override // androidx.loader.content.c
    @Deprecated
    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.h(str, fileDescriptor, printWriter, strArr);
        if (this.k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.k);
            printWriter.print(" waiting=");
            printWriter.println(this.k.k);
        }
        if (this.l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.l);
            printWriter.print(" waiting=");
            printWriter.println(this.l.k);
        }
        if (this.m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            h.c(this.m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            h.b(this.n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // androidx.loader.content.c
    protected boolean o() {
        if (this.k == null) {
            return false;
        }
        if (!this.f1442e) {
            this.h = true;
        }
        if (this.l != null) {
            if (this.k.k) {
                this.k.k = false;
                this.o.removeCallbacks(this.k);
            }
            this.k = null;
            return false;
        }
        if (this.k.k) {
            this.k.k = false;
            this.o.removeCallbacks(this.k);
            this.k = null;
            return false;
        }
        boolean zA = this.k.a(false);
        if (zA) {
            this.l = this.k;
            B();
        }
        this.k = null;
        return zA;
    }

    @Override // androidx.loader.content.c
    protected void q() {
        super.q();
        c();
        this.k = new RunnableC0063a();
        E();
    }

    private a(Context context, Executor executor) {
        super(context);
        this.n = -10000L;
        this.j = executor;
    }
}
