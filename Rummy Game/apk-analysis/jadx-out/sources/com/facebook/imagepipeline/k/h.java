package com.facebook.imagepipeline.k;

/* JADX INFO: compiled from: SimpleImageTranscoderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements d {
    private final int a;

    public h(int i) {
        this.a = i;
    }

    @Override // com.facebook.imagepipeline.k.d
    public c createImageTranscoder(p1.b.h.c cVar, boolean z) {
        return new g(z, this.a);
    }
}
