package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: TargetAction.java */
/* JADX INFO: loaded from: classes3.dex */
final class y extends a<x> {
    y(Picasso picasso, x xVar, r rVar, int i, int i2, Drawable drawable, String str, Object obj, int i3) {
        super(picasso, xVar, rVar, i, i2, i3, drawable, str, obj, false);
    }

    @Override // com.squareup.picasso.a
    void b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        x xVarK = k();
        if (xVarK != null) {
            xVarK.onBitmapLoaded(bitmap, loadedFrom);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.a
    void c() {
        x xVarK = k();
        if (xVarK != null) {
            if (this.g != 0) {
                xVarK.onBitmapFailed(this.a.f5189e.getResources().getDrawable(this.g));
            } else {
                xVarK.onBitmapFailed(this.h);
            }
        }
    }
}
