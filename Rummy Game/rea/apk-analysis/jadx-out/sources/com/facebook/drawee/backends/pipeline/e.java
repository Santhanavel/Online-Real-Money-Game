package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import android.net.Uri;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.Set;
import p1.b.d.c.o;

/* JADX INFO: compiled from: PipelineDraweeControllerBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends AbstractDraweeControllerBuilder<e, ImageRequest, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.imagepipeline.image.f> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h f2703t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f2704u;
    private p1.b.d.c.f<com.facebook.imagepipeline.f.a> v;
    private com.facebook.drawee.backends.pipeline.i.b w;
    private com.facebook.drawee.backends.pipeline.i.f x;

    /* JADX INFO: compiled from: PipelineDraweeControllerBuilder.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AbstractDraweeControllerBuilder.CacheLevel.values().length];
            a = iArr;
            try {
                iArr[AbstractDraweeControllerBuilder.CacheLevel.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AbstractDraweeControllerBuilder.CacheLevel.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AbstractDraweeControllerBuilder.CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(Context context, g gVar, h hVar, Set<com.facebook.drawee.controller.c> set, Set<com.facebook.fresco.ui.common.b> set2) {
        super(context, set, set2);
        this.f2703t = hVar;
        this.f2704u = gVar;
    }

    public static ImageRequest.RequestLevel H(AbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        int i = a.a[cacheLevel.ordinal()];
        if (i == 1) {
            return ImageRequest.RequestLevel.FULL_FETCH;
        }
        if (i == 2) {
            return ImageRequest.RequestLevel.DISK_CACHE;
        }
        if (i == 3) {
            return ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cacheLevel + "is not supported. ");
    }

    private com.facebook.cache.common.b I() {
        ImageRequest imageRequestN = n();
        com.facebook.imagepipeline.cache.f fVarK = this.f2703t.k();
        if (fVarK == null || imageRequestN == null) {
            return null;
        }
        return imageRequestN.h() != null ? fVarK.c(imageRequestN, f()) : fVarK.a(imageRequestN, f());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> i(com.facebook.drawee.c.a aVar, String str, ImageRequest imageRequest, Object obj, AbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        return this.f2703t.g(imageRequest, obj, H(cacheLevel), K(aVar), str);
    }

    protected com.facebook.imagepipeline.h.e K(com.facebook.drawee.c.a aVar) {
        if (aVar instanceof d) {
            return ((d) aVar).o0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public d w() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            com.facebook.drawee.c.a aVarP = p();
            String strE = AbstractDraweeControllerBuilder.e();
            d dVarC = aVarP instanceof d ? (d) aVarP : this.f2704u.c();
            dVarC.q0(x(dVarC, strE), strE, I(), f(), this.v, this.w);
            dVarC.r0(this.x, this, o.a);
            return dVarC;
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    public e M(com.facebook.drawee.backends.pipeline.i.f fVar) {
        this.x = fVar;
        r();
        return this;
    }

    @Override // com.facebook.drawee.c.d
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public e a(Uri uri) {
        if (uri == null) {
            super.C(null);
            return this;
        }
        ImageRequestBuilder imageRequestBuilderS = ImageRequestBuilder.s(uri);
        imageRequestBuilderS.F(com.facebook.imagepipeline.common.e.b());
        super.C(imageRequestBuilderS.a());
        return this;
    }
}
