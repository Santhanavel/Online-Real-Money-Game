package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: PartialDiskCacheProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class k0 implements n0<com.facebook.imagepipeline.image.d> {
    private final com.facebook.imagepipeline.cache.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.f f2916b;
    private final com.facebook.common.memory.g c;
    private final com.facebook.common.memory.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n0<com.facebook.imagepipeline.image.d> f2917e;

    /* JADX INFO: compiled from: PartialDiskCacheProducer.java */
    class a implements bolts.d<com.facebook.imagepipeline.image.d, Void> {
        final /* synthetic */ q0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f2918b;
        final /* synthetic */ l c;
        final /* synthetic */ com.facebook.cache.common.b d;

        a(q0 q0Var, o0 o0Var, l lVar, com.facebook.cache.common.b bVar) {
            this.a = q0Var;
            this.f2918b = o0Var;
            this.c = lVar;
            this.d = bVar;
        }

        @Override // bolts.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(bolts.e<com.facebook.imagepipeline.image.d> eVar) throws Exception {
            if (k0.g(eVar)) {
                this.a.d(this.f2918b, "PartialDiskCacheProducer", null);
                this.c.a();
            } else if (eVar.n()) {
                this.a.k(this.f2918b, "PartialDiskCacheProducer", eVar.i(), null);
                k0.this.i(this.c, this.f2918b, this.d, null);
            } else {
                com.facebook.imagepipeline.image.d dVarJ = eVar.j();
                if (dVarJ != null) {
                    q0 q0Var = this.a;
                    o0 o0Var = this.f2918b;
                    q0Var.j(o0Var, "PartialDiskCacheProducer", k0.f(q0Var, o0Var, true, dVarJ.F()));
                    com.facebook.imagepipeline.common.a aVarE = com.facebook.imagepipeline.common.a.e(dVarJ.F() - 1);
                    dVarJ.m0(aVarE);
                    int iF = dVarJ.F();
                    ImageRequest imageRequestE = this.f2918b.e();
                    if (aVarE.a(imageRequestE.b())) {
                        this.f2918b.i("disk", "partial");
                        this.a.c(this.f2918b, "PartialDiskCacheProducer", true);
                        this.c.c(dVarJ, 9);
                    } else {
                        this.c.c(dVarJ, 8);
                        ImageRequestBuilder imageRequestBuilderB = ImageRequestBuilder.b(imageRequestE);
                        imageRequestBuilderB.u(com.facebook.imagepipeline.common.a.b(iF - 1));
                        k0.this.i(this.c, new u0(imageRequestBuilderB.a(), this.f2918b), this.d, dVarJ);
                    }
                } else {
                    q0 q0Var2 = this.a;
                    o0 o0Var2 = this.f2918b;
                    q0Var2.j(o0Var2, "PartialDiskCacheProducer", k0.f(q0Var2, o0Var2, false, 0));
                    k0.this.i(this.c, this.f2918b, this.d, dVarJ);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PartialDiskCacheProducer.java */
    class b extends e {
        final /* synthetic */ AtomicBoolean a;

        b(k0 k0Var, AtomicBoolean atomicBoolean) {
            this.a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            this.a.set(true);
        }
    }

    /* JADX INFO: compiled from: PartialDiskCacheProducer.java */
    private static class c extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final com.facebook.imagepipeline.cache.e c;
        private final com.facebook.cache.common.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.common.memory.g f2920e;
        private final com.facebook.common.memory.a f;
        private final com.facebook.imagepipeline.image.d g;

        /* synthetic */ c(l lVar, com.facebook.imagepipeline.cache.e eVar, com.facebook.cache.common.b bVar, com.facebook.common.memory.g gVar, com.facebook.common.memory.a aVar, com.facebook.imagepipeline.image.d dVar, a aVar2) {
            this(lVar, eVar, bVar, gVar, aVar, dVar);
        }

        private void p(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
            byte[] bArr = this.f.get(16384);
            int i2 = i;
            while (i2 > 0) {
                try {
                    int i3 = inputStream.read(bArr, 0, Math.min(16384, i2));
                    if (i3 < 0) {
                        break;
                    } else if (i3 > 0) {
                        outputStream.write(bArr, 0, i3);
                        i2 -= i3;
                    }
                } catch (Throwable th) {
                    this.f.a(bArr);
                    throw th;
                }
            }
            this.f.a(bArr);
            if (i2 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }

        private com.facebook.common.memory.i q(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.image.d dVar2) throws IOException {
            com.facebook.imagepipeline.common.a aVarL = dVar2.l();
            p1.b.d.c.k.g(aVarL);
            int i = aVarL.a;
            com.facebook.common.memory.i iVarE = this.f2920e.e(dVar2.F() + i);
            p(dVar.z(), iVarE, i);
            p(dVar2.z(), iVarE, dVar2.F());
            return iVarE;
        }

        private void s(com.facebook.common.memory.i iVar) throws Throwable {
            com.facebook.imagepipeline.image.d dVar;
            Throwable th;
            com.facebook.common.references.a aVarX = com.facebook.common.references.a.x(iVar.a());
            try {
                dVar = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
                try {
                    dVar.Y();
                    o().c(dVar, 1);
                    com.facebook.imagepipeline.image.d.c(dVar);
                    com.facebook.common.references.a.g(aVarX);
                } catch (Throwable th2) {
                    th = th2;
                    com.facebook.imagepipeline.image.d.c(dVar);
                    com.facebook.common.references.a.g(aVarX);
                    throw th;
                }
            } catch (Throwable th3) {
                dVar = null;
                th = th3;
            }
        }

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            if (com.facebook.imagepipeline.producers.b.e(i)) {
                return;
            }
            if (this.g == null || dVar == null || dVar.l() == null) {
                if (!com.facebook.imagepipeline.producers.b.m(i, 8) || !com.facebook.imagepipeline.producers.b.d(i) || dVar == null || dVar.x() == p1.b.h.c.f6941b) {
                    o().c(dVar, i);
                    return;
                } else {
                    this.c.p(this.d, dVar);
                    o().c(dVar, i);
                    return;
                }
            }
            try {
                try {
                    s(q(this.g, dVar));
                } catch (IOException e2) {
                    p1.b.d.d.a.j("PartialDiskCacheProducer", "Error while merging image data", e2);
                    o().onFailure(e2);
                }
                dVar.close();
                this.g.close();
                this.c.r(this.d);
            } catch (Throwable th) {
                dVar.close();
                this.g.close();
                throw th;
            }
        }

        private c(l<com.facebook.imagepipeline.image.d> lVar, com.facebook.imagepipeline.cache.e eVar, com.facebook.cache.common.b bVar, com.facebook.common.memory.g gVar, com.facebook.common.memory.a aVar, com.facebook.imagepipeline.image.d dVar) {
            super(lVar);
            this.c = eVar;
            this.d = bVar;
            this.f2920e = gVar;
            this.f = aVar;
            this.g = dVar;
        }
    }

    public k0(com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.f fVar, com.facebook.common.memory.g gVar, com.facebook.common.memory.a aVar, n0<com.facebook.imagepipeline.image.d> n0Var) {
        this.a = eVar;
        this.f2916b = fVar;
        this.c = gVar;
        this.d = aVar;
        this.f2917e = n0Var;
    }

    private static Uri e(ImageRequest imageRequest) {
        return imageRequest.r().buildUpon().appendQueryParameter("fresco_partial", "true").build();
    }

    static Map<String, String> f(q0 q0Var, o0 o0Var, boolean z, int i) {
        if (q0Var.g(o0Var, "PartialDiskCacheProducer")) {
            return z ? p1.b.d.c.g.of("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : p1.b.d.c.g.of("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(bolts.e<?> eVar) {
        return eVar.l() || (eVar.n() && (eVar.i() instanceof CancellationException));
    }

    private bolts.d<com.facebook.imagepipeline.image.d, Void> h(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var, com.facebook.cache.common.b bVar) {
        return new a(o0Var.o(), o0Var, lVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var, com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
        this.f2917e.b(new c(lVar, this.a, bVar, this.c, this.d, dVar, null), o0Var);
    }

    private void j(AtomicBoolean atomicBoolean, o0 o0Var) {
        o0Var.f(new b(this, atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        ImageRequest imageRequestE = o0Var.e();
        if (!imageRequestE.u()) {
            this.f2917e.b(lVar, o0Var);
            return;
        }
        o0Var.o().e(o0Var, "PartialDiskCacheProducer");
        com.facebook.cache.common.b bVarB = this.f2916b.b(imageRequestE, e(imageRequestE), o0Var.b());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.a.n(bVarB, atomicBoolean).e(h(lVar, o0Var, bVarB));
        j(atomicBoolean, o0Var);
    }
}
