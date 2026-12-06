package com.bumptech.glide.load.k.e;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends b<Drawable> {
    private c(Drawable drawable) {
        super(drawable);
    }

    static t<Drawable> d(Drawable drawable) {
        if (drawable != null) {
            return new c(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int b() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<Drawable> c() {
        return this.a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
    }
}
