package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.core.util.f;
import androidx.core.util.g;

/* JADX INFO: compiled from: ArtDecoder.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class a extends b {
    public a(com.facebook.imagepipeline.memory.d dVar, int i, f fVar) {
        super(dVar, i, fVar);
    }

    @Override // com.facebook.imagepipeline.platform.b
    public int e(int i, int i2, BitmapFactory.Options options) {
        Bitmap.Config config = options.inPreferredConfig;
        g.e(config);
        return com.facebook.imageutils.a.d(i, i2, config);
    }
}
