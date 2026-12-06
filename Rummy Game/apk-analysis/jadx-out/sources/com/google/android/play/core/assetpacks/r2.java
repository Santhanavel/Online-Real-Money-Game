package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class r2 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4351b;
    private final int c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f4352e;
    private final byte[] f;

    r2() {
    }

    r2(String str, long j, int i, boolean z, boolean z2, byte[] bArr) {
        this();
        this.a = str;
        this.f4351b = j;
        this.c = i;
        this.d = z;
        this.f4352e = z2;
        this.f = bArr;
    }

    static r2 a(String str, long j, int i, boolean z, byte[] bArr, boolean z2) {
        return new r2(str, j, i, z, z2, bArr);
    }

    final boolean b() {
        if (d() == null) {
            return false;
        }
        return d().endsWith("/");
    }

    final boolean c() {
        return f() == 0;
    }

    String d() {
        return this.a;
    }

    long e() {
        return this.f4351b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r2) {
            r2 r2Var = (r2) obj;
            String str = this.a;
            if (str != null ? str.equals(r2Var.d()) : r2Var.d() == null) {
                if (this.f4351b == r2Var.e() && this.c == r2Var.f() && this.d == r2Var.g() && this.f4352e == r2Var.h()) {
                    if (Arrays.equals(this.f, r2Var instanceof r2 ? r2Var.f : r2Var.i())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    int f() {
        return this.c;
    }

    boolean g() {
        return this.d;
    }

    boolean h() {
        return this.f4352e;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f4351b;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003) ^ (true != this.d ? 1237 : 1231)) * 1000003) ^ (true == this.f4352e ? 1231 : 1237)) * 1000003) ^ Arrays.hashCode(this.f);
    }

    byte[] i() {
        return this.f;
    }

    public String toString() {
        String str = this.a;
        long j = this.f4351b;
        int i = this.c;
        boolean z = this.d;
        boolean z2 = this.f4352e;
        String string = Arrays.toString(this.f);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 126 + String.valueOf(string).length());
        sb.append("ZipEntry{name=");
        sb.append(str);
        sb.append(", size=");
        sb.append(j);
        sb.append(", compressionMethod=");
        sb.append(i);
        sb.append(", isPartial=");
        sb.append(z);
        sb.append(", isEndOfArchive=");
        sb.append(z2);
        sb.append(", headerBytes=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
