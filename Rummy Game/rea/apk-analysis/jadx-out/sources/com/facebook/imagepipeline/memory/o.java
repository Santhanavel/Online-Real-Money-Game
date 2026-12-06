package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import java.util.Set;

/* JADX INFO: compiled from: DummyTrackingInUseBitmapPool.java */
/* JADX INFO: loaded from: classes.dex */
public class o implements d {
    private final Set<Bitmap> a = p1.b.d.c.m.b();

    @Override // com.facebook.common.memory.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i) / 2.0d), Bitmap.Config.RGB_565);
        this.a.add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // com.facebook.common.memory.e, com.facebook.common.references.h
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        p1.b.d.c.k.g(bitmap);
        this.a.remove(bitmap);
        bitmap.recycle();
    }
}
