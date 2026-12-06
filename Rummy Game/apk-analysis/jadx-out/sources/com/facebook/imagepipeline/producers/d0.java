package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalFetchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements n0<com.facebook.imagepipeline.image.d> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.memory.g f2897b;

    /* JADX INFO: compiled from: LocalFetchProducer.java */
    class a extends v0<com.facebook.imagepipeline.image.d> {
        final /* synthetic */ ImageRequest f;
        final /* synthetic */ q0 g;
        final /* synthetic */ o0 h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, q0 q0Var, o0 o0Var, String str, ImageRequest imageRequest, q0 q0Var2, o0 o0Var2) {
            super(lVar, q0Var, o0Var, str);
            this.f = imageRequest;
            this.g = q0Var2;
            this.h = o0Var2;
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
            com.facebook.imagepipeline.image.d dVarD = d0.this.d(this.f);
            if (dVarD == null) {
                this.g.c(this.h, d0.this.f(), false);
                this.h.n("local");
                return null;
            }
            dVarD.Y();
            this.g.c(this.h, d0.this.f(), true);
            this.h.n("local");
            return dVarD;
        }
    }

    /* JADX INFO: compiled from: LocalFetchProducer.java */
    class b extends e {
        final /* synthetic */ v0 a;

        b(d0 d0Var, v0 v0Var) {
            this.a = v0Var;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            this.a.a();
        }
    }

    protected d0(Executor executor, com.facebook.common.memory.g gVar) {
        this.a = executor;
        this.f2897b = gVar;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        q0 q0VarO = o0Var.o();
        ImageRequest imageRequestE = o0Var.e();
        o0Var.i("local", "fetch");
        a aVar = new a(lVar, q0VarO, o0Var, f(), imageRequestE, q0VarO, o0Var);
        o0Var.f(new b(this, aVar));
        this.a.execute(aVar);
    }

    protected com.facebook.imagepipeline.image.d c(InputStream inputStream, int i) throws IOException {
        com.facebook.common.references.a aVarX = null;
        try {
            aVarX = i <= 0 ? com.facebook.common.references.a.x(this.f2897b.c(inputStream)) : com.facebook.common.references.a.x(this.f2897b.d(inputStream, i));
            com.facebook.imagepipeline.image.d dVar = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
            p1.b.d.c.b.b(inputStream);
            com.facebook.common.references.a.g(aVarX);
            return dVar;
        } catch (Throwable th) {
            p1.b.d.c.b.b(inputStream);
            com.facebook.common.references.a.g(aVarX);
            throw th;
        }
    }

    protected abstract com.facebook.imagepipeline.image.d d(ImageRequest imageRequest) throws IOException;

    protected com.facebook.imagepipeline.image.d e(InputStream inputStream, int i) throws IOException {
        return c(inputStream, i);
    }

    protected abstract String f();
}
