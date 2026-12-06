package com.facebook.imagepipeline.request;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.b.f;

/* JADX INFO: compiled from: Postprocessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    String getName();

    com.facebook.cache.common.b getPostprocessorCacheKey();

    com.facebook.common.references.a<Bitmap> process(Bitmap bitmap, f fVar);
}
