package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: EncodedCacheKeyMultiplexProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends h0<Pair<com.facebook.cache.common.b, ImageRequest.RequestLevel>, com.facebook.imagepipeline.image.d> {
    private final com.facebook.imagepipeline.cache.f f;

    public s(com.facebook.imagepipeline.cache.f fVar, boolean z, n0 n0Var) {
        super(n0Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", z);
        this.f = fVar;
    }

    @Override // com.facebook.imagepipeline.producers.h0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.image.d g(com.facebook.imagepipeline.image.d dVar) {
        return com.facebook.imagepipeline.image.d.b(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.h0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair<com.facebook.cache.common.b, ImageRequest.RequestLevel> j(o0 o0Var) {
        return Pair.create(this.f.d(o0Var.e(), o0Var.b()), o0Var.q());
    }
}
