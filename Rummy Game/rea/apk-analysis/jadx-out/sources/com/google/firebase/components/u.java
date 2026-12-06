package com.google.firebase.components;

/* JADX INFO: compiled from: Dependency.java */
/* JADX INFO: loaded from: classes2.dex */
public final class u {
    private final Class<?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4460b;
    private final int c;

    private u(Class<?> cls, int i, int i2) {
        z.c(cls, "Null dependency anInterface.");
        this.a = cls;
        this.f4460b = i;
        this.c = i2;
    }

    public static u a(Class<?> cls) {
        return new u(cls, 0, 2);
    }

    private static String b(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    @Deprecated
    public static u h(Class<?> cls) {
        return new u(cls, 0, 0);
    }

    public static u i(Class<?> cls) {
        return new u(cls, 0, 1);
    }

    public static u j(Class<?> cls) {
        return new u(cls, 1, 0);
    }

    public static u k(Class<?> cls) {
        return new u(cls, 1, 1);
    }

    public static u l(Class<?> cls) {
        return new u(cls, 2, 0);
    }

    public Class<?> c() {
        return this.a;
    }

    public boolean d() {
        return this.c == 2;
    }

    public boolean e() {
        return this.c == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.a == uVar.a && this.f4460b == uVar.f4460b && this.c == uVar.c;
    }

    public boolean f() {
        return this.f4460b == 1;
    }

    public boolean g() {
        return this.f4460b == 2;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4460b) * 1000003) ^ this.c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.f4460b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(b(this.c));
        sb.append("}");
        return sb.toString();
    }
}
