package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: BitmapMemoryCacheProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.f f2901b;
    private final n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> c;

    /* JADX INFO: compiled from: BitmapMemoryCacheProducer.java */
    class a extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        final /* synthetic */ com.facebook.cache.common.b c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, com.facebook.cache.common.b bVar, boolean z) {
            super(lVar);
            this.c = bVar;
            this.d = z;
        }

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar2;
            try {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zD = b.d(i);
                if (aVar == null) {
                    if (zD) {
                        o().c(null, i);
                    }
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                        return;
                    }
                    return;
                }
                if (!aVar.l().g() && !b.m(i, 8)) {
                    if (!zD && (aVar2 = h.this.a.get(this.c)) != null) {
                        try {
                            com.facebook.imagepipeline.image.h hVarC = aVar.l().c();
                            com.facebook.imagepipeline.image.h hVarC2 = aVar2.l().c();
                            if (hVarC2.a() || hVarC2.c() >= hVarC.c()) {
                                o().c(aVar2, i);
                                com.facebook.common.references.a.g(aVar2);
                                if (com.facebook.imagepipeline.j.b.d()) {
                                    com.facebook.imagepipeline.j.b.b();
                                    return;
                                }
                                return;
                            }
                            com.facebook.common.references.a.g(aVar2);
                        } catch (Throwable th) {
                            com.facebook.common.references.a.g(aVar2);
                            throw th;
                        }
                    }
                    com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarC = this.d ? h.this.a.c(this.c, aVar) : null;
                    if (zD) {
                        try {
                            o().b(1.0f);
                        } catch (Throwable th2) {
                            com.facebook.common.references.a.g(aVarC);
                            throw th2;
                        }
                    }
                    l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVarO = o();
                    if (aVarC != null) {
                        aVar = aVarC;
                    }
                    lVarO.c(aVar, i);
                    com.facebook.common.references.a.g(aVarC);
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                        return;
                    }
                    return;
                }
                o().c(aVar, i);
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            } catch (Throwable th3) {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
                throw th3;
            }
        }
    }

    public h(com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, com.facebook.imagepipeline.cache.f fVar, n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        this.a = sVar;
        this.f2901b = fVar;
        this.c = n0Var;
    }

    private static void f(com.facebook.imagepipeline.image.e eVar, o0 o0Var) {
        o0Var.j(eVar.getExtras());
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        boolean zD;
        boolean zD2;
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("BitmapMemoryCacheProducer#produceResults");
            }
            q0 q0VarO = o0Var.o();
            q0VarO.e(o0Var, e());
            com.facebook.cache.common.b bVarA = this.f2901b.a(o0Var.e(), o0Var.b());
            com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar = this.a.get(bVarA);
            if (aVar != null) {
                f(aVar.l(), o0Var);
                boolean zA = aVar.l().c().a();
                if (zA) {
                    q0VarO.j(o0Var, e(), q0VarO.g(o0Var, e()) ? p1.b.d.c.g.of("cached_value_found", "true") : null);
                    q0VarO.c(o0Var, e(), true);
                    o0Var.i("memory_bitmap", d());
                    lVar.b(1.0f);
                }
                b.k(zA);
                lVar.c(aVar, zA ? 1 : 0);
                aVar.close();
                if (zA) {
                    if (zD2) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (o0Var.q().getValue() >= ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                q0VarO.j(o0Var, e(), q0VarO.g(o0Var, e()) ? p1.b.d.c.g.of("cached_value_found", "false") : null);
                q0VarO.c(o0Var, e(), false);
                o0Var.i("memory_bitmap", d());
                lVar.c(null, 1);
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVarG = g(lVar, bVarA, o0Var.e().v());
            q0VarO.j(o0Var, e(), q0VarO.g(o0Var, e()) ? p1.b.d.c.g.of("cached_value_found", "false") : null);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("mInputProducer.produceResult");
            }
            this.c.b(lVarG, o0Var);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    protected String d() {
        return "pipe_bg";
    }

    protected String e() {
        return "BitmapMemoryCacheProducer";
    }

    protected l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> g(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, com.facebook.cache.common.b bVar, boolean z) {
        return new a(lVar, bVar, z);
    }
}
