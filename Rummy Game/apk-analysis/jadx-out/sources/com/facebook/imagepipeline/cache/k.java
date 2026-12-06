package com.facebook.imagepipeline.cache;

import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: DefaultCacheKeyFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements f {
    private static k a;

    protected k() {
    }

    public static synchronized k f() {
        if (a == null) {
            a = new k();
        }
        return a;
    }

    @Override // com.facebook.imagepipeline.cache.f
    public com.facebook.cache.common.b a(ImageRequest imageRequest, Object obj) {
        Uri uriR = imageRequest.r();
        e(uriR);
        return new b(uriR.toString(), imageRequest.n(), imageRequest.p(), imageRequest.e(), null, null, obj);
    }

    @Override // com.facebook.imagepipeline.cache.f
    public com.facebook.cache.common.b b(ImageRequest imageRequest, Uri uri, Object obj) {
        e(uri);
        return new com.facebook.cache.common.g(uri.toString());
    }

    @Override // com.facebook.imagepipeline.cache.f
    public com.facebook.cache.common.b c(ImageRequest imageRequest, Object obj) {
        com.facebook.cache.common.b bVar;
        String name;
        com.facebook.imagepipeline.request.b bVarH = imageRequest.h();
        if (bVarH != null) {
            com.facebook.cache.common.b postprocessorCacheKey = bVarH.getPostprocessorCacheKey();
            name = bVarH.getClass().getName();
            bVar = postprocessorCacheKey;
        } else {
            bVar = null;
            name = null;
        }
        Uri uriR = imageRequest.r();
        e(uriR);
        return new b(uriR.toString(), imageRequest.n(), imageRequest.p(), imageRequest.e(), bVar, name, obj);
    }

    @Override // com.facebook.imagepipeline.cache.f
    public com.facebook.cache.common.b d(ImageRequest imageRequest, Object obj) {
        return b(imageRequest, imageRequest.r(), obj);
    }

    protected Uri e(Uri uri) {
        return uri;
    }
}
