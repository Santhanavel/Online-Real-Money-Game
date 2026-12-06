package com.facebook.imagepipeline.memory;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class BasePool<V> implements com.facebook.common.memory.e<V> {
    private final Class<?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.facebook.common.memory.c f2854b;
    final d0 c;
    final SparseArray<f<V>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set<V> f2855e;
    private boolean f;
    final a g;
    final a h;
    private final e0 i;
    private boolean j;

    public static class InvalidSizeException extends RuntimeException {
        public InvalidSizeException(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    public static class InvalidValueException extends RuntimeException {
    }

    public static class PoolSizeViolationException extends RuntimeException {
        public PoolSizeViolationException(int i, int i2, int i3, int i4) {
            super("Pool hard cap violation? Hard cap = " + i + " Used size = " + i2 + " Free size = " + i3 + " Request size = " + i4);
        }
    }

    public static class SizeTooLargeException extends InvalidSizeException {
    }

    static class a {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2856b;

        a() {
        }

        public void a(int i) {
            int i2;
            int i3 = this.f2856b;
            if (i3 < i || (i2 = this.a) <= 0) {
                p1.b.d.d.a.M("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i), Integer.valueOf(this.f2856b), Integer.valueOf(this.a));
            } else {
                this.a = i2 - 1;
                this.f2856b = i3 - i;
            }
        }

        public void b(int i) {
            this.a++;
            this.f2856b += i;
        }
    }

    public BasePool(com.facebook.common.memory.c cVar, d0 d0Var, e0 e0Var) {
        this.a = getClass();
        p1.b.d.c.k.g(cVar);
        this.f2854b = cVar;
        p1.b.d.c.k.g(d0Var);
        this.c = d0Var;
        p1.b.d.c.k.g(e0Var);
        this.i = e0Var;
        this.d = new SparseArray<>();
        if (this.c.d) {
            q();
        } else {
            u(new SparseIntArray(0));
        }
        this.f2855e = p1.b.d.c.m.b();
        this.h = new a();
        this.g = new a();
    }

    private synchronized void h() {
        p1.b.d.c.k.i(!s() || this.h.f2856b == 0);
    }

    private void i(SparseIntArray sparseIntArray) {
        this.d.clear();
        for (int i = 0; i < sparseIntArray.size(); i++) {
            int iKeyAt = sparseIntArray.keyAt(i);
            this.d.put(iKeyAt, new f<>(o(iKeyAt), sparseIntArray.valueAt(i), 0, this.c.d));
        }
    }

    private synchronized f<V> l(int i) {
        return this.d.get(i);
    }

    private synchronized void q() {
        SparseIntArray sparseIntArray = this.c.c;
        if (sparseIntArray != null) {
            i(sparseIntArray);
            this.f = false;
        } else {
            this.f = true;
        }
    }

    private synchronized void u(SparseIntArray sparseIntArray) {
        p1.b.d.c.k.g(sparseIntArray);
        this.d.clear();
        SparseIntArray sparseIntArray2 = this.c.c;
        if (sparseIntArray2 != null) {
            for (int i = 0; i < sparseIntArray2.size(); i++) {
                int iKeyAt = sparseIntArray2.keyAt(i);
                this.d.put(iKeyAt, new f<>(o(iKeyAt), sparseIntArray2.valueAt(i), sparseIntArray.get(iKeyAt, 0), this.c.d));
            }
            this.f = false;
        } else {
            this.f = true;
        }
    }

    @SuppressLint({"InvalidAccessToGuardedField"})
    private void v() {
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.y(this.a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.g.a), Integer.valueOf(this.g.f2856b), Integer.valueOf(this.h.a), Integer.valueOf(this.h.f2856b));
        }
    }

    @Override // com.facebook.common.memory.e, com.facebook.common.references.h
    public void a(V v) {
        p1.b.d.c.k.g(v);
        int iN = n(v);
        int iO = o(iN);
        synchronized (this) {
            f<V> fVarL = l(iN);
            if (!this.f2855e.remove(v)) {
                p1.b.d.d.a.g(this.a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(iN));
                j(v);
                this.i.e(iO);
            } else if (fVarL == null || fVarL.f() || s() || !t(v)) {
                if (fVarL != null) {
                    fVarL.b();
                }
                if (p1.b.d.d.a.t(2)) {
                    p1.b.d.d.a.w(this.a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(iN));
                }
                j(v);
                this.g.a(iO);
                this.i.e(iO);
            } else {
                fVarL.h(v);
                this.h.b(iO);
                this.g.a(iO);
                this.i.g(iO);
                if (p1.b.d.d.a.t(2)) {
                    p1.b.d.d.a.w(this.a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(iN));
                }
            }
            v();
        }
    }

    protected abstract V f(int i);

    synchronized boolean g(int i) {
        if (this.j) {
            return true;
        }
        int i2 = this.c.a;
        if (i > i2 - this.g.f2856b) {
            this.i.f();
            return false;
        }
        int i3 = this.c.f2869b;
        if (i > i3 - (this.g.f2856b + this.h.f2856b)) {
            x(i3 - i);
        }
        if (i <= i2 - (this.g.f2856b + this.h.f2856b)) {
            return true;
        }
        this.i.f();
        return false;
    }

    @Override // com.facebook.common.memory.e
    public V get(int i) throws Throwable {
        V vP;
        h();
        int iM = m(i);
        synchronized (this) {
            f<V> fVarK = k(iM);
            if (fVarK != null && (vP = p(fVarK)) != null) {
                p1.b.d.c.k.i(this.f2855e.add(vP));
                int iN = n(vP);
                int iO = o(iN);
                this.g.b(iO);
                this.h.a(iO);
                this.i.b(iO);
                v();
                if (p1.b.d.d.a.t(2)) {
                    p1.b.d.d.a.w(this.a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vP)), Integer.valueOf(iN));
                }
                return vP;
            }
            int iO2 = o(iM);
            if (!g(iO2)) {
                throw new PoolSizeViolationException(this.c.a, this.g.f2856b, this.h.f2856b, iO2);
            }
            this.g.b(iO2);
            if (fVarK != null) {
                fVarK.e();
            }
            V vF = null;
            try {
                vF = f(iM);
            } catch (Throwable th) {
                synchronized (this) {
                    this.g.a(iO2);
                    f<V> fVarK2 = k(iM);
                    if (fVarK2 != null) {
                        fVarK2.b();
                    }
                    p1.b.d.c.p.c(th);
                }
            }
            synchronized (this) {
                p1.b.d.c.k.i(this.f2855e.add(vF));
                y();
                this.i.a(iO2);
                v();
                if (p1.b.d.d.a.t(2)) {
                    p1.b.d.d.a.w(this.a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vF)), Integer.valueOf(iM));
                }
            }
            return vF;
        }
    }

    protected abstract void j(V v);

    synchronized f<V> k(int i) {
        f<V> fVar = this.d.get(i);
        if (fVar == null && this.f) {
            if (p1.b.d.d.a.t(2)) {
                p1.b.d.d.a.v(this.a, "creating new bucket %s", Integer.valueOf(i));
            }
            f<V> fVarW = w(i);
            this.d.put(i, fVarW);
            return fVarW;
        }
        return fVar;
    }

    protected abstract int m(int i);

    protected abstract int n(V v);

    protected abstract int o(int i);

    protected synchronized V p(f<V> fVar) {
        return fVar.c();
    }

    protected void r() {
        this.f2854b.a(this);
        this.i.c(this);
    }

    synchronized boolean s() {
        boolean z;
        z = this.g.f2856b + this.h.f2856b > this.c.f2869b;
        if (z) {
            this.i.d();
        }
        return z;
    }

    protected boolean t(V v) {
        p1.b.d.c.k.g(v);
        return true;
    }

    f<V> w(int i) {
        return new f<>(o(i), Integer.MAX_VALUE, 0, this.c.d);
    }

    synchronized void x(int i) {
        int iMin = Math.min((this.g.f2856b + this.h.f2856b) - i, this.h.f2856b);
        if (iMin <= 0) {
            return;
        }
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.x(this.a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i), Integer.valueOf(this.g.f2856b + this.h.f2856b), Integer.valueOf(iMin));
        }
        v();
        for (int i2 = 0; i2 < this.d.size() && iMin > 0; i2++) {
            f<V> fVarValueAt = this.d.valueAt(i2);
            p1.b.d.c.k.g(fVarValueAt);
            f<V> fVar = fVarValueAt;
            while (iMin > 0) {
                V vG = fVar.g();
                if (vG == null) {
                    break;
                }
                j(vG);
                iMin -= fVar.a;
                this.h.a(fVar.a);
            }
        }
        v();
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.w(this.a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i), Integer.valueOf(this.g.f2856b + this.h.f2856b));
        }
    }

    synchronized void y() {
        if (s()) {
            x(this.c.f2869b);
        }
    }

    public BasePool(com.facebook.common.memory.c cVar, d0 d0Var, e0 e0Var, boolean z) {
        this(cVar, d0Var, e0Var);
        this.j = z;
    }
}
