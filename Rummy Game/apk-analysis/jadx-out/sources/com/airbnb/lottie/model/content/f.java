package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.i.m;
import com.airbnb.lottie.r.b.o;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f2054b;
    private final com.airbnb.lottie.model.i.f c;
    private final com.airbnb.lottie.model.i.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2055e;

    public f(String str, m<PointF, PointF> mVar, com.airbnb.lottie.model.i.f fVar, com.airbnb.lottie.model.i.b bVar, boolean z) {
        this.a = str;
        this.f2054b = mVar;
        this.c = fVar;
        this.d = bVar;
        this.f2055e = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new o(gVar, aVar, this);
    }

    public com.airbnb.lottie.model.i.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public m<PointF, PointF> d() {
        return this.f2054b;
    }

    public com.airbnb.lottie.model.i.f e() {
        return this.c;
    }

    public boolean f() {
        return this.f2055e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f2054b + ", size=" + this.c + '}';
    }
}
