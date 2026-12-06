package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
final class k2 {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4326b;
    private final long c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4327e;

    k2() {
    }

    k2(int i, String str, long j, long j2, int i2) {
        this();
        this.a = i;
        this.f4326b = str;
        this.c = j;
        this.d = j2;
        this.f4327e = i2;
    }

    int a() {
        return this.a;
    }

    String b() {
        return this.f4326b;
    }

    long c() {
        return this.c;
    }

    long d() {
        return this.d;
    }

    int e() {
        return this.f4327e;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k2) {
            k2 k2Var = (k2) obj;
            if (this.a == k2Var.a() && ((str = this.f4326b) != null ? str.equals(k2Var.b()) : k2Var.b() == null) && this.c == k2Var.c() && this.d == k2Var.d() && this.f4327e == k2Var.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        String str = this.f4326b;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.c;
        long j2 = this.d;
        return ((((((i ^ iHashCode) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f4327e;
    }

    public String toString() {
        int i = this.a;
        String str = this.f4326b;
        long j = this.c;
        long j2 = this.d;
        int i2 = this.f4327e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 157);
        sb.append("SliceCheckpoint{fileExtractionStatus=");
        sb.append(i);
        sb.append(", filePath=");
        sb.append(str);
        sb.append(", fileOffset=");
        sb.append(j);
        sb.append(", remainingBytes=");
        sb.append(j2);
        sb.append(", previousChunk=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }
}
