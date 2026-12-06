package com.th3rdwave.safeareacontext;

/* JADX INFO: compiled from: Rect.java */
/* JADX INFO: loaded from: classes3.dex */
class c {
    float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f5328b;
    float c;
    float d;

    c(float f, float f3, float f4, float f5) {
        this.a = f;
        this.f5328b = f3;
        this.c = f4;
        this.d = f5;
    }

    boolean a(c cVar) {
        if (this == cVar) {
            return true;
        }
        return this.a == cVar.a && this.f5328b == cVar.f5328b && this.c == cVar.c && this.d == cVar.d;
    }
}
