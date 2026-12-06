package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.image.EncodedImageOrigin;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: NetworkFetchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class i0 implements n0<com.facebook.imagepipeline.image.d> {
    protected final com.facebook.common.memory.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.memory.a f2910b;
    private final j0 c;

    /* JADX INFO: compiled from: NetworkFetchProducer.java */
    class a implements j0.a {
        final /* synthetic */ w a;

        a(w wVar) {
            this.a = wVar;
        }

        @Override // com.facebook.imagepipeline.producers.j0.a
        public void a() {
            i0.this.k(this.a);
        }

        @Override // com.facebook.imagepipeline.producers.j0.a
        public void b(InputStream inputStream, int i) throws Throwable {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("NetworkFetcher->onResponse");
            }
            i0.this.m(this.a, inputStream, i);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }

        @Override // com.facebook.imagepipeline.producers.j0.a
        public void onFailure(Throwable th) {
            i0.this.l(this.a, th);
        }
    }

    public i0(com.facebook.common.memory.g gVar, com.facebook.common.memory.a aVar, j0 j0Var) {
        this.a = gVar;
        this.f2910b = aVar;
        this.c = j0Var;
    }

    protected static float e(int i, int i2) {
        return i2 > 0 ? i / i2 : 1.0f - ((float) Math.exp(((double) (-i)) / 50000.0d));
    }

    private Map<String, String> f(w wVar, int i) {
        if (wVar.d().g(wVar.b(), "NetworkFetchProducer")) {
            return this.c.c(wVar, i);
        }
        return null;
    }

    protected static void j(com.facebook.common.memory.i iVar, int i, com.facebook.imagepipeline.common.a aVar, l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) throws Throwable {
        com.facebook.common.references.a aVarX = com.facebook.common.references.a.x(iVar.a());
        com.facebook.imagepipeline.image.d dVar = null;
        try {
            com.facebook.imagepipeline.image.d dVar2 = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
            try {
                dVar2.m0(aVar);
                dVar2.Y();
                o0Var.h(EncodedImageOrigin.NETWORK);
                lVar.c(dVar2, i);
                com.facebook.imagepipeline.image.d.c(dVar2);
                com.facebook.common.references.a.g(aVarX);
            } catch (Throwable th) {
                th = th;
                dVar = dVar2;
                com.facebook.imagepipeline.image.d.c(dVar);
                com.facebook.common.references.a.g(aVarX);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(w wVar) {
        wVar.d().d(wVar.b(), "NetworkFetchProducer", null);
        wVar.a().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(w wVar, Throwable th) {
        wVar.d().k(wVar.b(), "NetworkFetchProducer", th, null);
        wVar.d().c(wVar.b(), "NetworkFetchProducer", false);
        wVar.b().n(PaymentConstants.SubCategory.ApiCall.NETWORK);
        wVar.a().onFailure(th);
    }

    private boolean n(w wVar) {
        if (wVar.b().p()) {
            return this.c.b(wVar);
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        o0Var.o().e(o0Var, "NetworkFetchProducer");
        w wVarE = this.c.e(lVar, o0Var);
        this.c.d(wVarE, new a(wVarE));
    }

    protected long g() {
        return SystemClock.uptimeMillis();
    }

    protected void h(com.facebook.common.memory.i iVar, w wVar) throws Throwable {
        Map<String, String> mapF = f(wVar, iVar.size());
        q0 q0VarD = wVar.d();
        q0VarD.j(wVar.b(), "NetworkFetchProducer", mapF);
        q0VarD.c(wVar.b(), "NetworkFetchProducer", true);
        wVar.b().n(PaymentConstants.SubCategory.ApiCall.NETWORK);
        j(iVar, wVar.e() | 1, wVar.f(), wVar.a(), wVar.b());
    }

    protected void i(com.facebook.common.memory.i iVar, w wVar) throws Throwable {
        long jG = g();
        if (!n(wVar) || jG - wVar.c() < 100) {
            return;
        }
        wVar.h(jG);
        wVar.d().a(wVar.b(), "NetworkFetchProducer", "intermediate_result");
        j(iVar, wVar.e(), wVar.f(), wVar.a(), wVar.b());
    }

    protected void m(w wVar, InputStream inputStream, int i) throws Throwable {
        com.facebook.common.memory.i iVarE = i > 0 ? this.a.e(i) : this.a.a();
        byte[] bArr = this.f2910b.get(16384);
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    this.c.a(wVar, iVarE.size());
                    h(iVarE, wVar);
                    this.f2910b.a(bArr);
                    iVarE.close();
                    return;
                }
                if (i2 > 0) {
                    iVarE.write(bArr, 0, i2);
                    i(iVarE, wVar);
                    wVar.a().b(e(iVarE.size(), i));
                }
            } catch (Throwable th) {
                this.f2910b.a(bArr);
                iVarE.close();
                throw th;
            }
        }
    }
}
