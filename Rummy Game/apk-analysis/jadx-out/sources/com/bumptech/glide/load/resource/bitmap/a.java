package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a<DataType> implements com.bumptech.glide.load.g<DataType, BitmapDrawable> {
    private final com.bumptech.glide.load.g<DataType, Bitmap> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f2361b;

    public a(Resources resources, com.bumptech.glide.load.g<DataType, Bitmap> gVar) {
        com.bumptech.glide.p.j.d(resources);
        this.f2361b = resources;
        com.bumptech.glide.p.j.d(gVar);
        this.a = gVar;
    }

    @Override // com.bumptech.glide.load.g
    public boolean a(DataType datatype, com.bumptech.glide.load.f fVar) throws IOException {
        return this.a.a(datatype, fVar);
    }

    @Override // com.bumptech.glide.load.g
    public com.bumptech.glide.load.engine.t<BitmapDrawable> b(DataType datatype, int i, int i2, com.bumptech.glide.load.f fVar) throws IOException {
        return t.d(this.f2361b, this.a.b(datatype, i, i2, fVar));
    }
}
