package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.os.Build;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DecodeProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final com.facebook.common.memory.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2925b;
    private final com.facebook.imagepipeline.decoder.b c;
    private final com.facebook.imagepipeline.decoder.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n0<com.facebook.imagepipeline.image.d> f2926e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private final com.facebook.imagepipeline.c.a j;
    private final Runnable k;
    private final p1.b.d.c.n<Boolean> l;

    /* JADX INFO: compiled from: DecodeProducer.java */
    private class a extends c {
        public a(n nVar, l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var, boolean z, int i) {
            super(lVar, o0Var, z, i);
        }

        @Override // com.facebook.imagepipeline.producers.n.c
        protected synchronized boolean H(com.facebook.imagepipeline.image.d dVar, int i) {
            if (com.facebook.imagepipeline.producers.b.e(i)) {
                return false;
            }
            return super.H(dVar, i);
        }

        @Override // com.facebook.imagepipeline.producers.n.c
        protected int w(com.facebook.imagepipeline.image.d dVar) {
            return dVar.F();
        }

        @Override // com.facebook.imagepipeline.producers.n.c
        protected com.facebook.imagepipeline.image.h x() {
            return com.facebook.imagepipeline.image.g.d(0, false, false);
        }
    }

    /* JADX INFO: compiled from: DecodeProducer.java */
    private class b extends c {
        private final com.facebook.imagepipeline.decoder.e i;
        private final com.facebook.imagepipeline.decoder.d j;
        private int k;

        public b(n nVar, l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var, com.facebook.imagepipeline.decoder.e eVar, com.facebook.imagepipeline.decoder.d dVar, boolean z, int i) {
            super(lVar, o0Var, z, i);
            p1.b.d.c.k.g(eVar);
            this.i = eVar;
            p1.b.d.c.k.g(dVar);
            this.j = dVar;
            this.k = 0;
        }

        @Override // com.facebook.imagepipeline.producers.n.c
        protected synchronized boolean H(com.facebook.imagepipeline.image.d dVar, int i) {
            boolean zH = super.H(dVar, i);
            if ((com.facebook.imagepipeline.producers.b.e(i) || com.facebook.imagepipeline.producers.b.m(i, 8)) && !com.facebook.imagepipeline.producers.b.m(i, 4) && com.facebook.imagepipeline.image.d.W(dVar) && dVar.x() == p1.b.h.b.a) {
                if (!this.i.g(dVar)) {
                    return false;
                }
                int iD = this.i.d();
                if (iD <= this.k) {
                    return false;
                }
                if (iD < this.j.b(this.k) && !this.i.e()) {
                    return false;
                }
                this.k = iD;
            }
            return zH;
        }

        @Override // com.facebook.imagepipeline.producers.n.c
        protected int w(com.facebook.imagepipeline.image.d dVar) {
            return this.i.c();
        }

        @Override // com.facebook.imagepipeline.producers.n.c
        protected com.facebook.imagepipeline.image.h x() {
            return this.j.a(this.i.d());
        }
    }

    /* JADX INFO: compiled from: DecodeProducer.java */
    private abstract class c extends p<com.facebook.imagepipeline.image.d, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        private final o0 c;
        private final q0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.common.b f2927e;
        private boolean f;
        private final JobScheduler g;

        /* JADX INFO: compiled from: DecodeProducer.java */
        class a implements JobScheduler.d {
            final /* synthetic */ o0 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f2928b;

            a(n nVar, o0 o0Var, int i) {
                this.a = o0Var;
                this.f2928b = i;
            }

            @Override // com.facebook.imagepipeline.producers.JobScheduler.d
            public void a(com.facebook.imagepipeline.image.d dVar, int i) {
                if (dVar != null) {
                    c.this.c.d("image_format", dVar.x().a());
                    if (n.this.f || !com.facebook.imagepipeline.producers.b.m(i, 16)) {
                        ImageRequest imageRequestE = this.a.e();
                        if (n.this.g || !com.facebook.common.util.d.l(imageRequestE.r())) {
                            dVar.A0(com.facebook.imagepipeline.k.a.b(imageRequestE.p(), imageRequestE.n(), dVar, this.f2928b));
                        }
                    }
                    if (this.a.g().C().z()) {
                        c.this.E(dVar);
                    }
                    c.this.u(dVar, i);
                }
            }
        }

        /* JADX INFO: compiled from: DecodeProducer.java */
        class b extends e {
            final /* synthetic */ boolean a;

            b(n nVar, boolean z) {
                this.a = z;
            }

            @Override // com.facebook.imagepipeline.producers.p0
            public void a() {
                if (this.a) {
                    c.this.y();
                }
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.p0
            public void b() {
                if (c.this.c.p()) {
                    c.this.g.h();
                }
            }
        }

        public c(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var, boolean z, int i) {
            super(lVar);
            this.c = o0Var;
            this.d = o0Var.o();
            this.f2927e = o0Var.e().e();
            this.f = false;
            this.g = new JobScheduler(n.this.f2925b, new a(n.this, o0Var, i), this.f2927e.a);
            this.c.f(new b(n.this, z));
        }

        private void A(com.facebook.imagepipeline.image.b bVar, int i) {
            com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarB = n.this.j.b(bVar);
            try {
                D(com.facebook.imagepipeline.producers.b.d(i));
                o().c(aVarB, i);
            } finally {
                com.facebook.common.references.a.g(aVarB);
            }
        }

        private com.facebook.imagepipeline.image.b B(com.facebook.imagepipeline.image.d dVar, int i, com.facebook.imagepipeline.image.h hVar) {
            boolean z = n.this.k != null && ((Boolean) n.this.l.get()).booleanValue();
            try {
                return n.this.c.a(dVar, i, hVar, this.f2927e);
            } catch (OutOfMemoryError e2) {
                if (!z) {
                    throw e2;
                }
                n.this.k.run();
                System.gc();
                return n.this.c.a(dVar, i, hVar, this.f2927e);
            }
        }

        private synchronized boolean C() {
            return this.f;
        }

        private void D(boolean z) {
            synchronized (this) {
                if (z) {
                    if (!this.f) {
                        o().b(1.0f);
                        this.f = true;
                        this.g.c();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(com.facebook.imagepipeline.image.d dVar) {
            if (dVar.x() != p1.b.h.b.a) {
                return;
            }
            dVar.A0(com.facebook.imagepipeline.k.a.c(dVar, com.facebook.imageutils.a.c(this.f2927e.g), 104857600));
        }

        private void G(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.image.b bVar) {
            this.c.d("encoded_width", Integer.valueOf(dVar.G()));
            this.c.d("encoded_height", Integer.valueOf(dVar.w()));
            this.c.d("encoded_size", Integer.valueOf(dVar.F()));
            if (bVar instanceof com.facebook.imagepipeline.image.a) {
                Bitmap bitmapP = ((com.facebook.imagepipeline.image.a) bVar).p();
                this.c.d("bitmap_config", String.valueOf(bitmapP == null ? null : bitmapP.getConfig()));
            }
            if (bVar != null) {
                bVar.m(this.c.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(com.facebook.imagepipeline.image.d dVar, int i) {
            String str;
            com.facebook.imagepipeline.image.b bVar;
            int i2 = i;
            if ((dVar.x() != p1.b.h.b.a && com.facebook.imagepipeline.producers.b.e(i)) || C() || !com.facebook.imagepipeline.image.d.W(dVar)) {
                return;
            }
            p1.b.h.c cVarX = dVar.x();
            String strA = cVarX != null ? cVarX.a() : "unknown";
            String str2 = dVar.G() + "x" + dVar.w();
            String strValueOf = String.valueOf(dVar.E());
            boolean zD = com.facebook.imagepipeline.producers.b.d(i);
            boolean z = zD && !com.facebook.imagepipeline.producers.b.m(i2, 8);
            boolean zM = com.facebook.imagepipeline.producers.b.m(i2, 4);
            com.facebook.imagepipeline.common.d dVarN = this.c.e().n();
            if (dVarN != null) {
                str = dVarN.a + "x" + dVarN.f2837b;
            } else {
                str = "unknown";
            }
            try {
                long jF = this.g.f();
                String strValueOf2 = String.valueOf(this.c.e().r());
                int iF = (z || zM) ? dVar.F() : w(dVar);
                com.facebook.imagepipeline.image.h hVarX = (z || zM) ? com.facebook.imagepipeline.image.g.d : x();
                this.d.e(this.c, "DecodeProducer");
                try {
                    try {
                        com.facebook.imagepipeline.image.b bVarB = B(dVar, iF, hVarX);
                        try {
                            if (dVar.E() != 1) {
                                i2 |= 16;
                            }
                            this.d.j(this.c, "DecodeProducer", v(bVarB, jF, hVarX, zD, strA, str2, str, strValueOf));
                            G(dVar, bVarB);
                            A(bVarB, i2);
                        } catch (Exception e2) {
                            e = e2;
                            bVar = bVarB;
                            this.d.k(this.c, "DecodeProducer", e, v(bVar, jF, hVarX, zD, strA, str2, str, strValueOf));
                            z(e);
                        }
                    } catch (DecodeException e3) {
                        com.facebook.imagepipeline.image.d dVarA = e3.a();
                        p1.b.d.d.a.H("ProgressiveDecoder", "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e3.getMessage(), strValueOf2, dVarA.s(10), Integer.valueOf(dVarA.F()));
                        throw e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    bVar = null;
                }
            } finally {
                com.facebook.imagepipeline.image.d.c(dVar);
            }
        }

        private Map<String, String> v(com.facebook.imagepipeline.image.b bVar, long j, com.facebook.imagepipeline.image.h hVar, boolean z, String str, String str2, String str3, String str4) {
            if (!this.d.g(this.c, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(j);
            String strValueOf2 = String.valueOf(hVar.b());
            String strValueOf3 = String.valueOf(z);
            if (!(bVar instanceof com.facebook.imagepipeline.image.c)) {
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                return p1.b.d.c.g.a(map);
            }
            Bitmap bitmapP = ((com.facebook.imagepipeline.image.c) bVar).p();
            p1.b.d.c.k.g(bitmapP);
            String str5 = bitmapP.getWidth() + "x" + bitmapP.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str5);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            if (Build.VERSION.SDK_INT >= 12) {
                map2.put("byteCount", bitmapP.getByteCount() + "");
            }
            return p1.b.d.c.g.a(map2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y() {
            D(true);
            o().a();
        }

        private void z(Throwable th) {
            D(true);
            o().onFailure(th);
        }

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            boolean zD;
            try {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.a("DecodeProducer#onNewResultImpl");
                }
                boolean zD2 = com.facebook.imagepipeline.producers.b.d(i);
                if (zD2) {
                    if (dVar == null) {
                        z(new ExceptionWithNoStacktrace("Encoded image is null."));
                        if (zD) {
                            return;
                        } else {
                            return;
                        }
                    } else if (!dVar.T()) {
                        z(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        if (zD) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                if (!H(dVar, i)) {
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                boolean zM = com.facebook.imagepipeline.producers.b.m(i, 4);
                if (zD2 || zM || this.c.p()) {
                    this.g.h();
                }
            } finally {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            }
        }

        protected boolean H(com.facebook.imagepipeline.image.d dVar, int i) {
            return this.g.k(dVar, i);
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        public void f() {
            y();
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        public void g(Throwable th) {
            z(th);
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void i(float f) {
            super.i(f * 0.99f);
        }

        protected abstract int w(com.facebook.imagepipeline.image.d dVar);

        protected abstract com.facebook.imagepipeline.image.h x();
    }

    public n(com.facebook.common.memory.a aVar, Executor executor, com.facebook.imagepipeline.decoder.b bVar, com.facebook.imagepipeline.decoder.d dVar, boolean z, boolean z2, boolean z3, n0<com.facebook.imagepipeline.image.d> n0Var, int i, com.facebook.imagepipeline.c.a aVar2, Runnable runnable, p1.b.d.c.n<Boolean> nVar) {
        p1.b.d.c.k.g(aVar);
        this.a = aVar;
        p1.b.d.c.k.g(executor);
        this.f2925b = executor;
        p1.b.d.c.k.g(bVar);
        this.c = bVar;
        p1.b.d.c.k.g(dVar);
        this.d = dVar;
        this.f = z;
        this.g = z2;
        p1.b.d.c.k.g(n0Var);
        this.f2926e = n0Var;
        this.h = z3;
        this.i = i;
        this.j = aVar2;
        this.k = runnable;
        this.l = nVar;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("DecodeProducer#produceResults");
            }
            this.f2926e.b(!com.facebook.common.util.d.l(o0Var.e().r()) ? new a(this, lVar, o0Var, this.h, this.i) : new b(this, lVar, o0Var, new com.facebook.imagepipeline.decoder.e(this.a), this.d, this.h, this.i), o0Var);
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }
}
