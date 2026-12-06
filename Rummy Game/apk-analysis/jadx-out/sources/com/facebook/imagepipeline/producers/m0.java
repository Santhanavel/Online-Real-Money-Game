package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PostprocessorProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class m0 implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.b.f f2923b;
    private final Executor c;

    /* JADX INFO: compiled from: PostprocessorProducer.java */
    private class b extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        private final q0 c;
        private final o0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.request.b f2924e;
        private boolean f;
        private com.facebook.common.references.a<com.facebook.imagepipeline.image.b> g;
        private int h;
        private boolean i;
        private boolean j;

        /* JADX INFO: compiled from: PostprocessorProducer.java */
        class a extends e {
            a(m0 m0Var) {
            }

            @Override // com.facebook.imagepipeline.producers.p0
            public void a() {
                b.this.B();
            }
        }

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.m0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PostprocessorProducer.java */
        class RunnableC0178b implements Runnable {
            RunnableC0178b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.facebook.common.references.a aVar;
                int i;
                synchronized (b.this) {
                    aVar = b.this.g;
                    i = b.this.h;
                    b.this.g = null;
                    b.this.i = false;
                }
                if (com.facebook.common.references.a.s(aVar)) {
                    try {
                        b.this.y(aVar, i);
                        com.facebook.common.references.a.g(aVar);
                    } catch (Throwable th) {
                        com.facebook.common.references.a.g(aVar);
                        throw th;
                    }
                }
                b.this.w();
            }
        }

        public b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, q0 q0Var, com.facebook.imagepipeline.request.b bVar, o0 o0Var) {
            super(lVar);
            this.g = null;
            this.h = 0;
            this.i = false;
            this.j = false;
            this.c = q0Var;
            this.f2924e = bVar;
            this.d = o0Var;
            o0Var.f(new a(m0.this));
        }

        private synchronized boolean A() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B() {
            if (x()) {
                o().a();
            }
        }

        private void C(Throwable th) {
            if (x()) {
                o().onFailure(th);
            }
        }

        private void D(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            boolean zD = com.facebook.imagepipeline.producers.b.d(i);
            if ((zD || A()) && !(zD && x())) {
                return;
            }
            o().c(aVar, i);
        }

        private com.facebook.common.references.a<com.facebook.imagepipeline.image.b> F(com.facebook.imagepipeline.image.b bVar) {
            com.facebook.imagepipeline.image.c cVar = (com.facebook.imagepipeline.image.c) bVar;
            com.facebook.common.references.a<Bitmap> aVarProcess = this.f2924e.process(cVar.p(), m0.this.f2923b);
            try {
                com.facebook.imagepipeline.image.c cVar2 = new com.facebook.imagepipeline.image.c(aVarProcess, bVar.c(), cVar.z(), cVar.y());
                cVar2.m(cVar.getExtras());
                return com.facebook.common.references.a.x(cVar2);
            } finally {
                com.facebook.common.references.a.g(aVarProcess);
            }
        }

        private synchronized boolean G() {
            if (this.f || !this.i || this.j || !com.facebook.common.references.a.s(this.g)) {
                return false;
            }
            this.j = true;
            return true;
        }

        private boolean H(com.facebook.imagepipeline.image.b bVar) {
            return bVar instanceof com.facebook.imagepipeline.image.c;
        }

        private void I() {
            m0.this.c.execute(new RunnableC0178b());
        }

        private void J(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            synchronized (this) {
                if (this.f) {
                    return;
                }
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar2 = this.g;
                this.g = com.facebook.common.references.a.f(aVar);
                this.h = i;
                this.i = true;
                boolean zG = G();
                com.facebook.common.references.a.g(aVar2);
                if (zG) {
                    I();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w() {
            boolean zG;
            synchronized (this) {
                this.j = false;
                zG = G();
            }
            if (zG) {
                I();
            }
        }

        private boolean x() {
            synchronized (this) {
                if (this.f) {
                    return false;
                }
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar = this.g;
                this.g = null;
                this.f = true;
                com.facebook.common.references.a.g(aVar);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            p1.b.d.c.k.b(Boolean.valueOf(com.facebook.common.references.a.s(aVar)));
            if (!H(aVar.l())) {
                D(aVar, i);
                return;
            }
            this.c.e(this.d, "PostprocessorProducer");
            try {
                try {
                    com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarF = F(aVar.l());
                    this.c.j(this.d, "PostprocessorProducer", z(this.c, this.d, this.f2924e));
                    D(aVarF, i);
                    com.facebook.common.references.a.g(aVarF);
                } catch (Exception e2) {
                    this.c.k(this.d, "PostprocessorProducer", e2, z(this.c, this.d, this.f2924e));
                    C(e2);
                    com.facebook.common.references.a.g(null);
                }
            } catch (Throwable th) {
                com.facebook.common.references.a.g(null);
                throw th;
            }
        }

        private Map<String, String> z(q0 q0Var, o0 o0Var, com.facebook.imagepipeline.request.b bVar) {
            if (q0Var.g(o0Var, "PostprocessorProducer")) {
                return p1.b.d.c.g.of("Postprocessor", bVar.getName());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            if (com.facebook.common.references.a.s(aVar)) {
                J(aVar, i);
            } else if (com.facebook.imagepipeline.producers.b.d(i)) {
                D(null, i);
            }
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void f() {
            B();
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void g(Throwable th) {
            C(th);
        }
    }

    /* JADX INFO: compiled from: PostprocessorProducer.java */
    class c extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> implements com.facebook.imagepipeline.request.d {
        private boolean c;
        private com.facebook.common.references.a<com.facebook.imagepipeline.image.b> d;

        /* JADX INFO: compiled from: PostprocessorProducer.java */
        class a extends e {
            a(m0 m0Var) {
            }

            @Override // com.facebook.imagepipeline.producers.p0
            public void a() {
                if (c.this.q()) {
                    c.this.o().a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean q() {
            synchronized (this) {
                if (this.c) {
                    return false;
                }
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar = this.d;
                this.d = null;
                this.c = true;
                com.facebook.common.references.a.g(aVar);
                return true;
            }
        }

        private void s(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
            synchronized (this) {
                if (this.c) {
                    return;
                }
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar2 = this.d;
                this.d = com.facebook.common.references.a.f(aVar);
                com.facebook.common.references.a.g(aVar2);
            }
        }

        private void t() {
            synchronized (this) {
                if (this.c) {
                    return;
                }
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarF = com.facebook.common.references.a.f(this.d);
                try {
                    o().c(aVarF, 0);
                } finally {
                    com.facebook.common.references.a.g(aVarF);
                }
            }
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void f() {
            if (q()) {
                o().a();
            }
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void g(Throwable th) {
            if (q()) {
                o().onFailure(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            if (com.facebook.imagepipeline.producers.b.e(i)) {
                return;
            }
            s(aVar);
            t();
        }

        private c(m0 m0Var, b bVar, com.facebook.imagepipeline.request.c cVar, o0 o0Var) {
            super(bVar);
            this.c = false;
            this.d = null;
            cVar.a(this);
            o0Var.f(new a(m0Var));
        }
    }

    /* JADX INFO: compiled from: PostprocessorProducer.java */
    class d extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            if (com.facebook.imagepipeline.producers.b.e(i)) {
                return;
            }
            o().c(aVar, i);
        }

        private d(m0 m0Var, b bVar) {
            super(bVar);
        }
    }

    public m0(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var, com.facebook.imagepipeline.b.f fVar, Executor executor) {
        p1.b.d.c.k.g(n0Var);
        this.a = n0Var;
        this.f2923b = fVar;
        p1.b.d.c.k.g(executor);
        this.c = executor;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        q0 q0VarO = o0Var.o();
        com.facebook.imagepipeline.request.b bVarH = o0Var.e().h();
        b bVar = new b(lVar, q0VarO, bVarH, o0Var);
        this.a.b(bVarH instanceof com.facebook.imagepipeline.request.c ? new c(bVar, (com.facebook.imagepipeline.request.c) bVarH, o0Var) : new d(bVar), o0Var);
    }
}
