package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2025b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f2026e;

    public h(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.f2025b = i2;
        this.c = str;
        this.d = str2;
    }

    public Bitmap a() {
        return this.f2026e;
    }

    public String b() {
        return this.d;
    }

    public int c() {
        return this.f2025b;
    }

    public String d() {
        return this.c;
    }

    public int e() {
        return this.a;
    }

    public void f(Bitmap bitmap) {
        this.f2026e = bitmap;
    }
}
