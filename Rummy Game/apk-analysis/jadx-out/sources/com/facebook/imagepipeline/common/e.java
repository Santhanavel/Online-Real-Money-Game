package com.facebook.imagepipeline.common;

/* JADX INFO: compiled from: RotationOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final e c = new e(-1, false);
    private static final e d = new e(-2, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f2838e = new e(-1, true);
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2839b;

    private e(int i, boolean z) {
        this.a = i;
        this.f2839b = z;
    }

    public static e a() {
        return c;
    }

    public static e b() {
        return f2838e;
    }

    public static e d() {
        return d;
    }

    public boolean c() {
        return this.f2839b;
    }

    public int e() {
        if (g()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.f2839b == eVar.f2839b;
    }

    public boolean f() {
        return this.a != -2;
    }

    public boolean g() {
        return this.a == -1;
    }

    public int hashCode() {
        return com.facebook.common.util.a.c(Integer.valueOf(this.a), Boolean.valueOf(this.f2839b));
    }

    public String toString() {
        return String.format(null, "%d defer:%b", Integer.valueOf(this.a), Boolean.valueOf(this.f2839b));
    }
}
