package com.facebook.imagepipeline.image;

import android.graphics.Bitmap;
import p1.b.d.c.k;

/* JADX INFO: compiled from: CloseableStaticBitmap.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends a implements com.facebook.common.references.d {
    private com.facebook.common.references.a<Bitmap> c;
    private volatile Bitmap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f2847e;
    private final int f;
    private final int g;

    public c(Bitmap bitmap, com.facebook.common.references.h<Bitmap> hVar, h hVar2, int i) {
        this(bitmap, hVar, hVar2, i, 0);
    }

    private synchronized com.facebook.common.references.a<Bitmap> s() {
        com.facebook.common.references.a<Bitmap> aVar;
        aVar = this.c;
        this.c = null;
        this.d = null;
        return aVar;
    }

    private static int w(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    private static int x(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    @Override // com.facebook.imagepipeline.image.f
    public int a() {
        int i;
        return (this.f % 180 != 0 || (i = this.g) == 5 || i == 7) ? x(this.d) : w(this.d);
    }

    @Override // com.facebook.imagepipeline.image.f
    public int b() {
        int i;
        return (this.f % 180 != 0 || (i = this.g) == 5 || i == 7) ? w(this.d) : x(this.d);
    }

    @Override // com.facebook.imagepipeline.image.b
    public h c() {
        return this.f2847e;
    }

    @Override // com.facebook.imagepipeline.image.b, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.facebook.common.references.a<Bitmap> aVarS = s();
        if (aVarS != null) {
            aVarS.close();
        }
    }

    @Override // com.facebook.imagepipeline.image.b
    public int f() {
        return com.facebook.imageutils.a.e(this.d);
    }

    @Override // com.facebook.imagepipeline.image.b
    public synchronized boolean isClosed() {
        return this.c == null;
    }

    @Override // com.facebook.imagepipeline.image.a
    public Bitmap p() {
        return this.d;
    }

    public int y() {
        return this.g;
    }

    public int z() {
        return this.f;
    }

    public c(Bitmap bitmap, com.facebook.common.references.h<Bitmap> hVar, h hVar2, int i, int i2) {
        k.g(bitmap);
        this.d = bitmap;
        Bitmap bitmap2 = this.d;
        k.g(hVar);
        this.c = com.facebook.common.references.a.z(bitmap2, hVar);
        this.f2847e = hVar2;
        this.f = i;
        this.g = i2;
    }

    public c(com.facebook.common.references.a<Bitmap> aVar, h hVar, int i, int i2) {
        com.facebook.common.references.a<Bitmap> aVarC = aVar.c();
        k.g(aVarC);
        com.facebook.common.references.a<Bitmap> aVar2 = aVarC;
        this.c = aVar2;
        this.d = aVar2.l();
        this.f2847e = hVar;
        this.f = i;
        this.g = i2;
    }
}
