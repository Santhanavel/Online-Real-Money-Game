package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: ThreadHandoffProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class x0<T> implements n0<T> {
    private final n0<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0 f2954b;

    /* JADX INFO: compiled from: ThreadHandoffProducer.java */
    class a extends v0<T> {
        final /* synthetic */ q0 f;
        final /* synthetic */ o0 g;
        final /* synthetic */ l h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, q0 q0Var, o0 o0Var, String str, q0 q0Var2, o0 o0Var2, l lVar2) {
            super(lVar, q0Var, o0Var, str);
            this.f = q0Var2;
            this.g = o0Var2;
            this.h = lVar2;
        }

        @Override // p1.b.d.b.e
        protected void b(T t2) {
        }

        @Override // p1.b.d.b.e
        protected T c() throws Exception {
            return null;
        }

        @Override // com.facebook.imagepipeline.producers.v0, p1.b.d.b.e
        protected void f(T t2) {
            this.f.j(this.g, "BackgroundThreadHandoffProducer", null);
            x0.this.a.b(this.h, this.g);
        }
    }

    /* JADX INFO: compiled from: ThreadHandoffProducer.java */
    class b extends e {
        final /* synthetic */ v0 a;

        b(v0 v0Var) {
            this.a = v0Var;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            this.a.a();
            x0.this.f2954b.a(this.a);
        }
    }

    public x0(n0<T> n0Var, y0 y0Var) {
        p1.b.d.c.k.g(n0Var);
        this.a = n0Var;
        this.f2954b = y0Var;
    }

    private static String e(o0 o0Var) {
        if (!com.facebook.imagepipeline.g.a.b()) {
            return null;
        }
        return "ThreadHandoffProducer_produceResults_" + o0Var.a();
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<T> lVar, o0 o0Var) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ThreadHandoffProducer#produceResults");
            }
            q0 q0VarO = o0Var.o();
            a aVar = new a(lVar, q0VarO, o0Var, "BackgroundThreadHandoffProducer", q0VarO, o0Var, lVar);
            o0Var.f(new b(aVar));
            this.f2954b.b(com.facebook.imagepipeline.g.a.a(aVar, e(o0Var)));
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }
}
