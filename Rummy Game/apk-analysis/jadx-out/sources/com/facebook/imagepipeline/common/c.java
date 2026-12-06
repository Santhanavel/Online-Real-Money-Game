package com.facebook.imagepipeline.common;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.facebook.imagepipeline.common.c;

/* JADX INFO: compiled from: ImageDecodeOptionsBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T extends c> {
    private int a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2835b = Integer.MAX_VALUE;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2836e;
    private boolean f;
    private Bitmap.Config g;
    private Bitmap.Config h;
    private com.facebook.imagepipeline.decoder.b i;
    private com.facebook.imagepipeline.l.a j;
    private ColorSpace k;
    private boolean l;

    public c() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.g = config;
        this.h = config;
    }

    public b a() {
        return new b(this);
    }

    public Bitmap.Config b() {
        return this.h;
    }

    public Bitmap.Config c() {
        return this.g;
    }

    public com.facebook.imagepipeline.l.a d() {
        return this.j;
    }

    public ColorSpace e() {
        return this.k;
    }

    public com.facebook.imagepipeline.decoder.b f() {
        return this.i;
    }

    public boolean g() {
        return this.f2836e;
    }

    public boolean h() {
        return this.c;
    }

    public boolean i() {
        return this.l;
    }

    public boolean j() {
        return this.f;
    }

    public int k() {
        return this.f2835b;
    }

    public int l() {
        return this.a;
    }

    public boolean m() {
        return this.d;
    }
}
