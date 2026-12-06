package com.facebook.datasource;

import java.util.List;
import p1.b.d.c.j;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: compiled from: FirstAvailableDataSourceSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class e<T> implements n<com.facebook.datasource.b<T>> {
    private final List<n<com.facebook.datasource.b<T>>> a;

    /* JADX INFO: compiled from: FirstAvailableDataSourceSupplier.java */
    private class b extends AbstractDataSource<T> {
        private int i = 0;
        private com.facebook.datasource.b<T> j = null;
        private com.facebook.datasource.b<T> k = null;

        /* JADX INFO: compiled from: FirstAvailableDataSourceSupplier.java */
        private class a implements d<T> {
            private a() {
            }

            @Override // com.facebook.datasource.d
            public void a(com.facebook.datasource.b<T> bVar) {
            }

            @Override // com.facebook.datasource.d
            public void b(com.facebook.datasource.b<T> bVar) {
                b.this.D(bVar);
            }

            @Override // com.facebook.datasource.d
            public void c(com.facebook.datasource.b<T> bVar) {
                if (bVar.a()) {
                    b.this.E(bVar);
                } else if (bVar.isFinished()) {
                    b.this.D(bVar);
                }
            }

            @Override // com.facebook.datasource.d
            public void d(com.facebook.datasource.b<T> bVar) {
                b.this.r(Math.max(b.this.c(), bVar.c()));
            }
        }

        public b() {
            if (G()) {
                return;
            }
            o(new RuntimeException("No data source supplier or supplier returned null."));
        }

        private synchronized com.facebook.datasource.b<T> A() {
            return this.k;
        }

        private synchronized n<com.facebook.datasource.b<T>> B() {
            if (j() || this.i >= e.this.a.size()) {
                return null;
            }
            List list = e.this.a;
            int i = this.i;
            this.i = i + 1;
            return (n) list.get(i);
        }

        private void C(com.facebook.datasource.b<T> bVar, boolean z) {
            com.facebook.datasource.b<T> bVar2;
            synchronized (this) {
                if (bVar == this.j && bVar != this.k) {
                    if (this.k == null || z) {
                        com.facebook.datasource.b<T> bVar3 = this.k;
                        this.k = bVar;
                        bVar2 = bVar3;
                    } else {
                        bVar2 = null;
                    }
                    z(bVar2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D(com.facebook.datasource.b<T> bVar) {
            if (y(bVar)) {
                if (bVar != A()) {
                    z(bVar);
                }
                if (G()) {
                    return;
                }
                p(bVar.b(), bVar.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(com.facebook.datasource.b<T> bVar) {
            C(bVar, bVar.isFinished());
            if (bVar == A()) {
                t(null, bVar.isFinished(), bVar.getExtras());
            }
        }

        private synchronized boolean F(com.facebook.datasource.b<T> bVar) {
            if (j()) {
                return false;
            }
            this.j = bVar;
            return true;
        }

        private boolean G() {
            n<com.facebook.datasource.b<T>> nVarB = B();
            com.facebook.datasource.b<T> bVar = nVarB != null ? nVarB.get() : null;
            if (!F(bVar) || bVar == null) {
                z(bVar);
                return false;
            }
            bVar.f(new a(), p1.b.d.b.a.a());
            return true;
        }

        private synchronized boolean y(com.facebook.datasource.b<T> bVar) {
            if (!j() && bVar == this.j) {
                this.j = null;
                return true;
            }
            return false;
        }

        private void z(com.facebook.datasource.b<T> bVar) {
            if (bVar != null) {
                bVar.close();
            }
        }

        @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
        public synchronized boolean a() {
            com.facebook.datasource.b<T> bVarA;
            bVarA = A();
            return bVarA != null && bVarA.a();
        }

        @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
        public boolean close() {
            synchronized (this) {
                if (!super.close()) {
                    return false;
                }
                com.facebook.datasource.b<T> bVar = this.j;
                this.j = null;
                com.facebook.datasource.b<T> bVar2 = this.k;
                this.k = null;
                z(bVar2);
                z(bVar);
                return true;
            }
        }

        @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
        public synchronized T e() {
            com.facebook.datasource.b<T> bVarA;
            bVarA = A();
            return bVarA != null ? bVarA.e() : null;
        }
    }

    private e(List<n<com.facebook.datasource.b<T>>> list) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.a = list;
    }

    public static <T> e<T> b(List<n<com.facebook.datasource.b<T>>> list) {
        return new e<>(list);
    }

    @Override // p1.b.d.c.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.facebook.datasource.b<T> get() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return j.a(this.a, ((e) obj).a);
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
