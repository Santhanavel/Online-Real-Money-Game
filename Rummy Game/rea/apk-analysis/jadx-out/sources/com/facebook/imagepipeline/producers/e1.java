package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.util.TriState;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WebpTranscodeProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class e1 implements n0<com.facebook.imagepipeline.image.d> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.memory.g f2898b;
    private final n0<com.facebook.imagepipeline.image.d> c;

    /* JADX INFO: compiled from: WebpTranscodeProducer.java */
    class a extends v0<com.facebook.imagepipeline.image.d> {
        final /* synthetic */ com.facebook.imagepipeline.image.d f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, q0 q0Var, o0 o0Var, String str, com.facebook.imagepipeline.image.d dVar) {
            super(lVar, q0Var, o0Var, str);
            this.f = dVar;
        }

        @Override // com.facebook.imagepipeline.producers.v0, p1.b.d.b.e
        protected void d() {
            com.facebook.imagepipeline.image.d.c(this.f);
            super.d();
        }

        @Override // com.facebook.imagepipeline.producers.v0, p1.b.d.b.e
        protected void e(Exception exc) {
            com.facebook.imagepipeline.image.d.c(this.f);
            super.e(exc);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p1.b.d.b.e
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.imagepipeline.image.d dVar) {
            com.facebook.imagepipeline.image.d.c(dVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p1.b.d.b.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public com.facebook.imagepipeline.image.d c() throws Exception {
            com.facebook.common.memory.i iVarA = e1.this.f2898b.a();
            try {
                e1.g(this.f, iVarA);
                com.facebook.common.references.a aVarX = com.facebook.common.references.a.x(iVarA.a());
                try {
                    com.facebook.imagepipeline.image.d dVar = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
                    dVar.f(this.f);
                    com.facebook.common.references.a.g(aVarX);
                    iVarA.close();
                    return dVar;
                } catch (Throwable th) {
                    com.facebook.common.references.a.g(aVarX);
                    throw th;
                }
            } catch (Throwable th2) {
                iVarA.close();
                throw th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.v0, p1.b.d.b.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void f(com.facebook.imagepipeline.image.d dVar) {
            com.facebook.imagepipeline.image.d.c(this.f);
            super.f(dVar);
        }
    }

    /* JADX INFO: compiled from: WebpTranscodeProducer.java */
    private class b extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final o0 c;
        private TriState d;

        public b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
            super(lVar);
            this.c = o0Var;
            this.d = TriState.UNSET;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            if (this.d == TriState.UNSET && dVar != null) {
                this.d = e1.h(dVar);
            }
            if (this.d == TriState.NO) {
                o().c(dVar, i);
                return;
            }
            if (com.facebook.imagepipeline.producers.b.d(i)) {
                if (this.d != TriState.YES || dVar == null) {
                    o().c(dVar, i);
                } else {
                    e1.this.i(dVar, o(), this.c);
                }
            }
        }
    }

    public e1(Executor executor, com.facebook.common.memory.g gVar, n0<com.facebook.imagepipeline.image.d> n0Var) {
        p1.b.d.c.k.g(executor);
        this.a = executor;
        p1.b.d.c.k.g(gVar);
        this.f2898b = gVar;
        p1.b.d.c.k.g(n0Var);
        this.c = n0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(com.facebook.imagepipeline.image.d dVar, com.facebook.common.memory.i iVar) throws Exception {
        InputStream inputStreamY = dVar.y();
        p1.b.d.c.k.g(inputStreamY);
        InputStream inputStream = inputStreamY;
        p1.b.h.c cVarC = p1.b.h.d.c(inputStream);
        if (cVarC == p1.b.h.b.f || cVarC == p1.b.h.b.h) {
            com.facebook.imagepipeline.nativecode.f.a().a(inputStream, iVar, 80);
            dVar.y0(p1.b.h.b.a);
        } else {
            if (cVarC != p1.b.h.b.g && cVarC != p1.b.h.b.i) {
                throw new IllegalArgumentException("Wrong image format");
            }
            com.facebook.imagepipeline.nativecode.f.a().b(inputStream, iVar);
            dVar.y0(p1.b.h.b.f6939b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TriState h(com.facebook.imagepipeline.image.d dVar) {
        p1.b.d.c.k.g(dVar);
        InputStream inputStreamY = dVar.y();
        p1.b.d.c.k.g(inputStreamY);
        p1.b.h.c cVarC = p1.b.h.d.c(inputStreamY);
        if (!p1.b.h.b.a(cVarC)) {
            return cVarC == p1.b.h.c.f6941b ? TriState.UNSET : TriState.NO;
        }
        com.facebook.imagepipeline.nativecode.e eVarA = com.facebook.imagepipeline.nativecode.f.a();
        return eVarA == null ? TriState.NO : TriState.valueOf(!eVarA.c(cVarC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(com.facebook.imagepipeline.image.d dVar, l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        p1.b.d.c.k.g(dVar);
        this.a.execute(new a(lVar, o0Var.o(), o0Var, "WebpTranscodeProducer", com.facebook.imagepipeline.image.d.b(dVar)));
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        this.c.b(new b(lVar, o0Var), o0Var);
    }
}
