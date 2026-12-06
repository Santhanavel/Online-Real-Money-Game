package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapCounter.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2860b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.common.references.h<Bitmap> f2861e;

    /* JADX INFO: compiled from: BitmapCounter.java */
    class a implements com.facebook.common.references.h<Bitmap> {
        a() {
        }

        @Override // com.facebook.common.references.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Bitmap bitmap) {
            try {
                b.this.a(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public b(int i, int i2) {
        p1.b.d.c.k.b(Boolean.valueOf(i > 0));
        p1.b.d.c.k.b(Boolean.valueOf(i2 > 0));
        this.c = i;
        this.d = i2;
        this.f2861e = new a();
    }

    public synchronized void a(Bitmap bitmap) {
        int iE = com.facebook.imageutils.a.e(bitmap);
        p1.b.d.c.k.c(this.a > 0, "No bitmaps registered.");
        long j = iE;
        p1.b.d.c.k.d(j <= this.f2860b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iE), Long.valueOf(this.f2860b));
        this.f2860b -= j;
        this.a--;
    }

    public synchronized int b() {
        return this.a;
    }

    public synchronized int c() {
        return this.c;
    }

    public synchronized int d() {
        return this.d;
    }

    public com.facebook.common.references.h<Bitmap> e() {
        return this.f2861e;
    }

    public synchronized long f() {
        return this.f2860b;
    }

    public synchronized boolean g(Bitmap bitmap) {
        int iE = com.facebook.imageutils.a.e(bitmap);
        if (this.a < this.c) {
            long j = iE;
            if (this.f2860b + j <= this.d) {
                this.a++;
                this.f2860b += j;
                return true;
            }
        }
        return false;
    }
}
