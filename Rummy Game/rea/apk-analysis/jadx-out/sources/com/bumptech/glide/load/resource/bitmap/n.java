package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements com.bumptech.glide.load.i<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.i<Bitmap> f2373b;
    private final boolean c;

    public n(com.bumptech.glide.load.i<Bitmap> iVar, boolean z) {
        this.f2373b = iVar;
        this.c = z;
    }

    private com.bumptech.glide.load.engine.t<Drawable> d(Context context, com.bumptech.glide.load.engine.t<Bitmap> tVar) {
        return t.d(context.getResources(), tVar);
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        this.f2373b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.i
    public com.bumptech.glide.load.engine.t<Drawable> b(Context context, com.bumptech.glide.load.engine.t<Drawable> tVar, int i, int i2) {
        com.bumptech.glide.load.engine.y.e eVarH = com.bumptech.glide.c.e(context).h();
        Drawable drawable = tVar.get();
        com.bumptech.glide.load.engine.t<Bitmap> tVarA = m.a(eVarH, drawable, i, i2);
        if (tVarA != null) {
            com.bumptech.glide.load.engine.t<Bitmap> tVarB = this.f2373b.b(context, tVarA, i, i2);
            if (!tVarB.equals(tVarA)) {
                return d(context, tVarB);
            }
            tVarB.recycle();
            return tVar;
        }
        if (!this.c) {
            return tVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    public com.bumptech.glide.load.i<BitmapDrawable> c() {
        return this;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f2373b.equals(((n) obj).f2373b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f2373b.hashCode();
    }
}
