package com.facebook.imagepipeline.common;

import p1.b.d.c.k;

/* JADX INFO: compiled from: ResizeOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2837b;
    public final float c;
    public final float d;

    public d(int i, int i2) {
        this(i, i2, 2048.0f);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.f2837b == dVar.f2837b;
    }

    public int hashCode() {
        return com.facebook.common.util.a.a(this.a, this.f2837b);
    }

    public String toString() {
        return String.format(null, "%dx%d", Integer.valueOf(this.a), Integer.valueOf(this.f2837b));
    }

    public d(int i, int i2, float f) {
        this(i, i2, f, 0.6666667f);
    }

    public d(int i, int i2, float f, float f3) {
        k.b(Boolean.valueOf(i > 0));
        k.b(Boolean.valueOf(i2 > 0));
        this.a = i;
        this.f2837b = i2;
        this.c = f;
        this.d = f3;
    }
}
