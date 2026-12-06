package com.facebook.imagepipeline.h;

import com.facebook.imagepipeline.producers.r0;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: RequestListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface e extends r0 {
    void a(ImageRequest imageRequest, Object obj, String str, boolean z);

    void c(ImageRequest imageRequest, String str, boolean z);

    void g(ImageRequest imageRequest, String str, Throwable th, boolean z);

    void k(String str);
}
