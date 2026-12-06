package com.airbnb.lottie.model.content;

import android.graphics.Path;

/* JADX INFO: compiled from: GradientFill.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements b {
    private final GradientType a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f2050b;
    private final com.airbnb.lottie.model.i.c c;
    private final com.airbnb.lottie.model.i.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.i.f f2051e;
    private final com.airbnb.lottie.model.i.f f;
    private final String g;
    private final boolean h;

    public d(String str, GradientType gradientType, Path.FillType fillType, com.airbnb.lottie.model.i.c cVar, com.airbnb.lottie.model.i.d dVar, com.airbnb.lottie.model.i.f fVar, com.airbnb.lottie.model.i.f fVar2, com.airbnb.lottie.model.i.b bVar, com.airbnb.lottie.model.i.b bVar2, boolean z) {
        this.a = gradientType;
        this.f2050b = fillType;
        this.c = cVar;
        this.d = dVar;
        this.f2051e = fVar;
        this.f = fVar2;
        this.g = str;
        this.h = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new com.airbnb.lottie.r.b.h(gVar, aVar, this);
    }

    public com.airbnb.lottie.model.i.f b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.f2050b;
    }

    public com.airbnb.lottie.model.i.c d() {
        return this.c;
    }

    public GradientType e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public com.airbnb.lottie.model.i.d g() {
        return this.d;
    }

    public com.airbnb.lottie.model.i.f h() {
        return this.f2051e;
    }

    public boolean i() {
        return this.h;
    }
}
