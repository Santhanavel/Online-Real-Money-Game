package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.p.k;
import com.bumptech.glide.request.j.j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestFutureTarget.java */
/* JADX INFO: loaded from: classes.dex */
public class e<R> implements c<R>, f<R> {
    private static final a k = new a();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2412b;
    private final boolean c;
    private final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private R f2413e;
    private d f;
    private boolean g;
    private boolean h;
    private boolean i;
    private GlideException j;

    /* JADX INFO: compiled from: RequestFutureTarget.java */
    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    public e(int i, int i2) {
        this(i, i2, true, k);
    }

    private synchronized R i(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.c && !isDone()) {
            k.a();
        }
        if (this.g) {
            throw new CancellationException();
        }
        if (this.i) {
            throw new ExecutionException(this.j);
        }
        if (this.h) {
            return this.f2413e;
        }
        if (l == null) {
            this.d.b(this, 0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                this.d.b(this, jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.i) {
            throw new ExecutionException(this.j);
        }
        if (this.g) {
            throw new CancellationException();
        }
        if (!this.h) {
            throw new TimeoutException();
        }
        return this.f2413e;
    }

    @Override // com.bumptech.glide.request.j.j
    public void a(com.bumptech.glide.request.j.i iVar) {
    }

    @Override // com.bumptech.glide.request.j.j
    public synchronized void b(R r, com.bumptech.glide.request.k.b<? super R> bVar) {
    }

    @Override // com.bumptech.glide.request.j.j
    public synchronized void c(d dVar) {
        this.f = dVar;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.g = true;
            this.d.a(this);
            d dVar = null;
            if (z) {
                d dVar2 = this.f;
                this.f = null;
                dVar = dVar2;
            }
            if (dVar != null) {
                dVar.clear();
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.request.j.j
    public synchronized void d(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.j.j
    public void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.j.j
    public void g(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return i(null);
        } catch (TimeoutException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.bumptech.glide.request.j.j
    public synchronized d getRequest() {
        return this.f;
    }

    @Override // com.bumptech.glide.request.j.j
    public void h(com.bumptech.glide.request.j.i iVar) {
        iVar.f(this.a, this.f2412b);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.g || this.h || this.i;
    }

    @Override // com.bumptech.glide.l.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.f
    public synchronized boolean onLoadFailed(GlideException glideException, Object obj, j<R> jVar, boolean z) {
        this.i = true;
        this.j = glideException;
        this.d.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public synchronized boolean onResourceReady(R r, Object obj, j<R> jVar, DataSource dataSource, boolean z) {
        this.h = true;
        this.f2413e = r;
        this.d.a(this);
        return false;
    }

    @Override // com.bumptech.glide.l.m
    public void onStart() {
    }

    @Override // com.bumptech.glide.l.m
    public void onStop() {
    }

    e(int i, int i2, boolean z, a aVar) {
        this.a = i;
        this.f2412b = i2;
        this.c = z;
        this.d = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return i(Long.valueOf(timeUnit.toMillis(j)));
    }
}
