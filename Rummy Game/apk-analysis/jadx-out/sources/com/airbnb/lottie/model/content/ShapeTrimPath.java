package com.airbnb.lottie.model.content;

import com.airbnb.lottie.r.b.s;

/* JADX INFO: loaded from: classes.dex */
public class ShapeTrimPath implements b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f2045b;
    private final com.airbnb.lottie.model.i.b c;
    private final com.airbnb.lottie.model.i.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.i.b f2046e;
    private final boolean f;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public ShapeTrimPath(String str, Type type, com.airbnb.lottie.model.i.b bVar, com.airbnb.lottie.model.i.b bVar2, com.airbnb.lottie.model.i.b bVar3, boolean z) {
        this.a = str;
        this.f2045b = type;
        this.c = bVar;
        this.d = bVar2;
        this.f2046e = bVar3;
        this.f = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public com.airbnb.lottie.r.b.c a(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new s(aVar, this);
    }

    public com.airbnb.lottie.model.i.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public com.airbnb.lottie.model.i.b d() {
        return this.f2046e;
    }

    public com.airbnb.lottie.model.i.b e() {
        return this.c;
    }

    public Type f() {
        return this.f2045b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.f2046e + "}";
    }
}
