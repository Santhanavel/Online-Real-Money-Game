package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: DiskCacheReadProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements n0<com.facebook.imagepipeline.image.d> {
    private final com.facebook.imagepipeline.cache.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.e f2933b;
    private final com.facebook.imagepipeline.cache.f c;
    private final n0<com.facebook.imagepipeline.image.d> d;

    /* JADX INFO: compiled from: DiskCacheReadProducer.java */
    class a implements bolts.d<com.facebook.imagepipeline.image.d, Void> {
        final /* synthetic */ q0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f2934b;
        final /* synthetic */ l c;

        a(q0 q0Var, o0 o0Var, l lVar) {
            this.a = q0Var;
            this.f2934b = o0Var;
            this.c = lVar;
        }

        @Override // bolts.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(bolts.e<com.facebook.imagepipeline.image.d> eVar) throws Exception {
            if (q.f(eVar)) {
                this.a.d(this.f2934b, "DiskCacheProducer", null);
                this.c.a();
            } else if (eVar.n()) {
                this.a.k(this.f2934b, "DiskCacheProducer", eVar.i(), null);
                q.this.d.b(this.c, this.f2934b);
            } else {
                com.facebook.imagepipeline.image.d dVarJ = eVar.j();
                if (dVarJ != null) {
                    q0 q0Var = this.a;
                    o0 o0Var = this.f2934b;
                    q0Var.j(o0Var, "DiskCacheProducer", q.e(q0Var, o0Var, true, dVarJ.F()));
                    this.a.c(this.f2934b, "DiskCacheProducer", true);
                    this.f2934b.n("disk");
                    this.c.b(1.0f);
                    this.c.c(dVarJ, 1);
                    dVarJ.close();
                } else {
                    q0 q0Var2 = this.a;
                    o0 o0Var2 = this.f2934b;
                    q0Var2.j(o0Var2, "DiskCacheProducer", q.e(q0Var2, o0Var2, false, 0));
                    q.this.d.b(this.c, this.f2934b);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: DiskCacheReadProducer.java */
    class b extends e {
        final /* synthetic */ AtomicBoolean a;

        b(q qVar, AtomicBoolean atomicBoolean) {
            this.a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            this.a.set(true);
        }
    }

    public q(com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, n0<com.facebook.imagepipeline.image.d> n0Var) {
        this.a = eVar;
        this.f2933b = eVar2;
        this.c = fVar;
        this.d = n0Var;
    }

    static Map<String, String> e(q0 q0Var, o0 o0Var, boolean z, int i) {
        if (q0Var.g(o0Var, "DiskCacheProducer")) {
            return z ? p1.b.d.c.g.of("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : p1.b.d.c.g.of("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(bolts.e<?> eVar) {
        return eVar.l() || (eVar.n() && (eVar.i() instanceof CancellationException));
    }

    private void g(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        if (o0Var.q().getValue() < ImageRequest.RequestLevel.DISK_CACHE.getValue()) {
            this.d.b(lVar, o0Var);
        } else {
            o0Var.i("disk", "nil-result_read");
            lVar.c(null, 1);
        }
    }

    private bolts.d<com.facebook.imagepipeline.image.d, Void> h(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        return new a(o0Var.o(), o0Var, lVar);
    }

    private void i(AtomicBoolean atomicBoolean, o0 o0Var) {
        o0Var.f(new b(this, atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        ImageRequest imageRequestE = o0Var.e();
        if (!imageRequestE.u()) {
            g(lVar, o0Var);
            return;
        }
        o0Var.o().e(o0Var, "DiskCacheProducer");
        com.facebook.cache.common.b bVarD = this.c.d(imageRequestE, o0Var.b());
        com.facebook.imagepipeline.cache.e eVar = imageRequestE.c() == ImageRequest.CacheChoice.SMALL ? this.f2933b : this.a;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        eVar.n(bVarD, atomicBoolean).e(h(lVar, o0Var));
        i(atomicBoolean, o0Var);
    }
}
