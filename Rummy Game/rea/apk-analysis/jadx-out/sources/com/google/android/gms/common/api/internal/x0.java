package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends com.google.android.gms.common.api.d implements q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f3540b;
    private final com.google.android.gms.common.internal.n0 c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3541e;
    private final Context f;
    private final Looper g;
    private volatile boolean i;
    private long j;
    private long k;
    private final v0 l;
    private final com.google.android.gms.common.e m;
    zabx n;
    final Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> o;
    Set<Scope> p;
    final com.google.android.gms.common.internal.e q;
    final Map<com.google.android.gms.common.api.a<?>, Boolean> r;
    final com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final k f3542t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList<j3> f3543u;
    private Integer v;
    Set<r2> w;
    final t2 x;
    private final com.google.android.gms.common.internal.m0 y;
    private s1 d = null;
    final Queue<d<?, ?>> h = new LinkedList();

    public x0(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.e eVar, com.google.android.gms.common.e eVar2, com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a, Map<com.google.android.gms.common.api.a<?>, Boolean> map, List<com.google.android.gms.common.api.d.b> list, List<com.google.android.gms.common.api.d.c> list2, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map2, int i, int i2, ArrayList<j3> arrayList) {
        this.j = true != com.google.android.gms.common.util.e.c() ? 120000L : 10000L;
        this.k = 5000L;
        this.p = new HashSet();
        this.f3542t = new k();
        this.v = null;
        this.w = null;
        u0 u0Var = new u0(this);
        this.y = u0Var;
        this.f = context;
        this.f3540b = lock;
        this.c = new com.google.android.gms.common.internal.n0(looper, u0Var);
        this.g = looper;
        this.l = new v0(this, looper);
        this.m = eVar2;
        this.f3541e = i;
        if (i >= 0) {
            this.v = Integer.valueOf(i2);
        }
        this.r = map;
        this.o = map2;
        this.f3543u = arrayList;
        this.x = new t2();
        Iterator<com.google.android.gms.common.api.d.b> it = list.iterator();
        while (it.hasNext()) {
            this.c.f(it.next());
        }
        Iterator<com.google.android.gms.common.api.d.c> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.c.g(it2.next());
        }
        this.q = eVar;
        this.s = abstractC0221a;
    }

    private final void A() {
        this.c.b();
        s1 s1Var = this.d;
        com.google.android.gms.common.internal.r.k(s1Var);
        s1Var.a();
    }

    public static int t(Iterable<com.google.android.gms.common.api.a.f> iterable, boolean z) {
        boolean zS = false;
        boolean zA = false;
        for (com.google.android.gms.common.api.a.f fVar : iterable) {
            zS |= fVar.s();
            zA |= fVar.a();
        }
        if (zS) {
            return (zA && z) ? 2 : 1;
        }
        return 3;
    }

    static String v(int i) {
        if (i == 1) {
            return "SIGN_IN_MODE_REQUIRED";
        }
        if (i != 2) {
            return i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
        }
        return "SIGN_IN_MODE_OPTIONAL";
    }

    static /* bridge */ /* synthetic */ void w(x0 x0Var) {
        x0Var.f3540b.lock();
        try {
            if (x0Var.i) {
                x0Var.A();
            }
        } finally {
            x0Var.f3540b.unlock();
        }
    }

    static /* bridge */ /* synthetic */ void x(x0 x0Var) {
        x0Var.f3540b.lock();
        try {
            if (x0Var.y()) {
                x0Var.A();
            }
        } finally {
            x0Var.f3540b.unlock();
        }
    }

    private final void z(int i) {
        Integer num = this.v;
        if (num == null) {
            this.v = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String strV = v(i);
            String strV2 = v(this.v.intValue());
            StringBuilder sb = new StringBuilder(strV.length() + 51 + strV2.length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(strV);
            sb.append(". Mode was already set to ");
            sb.append(strV2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d != null) {
            return;
        }
        boolean zS = false;
        boolean zA = false;
        for (com.google.android.gms.common.api.a.f fVar : this.o.values()) {
            zS |= fVar.s();
            zA |= fVar.a();
        }
        int iIntValue = this.v.intValue();
        if (iIntValue == 1) {
            if (!zS) {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }
            if (zA) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        } else if (iIntValue == 2 && zS) {
            this.d = w.p(this.f, this, this.f3540b, this.g, this.m, this.o, this.q, this.r, this.s, this.f3543u);
            return;
        }
        this.d = new b1(this.f, this, this.f3540b, this.g, this.m, this.o, this.q, this.r, this.s, this.f3543u, this);
    }

    @Override // com.google.android.gms.common.api.internal.q1
    public final void a(Bundle bundle) {
        while (!this.h.isEmpty()) {
            h(this.h.remove());
        }
        this.c.d(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.q1
    public final void b(int i, boolean z) {
        if (i == 1) {
            if (!z && !this.i) {
                this.i = true;
                if (this.n == null && !com.google.android.gms.common.util.e.c()) {
                    try {
                        this.n = this.m.x(this.f.getApplicationContext(), new w0(this));
                    } catch (SecurityException unused) {
                    }
                }
                v0 v0Var = this.l;
                v0Var.sendMessageDelayed(v0Var.obtainMessage(1), this.j);
                v0 v0Var2 = this.l;
                v0Var2.sendMessageDelayed(v0Var2.obtainMessage(2), this.k);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.x.a.toArray(new BasePendingResult[0])) {
            basePendingResult.f(t2.c);
        }
        this.c.e(i);
        this.c.a();
        if (i == 2) {
            A();
        }
    }

    @Override // com.google.android.gms.common.api.internal.q1
    public final void c(com.google.android.gms.common.b bVar) {
        if (!this.m.k(this.f, bVar.G())) {
            y();
        }
        if (this.i) {
            return;
        }
        this.c.c(bVar);
        this.c.a();
    }

    @Override // com.google.android.gms.common.api.d
    public final void d() {
        this.f3540b.lock();
        try {
            int i = 2;
            boolean z = false;
            if (this.f3541e >= 0) {
                com.google.android.gms.common.internal.r.o(this.v != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.v;
                if (num == null) {
                    this.v = Integer.valueOf(t(this.o.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            Integer num2 = this.v;
            com.google.android.gms.common.internal.r.k(num2);
            int iIntValue = num2.intValue();
            this.f3540b.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i = iIntValue;
                    }
                    StringBuilder sb = new StringBuilder(33);
                    sb.append("Illegal sign-in mode: ");
                    sb.append(i);
                    com.google.android.gms.common.internal.r.b(z, sb.toString());
                    z(i);
                    A();
                    this.f3540b.unlock();
                    return;
                }
                i = iIntValue;
                StringBuilder sb2 = new StringBuilder(33);
                sb2.append("Illegal sign-in mode: ");
                sb2.append(i);
                com.google.android.gms.common.internal.r.b(z, sb2.toString());
                z(i);
                A();
                this.f3540b.unlock();
                return;
            } finally {
                this.f3540b.unlock();
            }
            z = true;
        } catch (Throwable th) {
            this.f3540b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void e() {
        Lock lock;
        this.f3540b.lock();
        try {
            this.x.b();
            s1 s1Var = this.d;
            if (s1Var != null) {
                s1Var.g();
            }
            this.f3542t.c();
            for (d<?, ?> dVar : this.h) {
                dVar.p(null);
                dVar.d();
            }
            this.h.clear();
            if (this.d == null) {
                lock = this.f3540b;
            } else {
                y();
                this.c.a();
                lock = this.f3540b;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.f3540b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.i);
        printWriter.append(" mWorkQueue.size()=").print(this.h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.x.a.size());
        s1 s1Var = this.d;
        if (s1Var != null) {
            s1Var.i(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T g(T t2) {
        Lock lock;
        com.google.android.gms.common.api.a<?> aVarR = t2.r();
        boolean zContainsKey = this.o.containsKey(t2.s());
        String strD = aVarR != null ? aVarR.d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(strD);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.r.b(zContainsKey, sb.toString());
        this.f3540b.lock();
        try {
            s1 s1Var = this.d;
            if (s1Var == null) {
                this.h.add(t2);
                lock = this.f3540b;
            } else {
                t2 = (T) s1Var.b(t2);
                lock = this.f3540b;
            }
            lock.unlock();
            return t2;
        } catch (Throwable th) {
            this.f3540b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T h(T t2) {
        Lock lock;
        com.google.android.gms.common.api.a<?> aVarR = t2.r();
        boolean zContainsKey = this.o.containsKey(t2.s());
        String strD = aVarR != null ? aVarR.d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(strD);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.r.b(zContainsKey, sb.toString());
        this.f3540b.lock();
        try {
            s1 s1Var = this.d;
            if (s1Var == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (this.i) {
                this.h.add(t2);
                while (!this.h.isEmpty()) {
                    d<?, ?> dVarRemove = this.h.remove();
                    this.x.a(dVarRemove);
                    dVarRemove.w(Status.h);
                }
                lock = this.f3540b;
            } else {
                t2 = (T) s1Var.d(t2);
                lock = this.f3540b;
            }
            lock.unlock();
            return t2;
        } catch (Throwable th) {
            this.f3540b.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final <C extends com.google.android.gms.common.api.a.f> C j(com.google.android.gms.common.api.a.c<C> cVar) {
        C c = (C) this.o.get(cVar);
        com.google.android.gms.common.internal.r.l(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.d
    public final Context k() {
        return this.f;
    }

    @Override // com.google.android.gms.common.api.d
    public final Looper l() {
        return this.g;
    }

    @Override // com.google.android.gms.common.api.d
    public final boolean m() {
        s1 s1Var = this.d;
        return s1Var != null && s1Var.c();
    }

    @Override // com.google.android.gms.common.api.d
    public final boolean n(q qVar) {
        s1 s1Var = this.d;
        return s1Var != null && s1Var.h(qVar);
    }

    @Override // com.google.android.gms.common.api.d
    public final void o() {
        s1 s1Var = this.d;
        if (s1Var != null) {
            s1Var.f();
        }
    }

    @Override // com.google.android.gms.common.api.d
    public final void p(com.google.android.gms.common.api.d.c cVar) {
        this.c.g(cVar);
    }

    @Override // com.google.android.gms.common.api.d
    public final void q(com.google.android.gms.common.api.d.c cVar) {
        this.c.h(cVar);
    }

    @Override // com.google.android.gms.common.api.d
    public final void r(r2 r2Var) {
        this.f3540b.lock();
        try {
            Set<r2> set = this.w;
            if (set == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (set.remove(r2Var)) {
                this.f3540b.lock();
                try {
                    Set<r2> set2 = this.w;
                    if (set2 == null) {
                        this.f3540b.unlock();
                    } else {
                        boolean z = !set2.isEmpty();
                        this.f3540b.unlock();
                        if (!z) {
                        }
                    }
                    s1 s1Var = this.d;
                    if (s1Var != null) {
                        s1Var.e();
                    }
                } finally {
                    this.f3540b.unlock();
                }
            } else {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            }
        } catch (Throwable th) {
            this.f3540b.unlock();
            throw th;
        }
    }

    final String u() {
        StringWriter stringWriter = new StringWriter();
        f("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    final boolean y() {
        if (!this.i) {
            return false;
        }
        this.i = false;
        this.l.removeMessages(2);
        this.l.removeMessages(1);
        zabx zabxVar = this.n;
        if (zabxVar != null) {
            zabxVar.b();
            this.n = null;
        }
        return true;
    }
}
