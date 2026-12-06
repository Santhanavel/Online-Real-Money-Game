package com.th3rdwave.safeareacontext;

/* JADX INFO: compiled from: EdgeInsets.java */
/* JADX INFO: loaded from: classes3.dex */
class a {
    float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f5326b;
    float c;
    float d;

    a(float f, float f3, float f4, float f5) {
        this.a = f;
        this.f5326b = f3;
        this.c = f4;
        this.d = f5;
    }

    boolean a(a aVar) {
        if (this == aVar) {
            return true;
        }
        return this.a == aVar.a && this.f5326b == aVar.f5326b && this.c == aVar.c && this.d == aVar.d;
    }
}
