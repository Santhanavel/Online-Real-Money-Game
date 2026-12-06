package com.facebook.imagepipeline.c;

import android.net.Uri;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.s;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.u0;
import com.facebook.imagepipeline.producers.y0;
import com.facebook.imagepipeline.producers.z;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private static final CancellationException m = new CancellationException("Prefetching is not enabled");
    private final p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.h.e f2779b;
    private final com.facebook.imagepipeline.h.d c;
    private final p1.b.d.c.n<Boolean> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> f2780e;
    private final s<com.facebook.cache.common.b, PooledByteBuffer> f;
    private final com.facebook.imagepipeline.cache.e g;
    private final com.facebook.imagepipeline.cache.e h;
    private final com.facebook.imagepipeline.cache.f i;
    private AtomicLong j = new AtomicLong();
    private final p1.b.c.a k;
    private final j l;

    /* JADX INFO: compiled from: ImagePipeline.java */
    class a implements p1.b.d.c.l<com.facebook.cache.common.b> {
        a(h hVar) {
        }

        @Override // p1.b.d.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(com.facebook.cache.common.b bVar) {
            return true;
        }
    }

    /* JADX INFO: compiled from: ImagePipeline.java */
    class b implements p1.b.d.c.l<com.facebook.cache.common.b> {
        final /* synthetic */ Uri a;

        b(h hVar, Uri uri) {
            this.a = uri;
        }

        @Override // p1.b.d.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(com.facebook.cache.common.b bVar) {
            return bVar.a(this.a);
        }
    }

    /* JADX INFO: compiled from: ImagePipeline.java */
    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageRequest.CacheChoice.values().length];
            a = iArr;
            try {
                iArr[ImageRequest.CacheChoice.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageRequest.CacheChoice.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public h(p pVar, Set<com.facebook.imagepipeline.h.e> set, Set<com.facebook.imagepipeline.h.d> set2, p1.b.d.c.n<Boolean> nVar, s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, s<com.facebook.cache.common.b, PooledByteBuffer> sVar2, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, y0 y0Var, p1.b.d.c.n<Boolean> nVar2, p1.b.d.c.n<Boolean> nVar3, p1.b.c.a aVar, j jVar) {
        this.a = pVar;
        this.f2779b = new com.facebook.imagepipeline.h.c(set);
        this.c = new com.facebook.imagepipeline.h.b(set2);
        this.d = nVar;
        this.f2780e = sVar;
        this.f = sVar2;
        this.g = eVar;
        this.h = eVar2;
        this.i = fVar;
        this.k = aVar;
        this.l = jVar;
    }

    private p1.b.d.c.l<com.facebook.cache.common.b> r(Uri uri) {
        return new b(this, uri);
    }

    private <T> com.facebook.datasource.b<com.facebook.common.references.a<T>> v(n0<com.facebook.common.references.a<T>> n0Var, ImageRequest imageRequest, ImageRequest.RequestLevel requestLevel, Object obj, com.facebook.imagepipeline.h.e eVar, String str) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ImagePipeline#submitFetchRequest");
        }
        z zVar = new z(l(imageRequest, eVar), this.c);
        p1.b.c.a aVar = this.k;
        if (aVar != null) {
            aVar.a(obj, false);
        }
        try {
            return com.facebook.imagepipeline.d.c.H(n0Var, new u0(imageRequest, i(), str, zVar, obj, ImageRequest.RequestLevel.getMax(imageRequest.g(), requestLevel), false, imageRequest.l() || !com.facebook.common.util.d.l(imageRequest.r()), imageRequest.k(), this.l), zVar);
        } catch (Exception e2) {
            return com.facebook.datasource.c.b(e2);
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    private com.facebook.datasource.b<Void> w(n0<Void> n0Var, ImageRequest imageRequest, ImageRequest.RequestLevel requestLevel, Object obj, Priority priority, com.facebook.imagepipeline.h.e eVar) {
        z zVar = new z(l(imageRequest, eVar), this.c);
        p1.b.c.a aVar = this.k;
        if (aVar != null) {
            aVar.a(obj, true);
        }
        try {
            return com.facebook.imagepipeline.d.d.G(n0Var, new u0(imageRequest, i(), zVar, obj, ImageRequest.RequestLevel.getMax(imageRequest.g(), requestLevel), true, false, priority, this.l), zVar);
        } catch (Exception e2) {
            return com.facebook.datasource.c.b(e2);
        }
    }

    public void a() {
        c();
        b();
    }

    public void b() {
        this.g.j();
        this.h.j();
    }

    public void c() {
        a aVar = new a(this);
        this.f2780e.d(aVar);
        this.f.d(aVar);
    }

    public com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> d(ImageRequest imageRequest, Object obj) {
        return e(imageRequest, obj, ImageRequest.RequestLevel.FULL_FETCH);
    }

    public com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> e(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel) {
        return f(imageRequest, obj, requestLevel, null);
    }

    public com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> f(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel, com.facebook.imagepipeline.h.e eVar) {
        return g(imageRequest, obj, requestLevel, eVar, null);
    }

    public com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> g(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel, com.facebook.imagepipeline.h.e eVar, String str) {
        try {
            return v(this.a.g(imageRequest), imageRequest, requestLevel, obj, eVar, str);
        } catch (Exception e2) {
            return com.facebook.datasource.c.b(e2);
        }
    }

    public com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> h(ImageRequest imageRequest, Object obj) {
        return e(imageRequest, obj, ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE);
    }

    public String i() {
        return String.valueOf(this.j.getAndIncrement());
    }

    public s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> j() {
        return this.f2780e;
    }

    public com.facebook.imagepipeline.cache.f k() {
        return this.i;
    }

    public com.facebook.imagepipeline.h.e l(ImageRequest imageRequest, com.facebook.imagepipeline.h.e eVar) {
        if (eVar == null) {
            return imageRequest.m() == null ? this.f2779b : new com.facebook.imagepipeline.h.c(this.f2779b, imageRequest.m());
        }
        return imageRequest.m() == null ? new com.facebook.imagepipeline.h.c(this.f2779b, eVar) : new com.facebook.imagepipeline.h.c(this.f2779b, eVar, imageRequest.m());
    }

    public boolean m(Uri uri) {
        if (uri == null) {
            return false;
        }
        return this.f2780e.e(r(uri));
    }

    public boolean n(ImageRequest imageRequest) {
        if (imageRequest == null) {
            return false;
        }
        com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar = this.f2780e.get(this.i.a(imageRequest, null));
        try {
            return com.facebook.common.references.a.s(aVar);
        } finally {
            com.facebook.common.references.a.g(aVar);
        }
    }

    public boolean o(Uri uri) {
        return p(uri, ImageRequest.CacheChoice.SMALL) || p(uri, ImageRequest.CacheChoice.DEFAULT);
    }

    public boolean p(Uri uri, ImageRequest.CacheChoice cacheChoice) {
        ImageRequestBuilder imageRequestBuilderS = ImageRequestBuilder.s(uri);
        imageRequestBuilderS.v(cacheChoice);
        return q(imageRequestBuilderS.a());
    }

    public boolean q(ImageRequest imageRequest) {
        com.facebook.cache.common.b bVarD = this.i.d(imageRequest, null);
        int i = c.a[imageRequest.c().ordinal()];
        if (i == 1) {
            return this.g.l(bVarD);
        }
        if (i != 2) {
            return false;
        }
        return this.h.l(bVarD);
    }

    public com.facebook.datasource.b<Void> s(ImageRequest imageRequest, Object obj) {
        return t(imageRequest, obj, Priority.MEDIUM);
    }

    public com.facebook.datasource.b<Void> t(ImageRequest imageRequest, Object obj, Priority priority) {
        return u(imageRequest, obj, priority, null);
    }

    public com.facebook.datasource.b<Void> u(ImageRequest imageRequest, Object obj, Priority priority, com.facebook.imagepipeline.h.e eVar) {
        if (!this.d.get().booleanValue()) {
            return com.facebook.datasource.c.b(m);
        }
        try {
            return w(this.a.i(imageRequest), imageRequest, ImageRequest.RequestLevel.FULL_FETCH, obj, priority, eVar);
        } catch (Exception e2) {
            return com.facebook.datasource.c.b(e2);
        }
    }
}
