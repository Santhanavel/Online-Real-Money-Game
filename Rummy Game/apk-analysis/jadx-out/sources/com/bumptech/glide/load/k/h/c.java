package com.bumptech.glide.load.k.h;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: compiled from: DrawableBytesTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {
    private final com.bumptech.glide.load.engine.y.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f2356b;
    private final e<com.bumptech.glide.load.k.g.c, byte[]> c;

    public c(com.bumptech.glide.load.engine.y.e eVar, e<Bitmap, byte[]> eVar2, e<com.bumptech.glide.load.k.g.c, byte[]> eVar3) {
        this.a = eVar;
        this.f2356b = eVar2;
        this.c = eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static t<com.bumptech.glide.load.k.g.c> b(t<Drawable> tVar) {
        return tVar;
    }

    @Override // com.bumptech.glide.load.k.h.e
    public t<byte[]> a(t<Drawable> tVar, com.bumptech.glide.load.f fVar) {
        Drawable drawable = tVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f2356b.a(com.bumptech.glide.load.resource.bitmap.e.d(((BitmapDrawable) drawable).getBitmap(), this.a), fVar);
        }
        if (!(drawable instanceof com.bumptech.glide.load.k.g.c)) {
            return null;
        }
        e<com.bumptech.glide.load.k.g.c, byte[]> eVar = this.c;
        b(tVar);
        return eVar.a(tVar, fVar);
    }
}
