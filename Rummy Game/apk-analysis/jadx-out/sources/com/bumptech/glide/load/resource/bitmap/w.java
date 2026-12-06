package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements com.bumptech.glide.load.g<Uri, Bitmap> {
    private final com.bumptech.glide.load.k.e.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.y.e f2382b;

    public w(com.bumptech.glide.load.k.e.d dVar, com.bumptech.glide.load.engine.y.e eVar) {
        this.a = dVar;
        this.f2382b = eVar;
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.t<Bitmap> b(Uri uri, int i, int i2, com.bumptech.glide.load.f fVar) {
        com.bumptech.glide.load.engine.t<Drawable> tVarB = this.a.b(uri, i, i2, fVar);
        if (tVarB == null) {
            return null;
        }
        return m.a(this.f2382b, tVarB.get(), i, i2);
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, com.bumptech.glide.load.f fVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
