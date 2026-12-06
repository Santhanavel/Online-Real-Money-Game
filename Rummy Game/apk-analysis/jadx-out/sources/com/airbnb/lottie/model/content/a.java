package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.i.m;

/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f2047b;
    private final com.airbnb.lottie.model.i.f c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2048e;

    public a(String str, m<PointF, PointF> mVar, com.airbnb.lottie.model.i.f fVar, boolean z, boolean z2) {
        this.a = str;
        this.f2047b = mVar;
        this.c = fVar;
        this.d = z;
        this.f2048e = z2;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new com.airbnb.lottie.r.b.f(gVar, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public m<PointF, PointF> c() {
        return this.f2047b;
    }

    public com.airbnb.lottie.model.i.f d() {
        return this.c;
    }

    public boolean e() {
        return this.f2048e;
    }

    public boolean f() {
        return this.d;
    }
}
