package com.airbnb.lottie.model.content;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: ShapeGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f2061b;
    private final boolean c;

    public j(String str, List<b> list, boolean z) {
        this.a = str;
        this.f2061b = list;
        this.c = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new com.airbnb.lottie.r.b.d(gVar, aVar, this);
    }

    public List<b> b() {
        return this.f2061b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.f2061b.toArray()) + '}';
    }
}
