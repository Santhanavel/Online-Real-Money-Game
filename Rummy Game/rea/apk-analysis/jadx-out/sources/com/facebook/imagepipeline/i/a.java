package com.facebook.imagepipeline.i;

import android.graphics.Bitmap;
import com.facebook.cache.common.b;
import com.facebook.cache.common.g;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import p1.b.d.c.k;

/* JADX INFO: compiled from: IterativeBoxBlurPostProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.facebook.imagepipeline.request.a {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2845b;
    private b c;

    public a(int i, int i2) {
        k.b(Boolean.valueOf(i > 0));
        k.b(Boolean.valueOf(i2 > 0));
        this.a = i;
        this.f2845b = i2;
    }

    @Override // com.facebook.imagepipeline.request.a, com.facebook.imagepipeline.request.b
    public b getPostprocessorCacheKey() {
        if (this.c == null) {
            this.c = new g(String.format(null, "i%dr%d", Integer.valueOf(this.a), Integer.valueOf(this.f2845b)));
        }
        return this.c;
    }

    @Override // com.facebook.imagepipeline.request.a
    public void process(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.a, this.f2845b);
    }
}
