package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
@KeepName
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.i> extends com.google.android.gms.common.api.e<R> {
    static final ThreadLocal<Boolean> p = new g3();
    public static final /* synthetic */ int q = 0;
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final a<R> f3465b;
    protected final WeakReference<com.google.android.gms.common.api.d> c;
    private final CountDownLatch d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<com.google.android.gms.common.api.e.a> f3466e;
    private com.google.android.gms.common.api.j<? super R> f;
    private final AtomicReference<s2> g;
    private R h;
    private Status i;
    private volatile boolean j;
    private boolean k;
    private boolean l;
    private com.google.android.gms.common.internal.l m;

    @KeepName
    private i3 mResultGuardian;
    private volatile r2<R> n;
    private boolean o;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a<R extends com.google.android.gms.common.api.i> extends p1.c.a.c.b.d.j {
        public a(Looper looper) {
            super(looper);
        }

        public final void a(com.google.android.gms.common.api.j<? super R> jVar, R r) {
            int i = BasePendingResult.q;
            com.google.android.gms.common.internal.r.k(jVar);
            sendMessage(obtainMessage(1, new Pair(jVar, r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                com.google.android.gms.common.api.j jVar = (com.google.android.gms.common.api.j) pair.first;
                com.google.android.gms.common.api.i iVar = (com.google.android.gms.common.api.i) pair.second;
                try {
                    jVar.a(iVar);
                    return;
                } catch (RuntimeException e2) {
                    BasePendingResult.n(iVar);
                    throw e2;
                }
            }
            if (i == 2) {
                ((BasePendingResult) message.obj).f(Status.i);
                return;
            }
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("BasePendingResult", sb.toString(), new Exception());
        }
    }

    @Deprecated
    BasePendingResult() {
        this.a = new Object();
        this.d = new CountDownLatch(1);
        this.f3466e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f3465b = new a<>(Looper.getMainLooper());
        this.c = new WeakReference<>(null);
    }

    private final R j() {
        R r;
        synchronized (this.a) {
            com.google.android.gms.common.internal.r.o(!this.j, "Result has already been consumed.");
            com.google.android.gms.common.internal.r.o(h(), "Result is not ready.");
            r = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        s2 andSet = this.g.getAndSet(null);
        if (andSet != null) {
            andSet.a.a.remove(this);
        }
        com.google.android.gms.common.internal.r.k(r);
        return r;
    }

    private final void k(R r) {
        this.h = r;
        this.i = r.getStatus();
        h3 h3Var = null;
        this.m = null;
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            com.google.android.gms.common.api.j<? super R> jVar = this.f;
            if (jVar != null) {
                this.f3465b.removeMessages(2);
                this.f3465b.a(jVar, j());
            } else if (this.h instanceof com.google.android.gms.common.api.g) {
                this.mResultGuardian = new i3(this, h3Var);
            }
        }
        ArrayList<com.google.android.gms.common.api.e.a> arrayList = this.f3466e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a(this.i);
        }
        this.f3466e.clear();
    }

    public static void n(com.google.android.gms.common.api.i iVar) {
        if (iVar instanceof com.google.android.gms.common.api.g) {
            try {
                ((com.google.android.gms.common.api.g) iVar).release();
            } catch (RuntimeException e2) {
                String strValueOf = String.valueOf(iVar);
                String.valueOf(strValueOf).length();
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(strValueOf)), e2);
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final void b(com.google.android.gms.common.api.e.a aVar) {
        com.google.android.gms.common.internal.r.b(aVar != null, "Callback cannot be null.");
        synchronized (this.a) {
            if (h()) {
                aVar.a(this.i);
            } else {
                this.f3466e.add(aVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.e
    public final R c(long j, TimeUnit timeUnit) {
        if (j > 0) {
            com.google.android.gms.common.internal.r.j("await must not be called on the UI thread when time is greater than zero.");
        }
        com.google.android.gms.common.internal.r.o(!this.j, "Result has already been consumed.");
        com.google.android.gms.common.internal.r.o(this.n == null, "Cannot await if then() has been called.");
        try {
            if (!this.d.await(j, timeUnit)) {
                f(Status.i);
            }
        } catch (InterruptedException unused) {
            f(Status.g);
        }
        com.google.android.gms.common.internal.r.o(h(), "Result is not ready.");
        return (R) j();
    }

    public void d() {
        synchronized (this.a) {
            if (!this.k && !this.j) {
                com.google.android.gms.common.internal.l lVar = this.m;
                if (lVar != null) {
                    try {
                        lVar.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                n(this.h);
                this.k = true;
                k(e(Status.j));
            }
        }
    }

    protected abstract R e(Status status);

    @Deprecated
    public final void f(Status status) {
        synchronized (this.a) {
            if (!h()) {
                i(e(status));
                this.l = true;
            }
        }
    }

    public final boolean g() {
        boolean z;
        synchronized (this.a) {
            z = this.k;
        }
        return z;
    }

    public final boolean h() {
        return this.d.getCount() == 0;
    }

    public final void i(R r) {
        synchronized (this.a) {
            if (this.l || this.k) {
                n(r);
                return;
            }
            h();
            com.google.android.gms.common.internal.r.o(!h(), "Results have already been set");
            com.google.android.gms.common.internal.r.o(!this.j, "Result has already been consumed");
            k(r);
        }
    }

    public final void m() {
        boolean z = true;
        if (!this.o && !p.get().booleanValue()) {
            z = false;
        }
        this.o = z;
    }

    public final boolean o() {
        boolean zG;
        synchronized (this.a) {
            if (this.c.get() == null || !this.o) {
                d();
            }
            zG = g();
        }
        return zG;
    }

    public final void p(s2 s2Var) {
        this.g.set(s2Var);
    }

    protected BasePendingResult(com.google.android.gms.common.api.d dVar) {
        this.a = new Object();
        this.d = new CountDownLatch(1);
        this.f3466e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f3465b = new a<>(dVar != null ? dVar.l() : Looper.getMainLooper());
        this.c = new WeakReference<>(dVar);
    }
}
