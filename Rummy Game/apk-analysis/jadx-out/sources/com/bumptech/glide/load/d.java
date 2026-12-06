package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.engine.t;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MultiTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public class d<T> implements i<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<? extends i<T>> f2216b;

    @SafeVarargs
    public d(i<T>... iVarArr) {
        if (iVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f2216b = Arrays.asList(iVarArr);
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        Iterator<? extends i<T>> it = this.f2216b.iterator();
        while (it.hasNext()) {
            it.next().a(messageDigest);
        }
    }

    @Override // com.bumptech.glide.load.i
    public t<T> b(Context context, t<T> tVar, int i, int i2) {
        Iterator<? extends i<T>> it = this.f2216b.iterator();
        t<T> tVar2 = tVar;
        while (it.hasNext()) {
            t<T> tVarB = it.next().b(context, tVar2, i, i2);
            if (tVar2 != null && !tVar2.equals(tVar) && !tVar2.equals(tVarB)) {
                tVar2.recycle();
            }
            tVar2 = tVarB;
        }
        return tVar2;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f2216b.equals(((d) obj).f2216b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f2216b.hashCode();
    }
}
