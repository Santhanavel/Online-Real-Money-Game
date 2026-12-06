package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: PoolParams.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2869b;
    public final SparseIntArray c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2870e;

    public d0(int i, int i2, SparseIntArray sparseIntArray) {
        this(i, i2, sparseIntArray, 0, Integer.MAX_VALUE, -1);
    }

    public d0(int i, int i2, SparseIntArray sparseIntArray, int i3, int i4, int i5) {
        p1.b.d.c.k.i(i >= 0 && i2 >= i);
        this.f2869b = i;
        this.a = i2;
        this.c = sparseIntArray;
        this.f2870e = i5;
    }
}
