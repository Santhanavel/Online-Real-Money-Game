package com.facebook.imagepipeline.cache;

import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: CacheKeyFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface f {
    com.facebook.cache.common.b a(ImageRequest imageRequest, Object obj);

    com.facebook.cache.common.b b(ImageRequest imageRequest, Uri uri, Object obj);

    com.facebook.cache.common.b c(ImageRequest imageRequest, Object obj);

    com.facebook.cache.common.b d(ImageRequest imageRequest, Object obj);
}
