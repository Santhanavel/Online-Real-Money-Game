package com.facebook.drawee.backends.pipeline.i.j;

import com.facebook.drawee.backends.pipeline.i.i;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: ImagePerfRequestListener.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends com.facebook.imagepipeline.h.a {
    private final com.facebook.common.time.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f2720b;

    public c(com.facebook.common.time.b bVar, i iVar) {
        this.a = bVar;
        this.f2720b = iVar;
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void a(ImageRequest imageRequest, Object obj, String str, boolean z) {
        this.f2720b.s(this.a.now());
        this.f2720b.q(imageRequest);
        this.f2720b.d(obj);
        this.f2720b.x(str);
        this.f2720b.w(z);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void c(ImageRequest imageRequest, String str, boolean z) {
        this.f2720b.r(this.a.now());
        this.f2720b.q(imageRequest);
        this.f2720b.x(str);
        this.f2720b.w(z);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void g(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        this.f2720b.r(this.a.now());
        this.f2720b.q(imageRequest);
        this.f2720b.x(str);
        this.f2720b.w(z);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.h.e
    public void k(String str) {
        this.f2720b.r(this.a.now());
        this.f2720b.x(str);
    }
}
