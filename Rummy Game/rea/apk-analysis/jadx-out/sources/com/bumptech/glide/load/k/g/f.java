package com.bumptech.glide.load.k.g;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.t;
import java.security.MessageDigest;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements com.bumptech.glide.load.i<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.i<Bitmap> f2349b;

    public f(com.bumptech.glide.load.i<Bitmap> iVar) {
        com.bumptech.glide.p.j.d(iVar);
        this.f2349b = iVar;
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        this.f2349b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.i
    public t<c> b(Context context, t<c> tVar, int i, int i2) {
        c cVar = tVar.get();
        t<Bitmap> eVar = new com.bumptech.glide.load.resource.bitmap.e(cVar.e(), com.bumptech.glide.c.e(context).h());
        t<Bitmap> tVarB = this.f2349b.b(context, eVar, i, i2);
        if (!eVar.equals(tVarB)) {
            eVar.recycle();
        }
        cVar.m(this.f2349b, tVarB.get());
        return tVar;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2349b.equals(((f) obj).f2349b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f2349b.hashCode();
    }
}
