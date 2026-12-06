package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: classes.dex */
public class n<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f2080e = Executors.newCachedThreadPool();
    private final Set<i<T>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<i<Throwable>> f2081b;
    private final Handler c;
    private volatile m<T> d;

    /* JADX INFO: compiled from: LottieTask.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (n.this.d == null) {
                return;
            }
            m mVar = n.this.d;
            if (mVar.b() != null) {
                n.this.i(mVar.b());
            } else {
                n.this.g(mVar.a());
            }
        }
    }

    /* JADX INFO: compiled from: LottieTask.java */
    private class b extends FutureTask<m<T>> {
        b(Callable<m<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                n.this.l(get());
            } catch (InterruptedException | ExecutionException e2) {
                n.this.l(new m(e2));
            }
        }
    }

    public n(Callable<m<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f2081b);
        if (arrayList.isEmpty()) {
            com.airbnb.lottie.u.d.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((i) it.next()).onResult(th);
        }
    }

    private void h() {
        this.c.post(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i(T t2) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onResult(t2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(m<T> mVar) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = mVar;
        h();
    }

    public synchronized n<T> e(i<Throwable> iVar) {
        if (this.d != null && this.d.a() != null) {
            iVar.onResult(this.d.a());
        }
        this.f2081b.add(iVar);
        return this;
    }

    public synchronized n<T> f(i<T> iVar) {
        if (this.d != null && this.d.b() != null) {
            iVar.onResult(this.d.b());
        }
        this.a.add(iVar);
        return this;
    }

    public synchronized n<T> j(i<Throwable> iVar) {
        this.f2081b.remove(iVar);
        return this;
    }

    public synchronized n<T> k(i<T> iVar) {
        this.a.remove(iVar);
        return this;
    }

    n(Callable<m<T>> callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.f2081b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (!z) {
            f2080e.execute(new b(callable));
            return;
        }
        try {
            l(callable.call());
        } catch (Throwable th) {
            l(new m<>(th));
        }
    }
}
