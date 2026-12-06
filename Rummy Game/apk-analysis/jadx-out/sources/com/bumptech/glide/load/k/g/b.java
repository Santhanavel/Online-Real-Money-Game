package com.bumptech.glide.load.k.g;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements com.bumptech.glide.k.a.InterfaceC0117a {
    private final com.bumptech.glide.load.engine.y.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.y.b f2346b;

    public b(com.bumptech.glide.load.engine.y.e eVar, com.bumptech.glide.load.engine.y.b bVar) {
        this.a = eVar;
        this.f2346b = bVar;
    }

    @Override // com.bumptech.glide.k.a.InterfaceC0117a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    @Override // com.bumptech.glide.k.a.InterfaceC0117a
    public int[] b(int i) {
        com.bumptech.glide.load.engine.y.b bVar = this.f2346b;
        return bVar == null ? new int[i] : (int[]) bVar.d(i, int[].class);
    }

    @Override // com.bumptech.glide.k.a.InterfaceC0117a
    public byte[] c(int i) {
        com.bumptech.glide.load.engine.y.b bVar = this.f2346b;
        return bVar == null ? new byte[i] : (byte[]) bVar.d(i, byte[].class);
    }

    @Override // com.bumptech.glide.k.a.InterfaceC0117a
    public void d(Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // com.bumptech.glide.k.a.InterfaceC0117a
    public void e(byte[] bArr) {
        com.bumptech.glide.load.engine.y.b bVar = this.f2346b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // com.bumptech.glide.k.a.InterfaceC0117a
    public void f(int[] iArr) {
        com.bumptech.glide.load.engine.y.b bVar = this.f2346b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
