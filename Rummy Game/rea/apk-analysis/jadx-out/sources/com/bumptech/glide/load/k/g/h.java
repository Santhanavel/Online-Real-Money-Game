package com.bumptech.glide.load.k.g;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: compiled from: GifFrameResourceDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements com.bumptech.glide.load.g<com.bumptech.glide.k.a, Bitmap> {
    private final com.bumptech.glide.load.engine.y.e a;

    public h(com.bumptech.glide.load.engine.y.e eVar) {
        this.a = eVar;
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public t<Bitmap> b(com.bumptech.glide.k.a aVar, int i, int i2, com.bumptech.glide.load.f fVar) {
        return com.bumptech.glide.load.resource.bitmap.e.d(aVar.a(), this.a);
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(com.bumptech.glide.k.a aVar, com.bumptech.glide.load.f fVar) {
        return true;
    }
}
