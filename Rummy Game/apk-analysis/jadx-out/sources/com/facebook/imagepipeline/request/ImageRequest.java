package com.facebook.imagepipeline.request;

import android.net.Uri;
import com.facebook.imagepipeline.common.Priority;
import java.io.File;
import p1.b.d.c.e;
import p1.b.d.c.j;

/* JADX INFO: loaded from: classes.dex */
public class ImageRequest {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f2958u;
    private static boolean v;
    public static final e<ImageRequest, Uri> w = new a();
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheChoice f2959b;
    private final Uri c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f2960e;
    private final boolean f;
    private final boolean g;
    private final com.facebook.imagepipeline.common.b h;
    private final com.facebook.imagepipeline.common.d i;
    private final com.facebook.imagepipeline.common.e j;
    private final com.facebook.imagepipeline.common.a k;
    private final Priority l;
    private final RequestLevel m;
    private final boolean n;
    private final boolean o;
    private final Boolean p;
    private final b q;
    private final com.facebook.imagepipeline.h.e r;
    private final Boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f2961t;

    public enum CacheChoice {
        SMALL,
        DEFAULT
    }

    public enum RequestLevel {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);

        private int mValue;

        RequestLevel(int i) {
            this.mValue = i;
        }

        public static RequestLevel getMax(RequestLevel requestLevel, RequestLevel requestLevel2) {
            return requestLevel.getValue() > requestLevel2.getValue() ? requestLevel : requestLevel2;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    static class a implements e<ImageRequest, Uri> {
        a() {
        }

        @Override // p1.b.d.c.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Uri apply(ImageRequest imageRequest) {
            if (imageRequest != null) {
                return imageRequest.r();
            }
            return null;
        }
    }

    protected ImageRequest(ImageRequestBuilder imageRequestBuilder) {
        this.f2959b = imageRequestBuilder.d();
        Uri uriN = imageRequestBuilder.n();
        this.c = uriN;
        this.d = t(uriN);
        this.f = imageRequestBuilder.r();
        this.g = imageRequestBuilder.p();
        this.h = imageRequestBuilder.f();
        this.i = imageRequestBuilder.k();
        this.j = imageRequestBuilder.m() == null ? com.facebook.imagepipeline.common.e.a() : imageRequestBuilder.m();
        this.k = imageRequestBuilder.c();
        this.l = imageRequestBuilder.j();
        this.m = imageRequestBuilder.g();
        this.n = imageRequestBuilder.o();
        this.o = imageRequestBuilder.q();
        this.p = imageRequestBuilder.I();
        this.q = imageRequestBuilder.h();
        this.r = imageRequestBuilder.i();
        this.s = imageRequestBuilder.l();
        this.f2961t = imageRequestBuilder.e();
    }

    public static ImageRequest a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return ImageRequestBuilder.s(uri).a();
    }

    private static int t(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (com.facebook.common.util.d.l(uri)) {
            return 0;
        }
        if (com.facebook.common.util.d.j(uri)) {
            return p1.b.d.e.a.c(p1.b.d.e.a.b(uri.getPath())) ? 2 : 3;
        }
        if (com.facebook.common.util.d.i(uri)) {
            return 4;
        }
        if (com.facebook.common.util.d.f(uri)) {
            return 5;
        }
        if (com.facebook.common.util.d.k(uri)) {
            return 6;
        }
        if (com.facebook.common.util.d.e(uri)) {
            return 7;
        }
        return com.facebook.common.util.d.m(uri) ? 8 : -1;
    }

    public com.facebook.imagepipeline.common.a b() {
        return this.k;
    }

    public CacheChoice c() {
        return this.f2959b;
    }

    public int d() {
        return this.f2961t;
    }

    public com.facebook.imagepipeline.common.b e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) obj;
        if (f2958u) {
            int i = this.a;
            int i2 = imageRequest.a;
            if (i != 0 && i2 != 0 && i != i2) {
                return false;
            }
        }
        if (this.g != imageRequest.g || this.n != imageRequest.n || this.o != imageRequest.o || !j.a(this.c, imageRequest.c) || !j.a(this.f2959b, imageRequest.f2959b) || !j.a(this.f2960e, imageRequest.f2960e) || !j.a(this.k, imageRequest.k) || !j.a(this.h, imageRequest.h) || !j.a(this.i, imageRequest.i) || !j.a(this.l, imageRequest.l) || !j.a(this.m, imageRequest.m) || !j.a(this.p, imageRequest.p) || !j.a(this.s, imageRequest.s) || !j.a(this.j, imageRequest.j)) {
            return false;
        }
        b bVar = this.q;
        com.facebook.cache.common.b postprocessorCacheKey = bVar != null ? bVar.getPostprocessorCacheKey() : null;
        b bVar2 = imageRequest.q;
        return j.a(postprocessorCacheKey, bVar2 != null ? bVar2.getPostprocessorCacheKey() : null) && this.f2961t == imageRequest.f2961t;
    }

    public boolean f() {
        return this.g;
    }

    public RequestLevel g() {
        return this.m;
    }

    public b h() {
        return this.q;
    }

    public int hashCode() {
        boolean z = v;
        int iB = z ? this.a : 0;
        if (iB == 0) {
            b bVar = this.q;
            iB = j.b(this.f2959b, this.c, Boolean.valueOf(this.g), this.k, this.l, this.m, Boolean.valueOf(this.n), Boolean.valueOf(this.o), this.h, this.p, this.i, this.j, bVar != null ? bVar.getPostprocessorCacheKey() : null, this.s, Integer.valueOf(this.f2961t));
            if (z) {
                this.a = iB;
            }
        }
        return iB;
    }

    public int i() {
        com.facebook.imagepipeline.common.d dVar = this.i;
        if (dVar != null) {
            return dVar.f2837b;
        }
        return 2048;
    }

    public int j() {
        com.facebook.imagepipeline.common.d dVar = this.i;
        if (dVar != null) {
            return dVar.a;
        }
        return 2048;
    }

    public Priority k() {
        return this.l;
    }

    public boolean l() {
        return this.f;
    }

    public com.facebook.imagepipeline.h.e m() {
        return this.r;
    }

    public com.facebook.imagepipeline.common.d n() {
        return this.i;
    }

    public Boolean o() {
        return this.s;
    }

    public com.facebook.imagepipeline.common.e p() {
        return this.j;
    }

    public synchronized File q() {
        if (this.f2960e == null) {
            this.f2960e = new File(this.c.getPath());
        }
        return this.f2960e;
    }

    public Uri r() {
        return this.c;
    }

    public int s() {
        return this.d;
    }

    public String toString() {
        j.b bVarC = j.c(this);
        bVarC.b("uri", this.c);
        bVarC.b("cacheChoice", this.f2959b);
        bVarC.b("decodeOptions", this.h);
        bVarC.b("postprocessor", this.q);
        bVarC.b("priority", this.l);
        bVarC.b("resizeOptions", this.i);
        bVarC.b("rotationOptions", this.j);
        bVarC.b("bytesRange", this.k);
        bVarC.b("resizingAllowedOverride", this.s);
        bVarC.c("progressiveRenderingEnabled", this.f);
        bVarC.c("localThumbnailPreviewsEnabled", this.g);
        bVarC.b("lowestPermittedRequestLevel", this.m);
        bVarC.c("isDiskCacheEnabled", this.n);
        bVarC.c("isMemoryCacheEnabled", this.o);
        bVarC.b("decodePrefetches", this.p);
        bVarC.a("delayMs", this.f2961t);
        return bVarC.toString();
    }

    public boolean u() {
        return this.n;
    }

    public boolean v() {
        return this.o;
    }

    public Boolean w() {
        return this.p;
    }
}
