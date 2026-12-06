package com.facebook.imagepipeline.b;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import p1.b.d.c.k;

/* JADX INFO: compiled from: ArtBitmapFactory.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class a extends f {
    private final com.facebook.imagepipeline.memory.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.c.a f2770b;

    public a(com.facebook.imagepipeline.memory.d dVar, com.facebook.imagepipeline.c.a aVar) {
        this.a = dVar;
        this.f2770b = aVar;
    }

    @Override // com.facebook.imagepipeline.b.f
    public com.facebook.common.references.a<Bitmap> d(int i, int i2, Bitmap.Config config) {
        Bitmap bitmap = this.a.get(com.facebook.imageutils.a.d(i, i2, config));
        k.b(Boolean.valueOf(bitmap.getAllocationByteCount() >= (i * i2) * com.facebook.imageutils.a.c(config)));
        bitmap.reconfigure(i, i2, config);
        return this.f2770b.c(bitmap, this.a);
    }
}
