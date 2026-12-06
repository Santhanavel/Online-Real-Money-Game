package com.facebook.datasource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p1.b.d.c.j;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: compiled from: IncreasingQualityDataSourceSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T> implements n<b<T>> {
    private final List<n<b<T>>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2692b;

    /* JADX INFO: compiled from: IncreasingQualityDataSourceSupplier.java */
    private class a extends AbstractDataSource<T> {
        private ArrayList<b<T>> i;
        private int j;
        private int k;
        private AtomicInteger l;
        private Throwable m;
        private Map<String, Object> n;

        /* JADX INFO: renamed from: com.facebook.datasource.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IncreasingQualityDataSourceSupplier.java */
        private class C0162a implements d<T> {
            private int a;

            public C0162a(int i) {
                this.a = i;
            }

            @Override // com.facebook.datasource.d
            public void a(b<T> bVar) {
            }

            @Override // com.facebook.datasource.d
            public void b(b<T> bVar) {
                a.this.F(this.a, bVar);
            }

            @Override // com.facebook.datasource.d
            public void c(b<T> bVar) {
                if (bVar.a()) {
                    a.this.G(this.a, bVar);
                } else if (bVar.isFinished()) {
                    a.this.F(this.a, bVar);
                }
            }

            @Override // com.facebook.datasource.d
            public void d(b<T> bVar) {
                if (this.a == 0) {
                    a.this.r(bVar.c());
                }
            }
        }

        public a() {
            if (f.this.f2692b) {
                return;
            }
            z();
        }

        private synchronized b<T> A(int i) {
            b<T> bVar;
            bVar = null;
            if (this.i != null && i < this.i.size()) {
                bVar = this.i.set(i, null);
            }
            return bVar;
        }

        private synchronized b<T> B(int i) {
            return (this.i == null || i >= this.i.size()) ? null : this.i.get(i);
        }

        private synchronized b<T> C() {
            return B(this.j);
        }

        private void D() {
            Throwable th;
            if (this.l.incrementAndGet() != this.k || (th = this.m) == null) {
                return;
            }
            p(th, this.n);
        }

        private void E(int i, b<T> bVar, boolean z) {
            synchronized (this) {
                int i2 = this.j;
                if (bVar == B(i) && i != this.j) {
                    if (C() == null || (z && i < this.j)) {
                        this.j = i;
                    } else {
                        i = i2;
                    }
                    for (int i3 = this.j; i3 > i; i3--) {
                        y(A(i3));
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(int i, b<T> bVar) {
            y(H(i, bVar));
            if (i == 0) {
                this.m = bVar.b();
                this.n = bVar.getExtras();
            }
            D();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(int i, b<T> bVar) {
            E(i, bVar, bVar.isFinished());
            if (bVar == C()) {
                t(null, i == 0 && bVar.isFinished(), bVar.getExtras());
            }
            D();
        }

        private synchronized b<T> H(int i, b<T> bVar) {
            if (bVar == C()) {
                return null;
            }
            if (bVar != B(i)) {
                return bVar;
            }
            return A(i);
        }

        private void y(b<T> bVar) {
            if (bVar != null) {
                bVar.close();
            }
        }

        private void z() {
            if (this.l != null) {
                return;
            }
            synchronized (this) {
                if (this.l == null) {
                    this.l = new AtomicInteger(0);
                    int size = f.this.a.size();
                    this.k = size;
                    this.j = size;
                    this.i = new ArrayList<>(size);
                    for (int i = 0; i < size; i++) {
                        b<T> bVar = (b) ((n) f.this.a.get(i)).get();
                        this.i.add(bVar);
                        bVar.f(new C0162a(i), p1.b.d.b.a.a());
                        if (bVar.a()) {
                            break;
                        }
                    }
                }
            }
        }

        @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
        public synchronized boolean a() {
            b<T> bVarC;
            if (f.this.f2692b) {
                z();
            }
            bVarC = C();
            return bVarC != null && bVarC.a();
        }

        @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
        public boolean close() {
            if (f.this.f2692b) {
                z();
            }
            synchronized (this) {
                if (!super.close()) {
                    return false;
                }
                ArrayList<b<T>> arrayList = this.i;
                this.i = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    y(arrayList.get(i));
                }
                return true;
            }
        }

        @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
        public synchronized T e() {
            b<T> bVarC;
            if (f.this.f2692b) {
                z();
            }
            bVarC = C();
            return bVarC != null ? bVarC.e() : null;
        }
    }

    private f(List<n<b<T>>> list, boolean z) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.a = list;
        this.f2692b = z;
    }

    public static <T> f<T> c(List<n<b<T>>> list, boolean z) {
        return new f<>(list, z);
    }

    @Override // p1.b.d.c.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b<T> get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return j.a(this.a, ((f) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        j.b bVarC = j.c(this);
        bVarC.b("list", this.a);
        return bVarC.toString();
    }
}
