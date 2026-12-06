package com.facebook.imagepipeline.nativecode;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class NativeJpegTranscoderFactory implements com.facebook.imagepipeline.k.d {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2884b;
    private final boolean c;

    @p1.b.d.c.d
    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.a = i;
        this.f2884b = z;
        this.c = z2;
    }

    @Override // com.facebook.imagepipeline.k.d
    @p1.b.d.c.d
    public com.facebook.imagepipeline.k.c createImageTranscoder(p1.b.h.c cVar, boolean z) {
        if (cVar != p1.b.h.b.a) {
            return null;
        }
        return new NativeJpegTranscoder(z, this.a, this.f2884b, this.c);
    }
}
