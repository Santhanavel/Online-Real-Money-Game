package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: EncodedMemoryCacheProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements n0<com.facebook.imagepipeline.image.d> {
    private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.f f2937b;
    private final n0<com.facebook.imagepipeline.image.d> c;

    /* JADX INFO: compiled from: EncodedMemoryCacheProducer.java */
    private static class a extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> c;
        private final com.facebook.cache.common.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f2938e;
        private final boolean f;

        public a(l<com.facebook.imagepipeline.image.d> lVar, com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> sVar, com.facebook.cache.common.b bVar, boolean z, boolean z2) {
            super(lVar);
            this.c = sVar;
            this.d = bVar;
            this.f2938e = z;
            this.f = z2;
        }

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            try {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!b.e(i) && dVar != null && !b.l(i, 10) && dVar.x() != p1.b.h.c.f6941b) {
                    com.facebook.common.references.a<PooledByteBuffer> aVarG = dVar.g();
                    if (aVarG != null) {
                        com.facebook.common.references.a<PooledByteBuffer> aVarC = null;
                        try {
                            if (this.f && this.f2938e) {
                                aVarC = this.c.c(this.d, aVarG);
                            }
                            com.facebook.common.references.a.g(aVarG);
                            if (aVarC != null) {
                                try {
                                    com.facebook.imagepipeline.image.d dVar2 = new com.facebook.imagepipeline.image.d(aVarC);
                                    dVar2.f(dVar);
                                    com.facebook.common.references.a.g(aVarC);
                                    try {
                                        o().b(1.0f);
                                        o().c(dVar2, i);
                                        com.facebook.imagepipeline.image.d.c(dVar2);
                                        if (com.facebook.imagepipeline.j.b.d()) {
                                            com.facebook.imagepipeline.j.b.b();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        com.facebook.imagepipeline.image.d.c(dVar2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    com.facebook.common.references.a.g(aVarC);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            com.facebook.common.references.a.g(aVarG);
                            throw th3;
                        }
                    }
                    o().c(dVar, i);
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                        return;
                    }
                    return;
                }
                o().c(dVar, i);
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            } catch (Throwable th4) {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
                throw th4;
            }
        }
    }

    public t(com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> sVar, com.facebook.imagepipeline.cache.f fVar, n0<com.facebook.imagepipeline.image.d> n0Var) {
        this.a = sVar;
        this.f2937b = fVar;
        this.c = n0Var;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("EncodedMemoryCacheProducer#produceResults");
            }
            q0 q0VarO = o0Var.o();
            q0VarO.e(o0Var, "EncodedMemoryCacheProducer");
            com.facebook.cache.common.b bVarD = this.f2937b.d(o0Var.e(), o0Var.b());
            com.facebook.common.references.a<PooledByteBuffer> aVar = this.a.get(bVarD);
            try {
                if (aVar != null) {
                    com.facebook.imagepipeline.image.d dVar = new com.facebook.imagepipeline.image.d(aVar);
                    try {
                        q0VarO.j(o0Var, "EncodedMemoryCacheProducer", q0VarO.g(o0Var, "EncodedMemoryCacheProducer") ? p1.b.d.c.g.of("cached_value_found", "true") : null);
                        q0VarO.c(o0Var, "EncodedMemoryCacheProducer", true);
                        o0Var.n("memory_encoded");
                        lVar.b(1.0f);
                        lVar.c(dVar, 1);
                        com.facebook.imagepipeline.image.d.c(dVar);
                        com.facebook.common.references.a.g(aVar);
                        if (com.facebook.imagepipeline.j.b.d()) {
                            com.facebook.imagepipeline.j.b.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.image.d.c(dVar);
                        throw th;
                    }
                }
                if (o0Var.q().getValue() < ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                    a aVar2 = new a(lVar, this.a, bVarD, o0Var.e().v(), o0Var.g().C().q());
                    q0VarO.j(o0Var, "EncodedMemoryCacheProducer", q0VarO.g(o0Var, "EncodedMemoryCacheProducer") ? p1.b.d.c.g.of("cached_value_found", "false") : null);
                    this.c.b(aVar2, o0Var);
                    com.facebook.common.references.a.g(aVar);
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                        return;
                    }
                    return;
                }
                q0VarO.j(o0Var, "EncodedMemoryCacheProducer", q0VarO.g(o0Var, "EncodedMemoryCacheProducer") ? p1.b.d.c.g.of("cached_value_found", "false") : null);
                q0VarO.c(o0Var, "EncodedMemoryCacheProducer", false);
                o0Var.i("memory_encoded", "nil-result");
                lVar.c(null, 1);
                com.facebook.common.references.a.g(aVar);
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            } catch (Throwable th2) {
                com.facebook.common.references.a.g(aVar);
                throw th2;
            }
        } catch (Throwable th3) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            throw th3;
        }
    }
}
