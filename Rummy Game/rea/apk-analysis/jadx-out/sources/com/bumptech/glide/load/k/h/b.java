package com.bumptech.glide.load.k.h;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.p.j;

/* JADX INFO: compiled from: BitmapDrawableTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {
    private final Resources a;

    public b(Resources resources) {
        j.d(resources);
        this.a = resources;
    }

    @Override // com.bumptech.glide.load.k.h.e
    public t<BitmapDrawable> a(t<Bitmap> tVar, com.bumptech.glide.load.f fVar) {
        return com.bumptech.glide.load.resource.bitmap.t.d(this.a, tVar);
    }
}
