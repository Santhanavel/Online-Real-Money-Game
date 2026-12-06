package com.airbnb.lottie.model.content;

import android.graphics.Path;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements b {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f2059b;
    private final String c;
    private final com.airbnb.lottie.model.i.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.i.d f2060e;
    private final boolean f;

    public i(String str, boolean z, Path.FillType fillType, com.airbnb.lottie.model.i.a aVar, com.airbnb.lottie.model.i.d dVar, boolean z2) {
        this.c = str;
        this.a = z;
        this.f2059b = fillType;
        this.d = aVar;
        this.f2060e = dVar;
        this.f = z2;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new com.airbnb.lottie.r.b.g(gVar, aVar, this);
    }

    public com.airbnb.lottie.model.i.a b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.f2059b;
    }

    public String d() {
        return this.c;
    }

    public com.airbnb.lottie.model.i.d e() {
        return this.f2060e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
