package com.yalantis.ucrop.c;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: CropParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5543b;
    private Bitmap.CompressFormat c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5544e;
    private String f;
    private c g;

    public b(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String str, String str2, c cVar) {
        this.a = i;
        this.f5543b = i2;
        this.c = compressFormat;
        this.d = i3;
        this.f5544e = str;
        this.f = str2;
        this.g = cVar;
    }

    public Bitmap.CompressFormat a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }

    public c c() {
        return this.g;
    }

    public String d() {
        return this.f5544e;
    }

    public String e() {
        return this.f;
    }

    public int f() {
        return this.a;
    }

    public int g() {
        return this.f5543b;
    }
}
