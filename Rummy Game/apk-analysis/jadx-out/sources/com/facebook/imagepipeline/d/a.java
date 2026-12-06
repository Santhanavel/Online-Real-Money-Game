package com.facebook.imagepipeline.d;

import com.facebook.datasource.AbstractDataSource;
import com.facebook.imagepipeline.producers.l;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.u0;
import java.util.Map;
import p1.b.d.c.k;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: AbstractProducerToDataSourceAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> extends AbstractDataSource<T> {
    private final u0 i;
    private final com.facebook.imagepipeline.h.d j;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractProducerToDataSourceAdapter.java */
    class C0173a extends com.facebook.imagepipeline.producers.b<T> {
        C0173a() {
        }

        @Override // com.facebook.imagepipeline.producers.b
        protected void f() {
            a.this.C();
        }

        @Override // com.facebook.imagepipeline.producers.b
        protected void g(Throwable th) {
            a.this.D(th);
        }

        @Override // com.facebook.imagepipeline.producers.b
        protected void h(T t2, int i) {
            a aVar = a.this;
            aVar.E(t2, i, aVar.i);
        }

        @Override // com.facebook.imagepipeline.producers.b
        protected void i(float f) {
            a.this.r(f);
        }
    }

    protected a(n0<T> n0Var, u0 u0Var, com.facebook.imagepipeline.h.d dVar) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractProducerToDataSourceAdapter()");
        }
        this.i = u0Var;
        this.j = dVar;
        F();
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
        }
        this.j.b(this.i);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractProducerToDataSourceAdapter()->produceResult");
        }
        n0Var.b(A(), u0Var);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    private l<T> A() {
        return new C0173a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void C() {
        k.i(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Throwable th) {
        if (super.p(th, B(this.i))) {
            this.j.h(this.i, th);
        }
    }

    private void F() {
        n(this.i.getExtras());
    }

    protected Map<String, Object> B(o0 o0Var) {
        return o0Var.getExtras();
    }

    protected void E(T t2, int i, o0 o0Var) {
        boolean zD = com.facebook.imagepipeline.producers.b.d(i);
        if (super.t(t2, zD, B(o0Var)) && zD) {
            this.j.f(this.i);
        }
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.isFinished()) {
            return true;
        }
        this.j.i(this.i);
        this.i.v();
        return true;
    }
}
