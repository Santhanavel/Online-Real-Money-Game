package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LruBitmapPool.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements d {
    protected final a0<Bitmap> a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2877b;
    private int c;
    private final e0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2878e;

    public r(int i, int i2, e0 e0Var, com.facebook.common.memory.c cVar) {
        this.f2877b = i;
        this.c = i2;
        this.d = e0Var;
        if (cVar != null) {
            cVar.a(this);
        }
    }

    private Bitmap f(int i) {
        this.d.a(i);
        return Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
    }

    private synchronized void i(int i) {
        Bitmap bitmapB;
        while (this.f2878e > i && (bitmapB = this.a.b()) != null) {
            int iA = this.a.a(bitmapB);
            this.f2878e -= iA;
            this.d.e(iA);
        }
    }

    @Override // com.facebook.common.memory.e
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i) {
        if (this.f2878e > this.f2877b) {
            i(this.f2877b);
        }
        Bitmap bitmap = this.a.get(i);
        if (bitmap == null) {
            return f(i);
        }
        int iA = this.a.a(bitmap);
        this.f2878e -= iA;
        this.d.b(iA);
        return bitmap;
    }

    @Override // com.facebook.common.memory.e, com.facebook.common.references.h
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        int iA = this.a.a(bitmap);
        if (iA <= this.c) {
            this.d.g(iA);
            this.a.put(bitmap);
            synchronized (this) {
                this.f2878e += iA;
            }
        }
    }
}
