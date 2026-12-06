package com.facebook.imagepipeline.request;

import android.net.Uri;
import com.facebook.imagepipeline.c.i;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.h.e;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
public class ImageRequestBuilder {
    private e n;
    private int q;
    private Uri a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageRequest.RequestLevel f2962b = ImageRequest.RequestLevel.FULL_FETCH;
    private com.facebook.imagepipeline.common.d c = null;
    private com.facebook.imagepipeline.common.e d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.imagepipeline.common.b f2963e = com.facebook.imagepipeline.common.b.a();
    private ImageRequest.CacheChoice f = ImageRequest.CacheChoice.DEFAULT;
    private boolean g = i.F().a();
    private boolean h = false;
    private Priority i = Priority.HIGH;
    private b j = null;
    private boolean k = true;
    private boolean l = true;
    private Boolean m = null;
    private com.facebook.imagepipeline.common.a o = null;
    private Boolean p = null;

    public static class BuilderException extends RuntimeException {
        public BuilderException(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private ImageRequestBuilder() {
    }

    public static ImageRequestBuilder b(ImageRequest imageRequest) {
        ImageRequestBuilder imageRequestBuilderS = s(imageRequest.r());
        imageRequestBuilderS.x(imageRequest.e());
        imageRequestBuilderS.u(imageRequest.b());
        imageRequestBuilderS.v(imageRequest.c());
        imageRequestBuilderS.y(imageRequest.f());
        imageRequestBuilderS.z(imageRequest.g());
        imageRequestBuilderS.A(imageRequest.h());
        imageRequestBuilderS.B(imageRequest.l());
        imageRequestBuilderS.D(imageRequest.k());
        imageRequestBuilderS.E(imageRequest.n());
        imageRequestBuilderS.C(imageRequest.m());
        imageRequestBuilderS.F(imageRequest.p());
        imageRequestBuilderS.G(imageRequest.w());
        imageRequestBuilderS.w(imageRequest.d());
        return imageRequestBuilderS;
    }

    public static ImageRequestBuilder s(Uri uri) {
        ImageRequestBuilder imageRequestBuilder = new ImageRequestBuilder();
        imageRequestBuilder.H(uri);
        return imageRequestBuilder;
    }

    public ImageRequestBuilder A(b bVar) {
        this.j = bVar;
        return this;
    }

    public ImageRequestBuilder B(boolean z) {
        this.g = z;
        return this;
    }

    public ImageRequestBuilder C(e eVar) {
        this.n = eVar;
        return this;
    }

    public ImageRequestBuilder D(Priority priority) {
        this.i = priority;
        return this;
    }

    public ImageRequestBuilder E(com.facebook.imagepipeline.common.d dVar) {
        this.c = dVar;
        return this;
    }

    public ImageRequestBuilder F(com.facebook.imagepipeline.common.e eVar) {
        this.d = eVar;
        return this;
    }

    public ImageRequestBuilder G(Boolean bool) {
        this.m = bool;
        return this;
    }

    public ImageRequestBuilder H(Uri uri) {
        k.g(uri);
        this.a = uri;
        return this;
    }

    public Boolean I() {
        return this.m;
    }

    protected void J() {
        Uri uri = this.a;
        if (uri == null) {
            throw new BuilderException("Source must be set!");
        }
        if (com.facebook.common.util.d.k(uri)) {
            if (!this.a.isAbsolute()) {
                throw new BuilderException("Resource URI path must be absolute.");
            }
            if (this.a.getPath().isEmpty()) {
                throw new BuilderException("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new BuilderException("Resource URI path must be a resource id.");
            }
        }
        if (com.facebook.common.util.d.f(this.a) && !this.a.isAbsolute()) {
            throw new BuilderException("Asset URI path must be absolute.");
        }
    }

    public ImageRequest a() {
        J();
        return new ImageRequest(this);
    }

    public com.facebook.imagepipeline.common.a c() {
        return this.o;
    }

    public ImageRequest.CacheChoice d() {
        return this.f;
    }

    public int e() {
        return this.q;
    }

    public com.facebook.imagepipeline.common.b f() {
        return this.f2963e;
    }

    public ImageRequest.RequestLevel g() {
        return this.f2962b;
    }

    public b h() {
        return this.j;
    }

    public e i() {
        return this.n;
    }

    public Priority j() {
        return this.i;
    }

    public com.facebook.imagepipeline.common.d k() {
        return this.c;
    }

    public Boolean l() {
        return this.p;
    }

    public com.facebook.imagepipeline.common.e m() {
        return this.d;
    }

    public Uri n() {
        return this.a;
    }

    public boolean o() {
        return this.k && com.facebook.common.util.d.l(this.a);
    }

    public boolean p() {
        return this.h;
    }

    public boolean q() {
        return this.l;
    }

    public boolean r() {
        return this.g;
    }

    @Deprecated
    public ImageRequestBuilder t(boolean z) {
        if (z) {
            F(com.facebook.imagepipeline.common.e.a());
            return this;
        }
        F(com.facebook.imagepipeline.common.e.d());
        return this;
    }

    public ImageRequestBuilder u(com.facebook.imagepipeline.common.a aVar) {
        this.o = aVar;
        return this;
    }

    public ImageRequestBuilder v(ImageRequest.CacheChoice cacheChoice) {
        this.f = cacheChoice;
        return this;
    }

    public ImageRequestBuilder w(int i) {
        this.q = i;
        return this;
    }

    public ImageRequestBuilder x(com.facebook.imagepipeline.common.b bVar) {
        this.f2963e = bVar;
        return this;
    }

    public ImageRequestBuilder y(boolean z) {
        this.h = z;
        return this;
    }

    public ImageRequestBuilder z(ImageRequest.RequestLevel requestLevel) {
        this.f2962b = requestLevel;
        return this;
    }
}
