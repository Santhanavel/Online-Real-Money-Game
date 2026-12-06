package com.airbnb.lottie.model.content;

import com.airbnb.lottie.r.b.q;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2062b;
    private final com.airbnb.lottie.model.i.h c;
    private final boolean d;

    public k(String str, int i, com.airbnb.lottie.model.i.h hVar, boolean z) {
        this.a = str;
        this.f2062b = i;
        this.c = hVar;
        this.d = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new q(gVar, aVar, this);
    }

    public String b() {
        return this.a;
    }

    public com.airbnb.lottie.model.i.h c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.f2062b + '}';
    }
}
