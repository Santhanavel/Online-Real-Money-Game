package com.facebook.imageutils;

import android.graphics.ColorSpace;
import android.util.Pair;

/* JADX INFO: compiled from: ImageMetaData.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private final Pair<Integer, Integer> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorSpace f2964b;

    public b(int i, int i2, ColorSpace colorSpace) {
        this.a = (i == -1 || i2 == -1) ? null : new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        this.f2964b = colorSpace;
    }

    public ColorSpace a() {
        return this.f2964b;
    }

    public Pair<Integer, Integer> b() {
        return this.a;
    }
}
