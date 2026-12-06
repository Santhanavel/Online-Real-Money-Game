package com.bumptech.glide.load.k;

import android.content.Context;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.i;
import java.security.MessageDigest;

/* JADX INFO: compiled from: UnitTransformation.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements i<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i<?> f2343b = new c();

    private c() {
    }

    public static <T> c<T> c() {
        return (c) f2343b;
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
    }

    @Override // com.bumptech.glide.load.i
    public t<T> b(Context context, t<T> tVar, int i, int i2) {
        return tVar;
    }
}
