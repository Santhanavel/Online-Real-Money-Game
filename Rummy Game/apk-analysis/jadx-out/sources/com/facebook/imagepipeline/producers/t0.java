package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ResizeAndRotateProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class t0 implements n0<com.facebook.imagepipeline.image.d> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.memory.g f2939b;
    private final n0<com.facebook.imagepipeline.image.d> c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.imagepipeline.k.d f2940e;

    /* JADX INFO: compiled from: ResizeAndRotateProducer.java */
    private class a extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final boolean c;
        private final com.facebook.imagepipeline.k.d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final o0 f2941e;
        private boolean f;
        private final JobScheduler g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.t0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResizeAndRotateProducer.java */
        class C0179a implements JobScheduler.d {
            C0179a(t0 t0Var) {
            }

            @Override // com.facebook.imagepipeline.producers.JobScheduler.d
            public void a(com.facebook.imagepipeline.image.d dVar, int i) throws Throwable {
                a aVar = a.this;
                com.facebook.imagepipeline.k.c cVarCreateImageTranscoder = aVar.d.createImageTranscoder(dVar.x(), a.this.c);
                p1.b.d.c.k.g(cVarCreateImageTranscoder);
                aVar.v(dVar, i, cVarCreateImageTranscoder);
            }
        }

        /* JADX INFO: compiled from: ResizeAndRotateProducer.java */
        class b extends e {
            final /* synthetic */ l a;

            b(t0 t0Var, l lVar) {
                this.a = lVar;
            }

            @Override // com.facebook.imagepipeline.producers.p0
            public void a() {
                a.this.g.c();
                a.this.f = true;
                this.a.a();
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.p0
            public void b() {
                if (a.this.f2941e.p()) {
                    a.this.g.h();
                }
            }
        }

        a(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var, boolean z, com.facebook.imagepipeline.k.d dVar) {
            super(lVar);
            this.f = false;
            this.f2941e = o0Var;
            Boolean boolO = o0Var.e().o();
            this.c = boolO != null ? boolO.booleanValue() : z;
            this.d = dVar;
            this.g = new JobScheduler(t0.this.a, new C0179a(t0.this), 100);
            this.f2941e.f(new b(t0.this, lVar));
        }

        private com.facebook.imagepipeline.image.d A(com.facebook.imagepipeline.image.d dVar) {
            return (this.f2941e.e().p().c() || dVar.D() == 0 || dVar.D() == -1) ? dVar : x(dVar, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(com.facebook.imagepipeline.image.d dVar, int i, com.facebook.imagepipeline.k.c cVar) throws Throwable {
            this.f2941e.o().e(this.f2941e, "ResizeAndRotateProducer");
            ImageRequest imageRequestE = this.f2941e.e();
            com.facebook.common.memory.i iVarA = t0.this.f2939b.a();
            try {
                try {
                    com.facebook.imagepipeline.k.b bVarC = cVar.c(dVar, iVarA, imageRequestE.p(), imageRequestE.n(), null, 85);
                    if (bVarC.a() == 2) {
                        throw new RuntimeException("Error while transcoding the image");
                    }
                    Map<String, String> mapY = y(dVar, imageRequestE.n(), bVarC, cVar.a());
                    com.facebook.common.references.a aVarX = com.facebook.common.references.a.x(iVarA.a());
                    try {
                        com.facebook.imagepipeline.image.d dVar2 = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
                        dVar2.y0(p1.b.h.b.a);
                        try {
                            dVar2.Y();
                            this.f2941e.o().j(this.f2941e, "ResizeAndRotateProducer", mapY);
                            if (bVarC.a() != 1) {
                                i |= 16;
                            }
                            o().c(dVar2, i);
                            com.facebook.imagepipeline.image.d.c(dVar2);
                            com.facebook.common.references.a.g(aVarX);
                            iVarA.close();
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.image.d.c(dVar2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        com.facebook.common.references.a.g(aVarX);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    iVarA.close();
                    throw th3;
                }
            } catch (Exception e2) {
                this.f2941e.o().k(this.f2941e, "ResizeAndRotateProducer", e2, null);
                if (com.facebook.imagepipeline.producers.b.d(i)) {
                    o().onFailure(e2);
                }
                iVarA.close();
            }
        }

        private void w(com.facebook.imagepipeline.image.d dVar, int i, p1.b.h.c cVar) {
            o().c((cVar == p1.b.h.b.a || cVar == p1.b.h.b.k) ? A(dVar) : z(dVar), i);
        }

        private com.facebook.imagepipeline.image.d x(com.facebook.imagepipeline.image.d dVar, int i) {
            com.facebook.imagepipeline.image.d dVarB = com.facebook.imagepipeline.image.d.b(dVar);
            if (dVarB != null) {
                dVarB.z0(i);
            }
            return dVarB;
        }

        private Map<String, String> y(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.d dVar2, com.facebook.imagepipeline.k.b bVar, String str) {
            String str2;
            if (!this.f2941e.o().g(this.f2941e, "ResizeAndRotateProducer")) {
                return null;
            }
            String str3 = dVar.G() + "x" + dVar.w();
            if (dVar2 != null) {
                str2 = dVar2.a + "x" + dVar2.f2837b;
            } else {
                str2 = "Unspecified";
            }
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(dVar.x()));
            map.put("Original size", str3);
            map.put("Requested size", str2);
            map.put("queueTime", String.valueOf(this.g.f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(bVar));
            return p1.b.d.c.g.a(map);
        }

        private com.facebook.imagepipeline.image.d z(com.facebook.imagepipeline.image.d dVar) {
            com.facebook.imagepipeline.common.e eVarP = this.f2941e.e().p();
            return (eVarP.g() || !eVarP.f()) ? dVar : x(dVar, eVarP.e());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            if (this.f) {
                return;
            }
            boolean zD = com.facebook.imagepipeline.producers.b.d(i);
            if (dVar == null) {
                if (zD) {
                    o().c(null, 1);
                    return;
                }
                return;
            }
            p1.b.h.c cVarX = dVar.x();
            ImageRequest imageRequestE = this.f2941e.e();
            com.facebook.imagepipeline.k.c cVarCreateImageTranscoder = this.d.createImageTranscoder(cVarX, this.c);
            p1.b.d.c.k.g(cVarCreateImageTranscoder);
            TriState triStateH = t0.h(imageRequestE, dVar, cVarCreateImageTranscoder);
            if (zD || triStateH != TriState.UNSET) {
                if (triStateH != TriState.YES) {
                    w(dVar, i, cVarX);
                } else if (this.g.k(dVar, i)) {
                    if (zD || this.f2941e.p()) {
                        this.g.h();
                    }
                }
            }
        }
    }

    public t0(Executor executor, com.facebook.common.memory.g gVar, n0<com.facebook.imagepipeline.image.d> n0Var, boolean z, com.facebook.imagepipeline.k.d dVar) {
        p1.b.d.c.k.g(executor);
        this.a = executor;
        p1.b.d.c.k.g(gVar);
        this.f2939b = gVar;
        p1.b.d.c.k.g(n0Var);
        this.c = n0Var;
        p1.b.d.c.k.g(dVar);
        this.f2940e = dVar;
        this.d = z;
    }

    private static boolean f(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.image.d dVar) {
        return !eVar.c() && (com.facebook.imagepipeline.k.e.e(eVar, dVar) != 0 || g(eVar, dVar));
    }

    private static boolean g(com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.image.d dVar) {
        if (eVar.f() && !eVar.c()) {
            return com.facebook.imagepipeline.k.e.a.contains(Integer.valueOf(dVar.p()));
        }
        dVar.r0(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TriState h(ImageRequest imageRequest, com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.k.c cVar) {
        if (dVar == null || dVar.x() == p1.b.h.c.f6941b) {
            return TriState.UNSET;
        }
        if (cVar.d(dVar.x())) {
            return TriState.valueOf(f(imageRequest.p(), dVar) || cVar.b(dVar, imageRequest.p(), imageRequest.n()));
        }
        return TriState.NO;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        this.c.b(new a(lVar, o0Var, this.d, this.f2940e), o0Var);
    }
}
