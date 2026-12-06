package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* JADX INFO: loaded from: classes2.dex */
final class y extends b0.b {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4645b;
    private final int c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4646e;
    private final boolean f;
    private final int g;
    private final String h;
    private final String i;

    y(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.a = i;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f4645b = str;
        this.c = i2;
        this.d = j;
        this.f4646e = j2;
        this.f = z;
        this.g = i3;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.i = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public int a() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public int b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public long d() {
        return this.f4646e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public boolean e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.b)) {
            return false;
        }
        b0.b bVar = (b0.b) obj;
        return this.a == bVar.a() && this.f4645b.equals(bVar.g()) && this.c == bVar.b() && this.d == bVar.j() && this.f4646e == bVar.d() && this.f == bVar.e() && this.g == bVar.i() && this.h.equals(bVar.f()) && this.i.equals(bVar.h());
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public String f() {
        return this.h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public String g() {
        return this.f4645b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public String h() {
        return this.i;
    }

    public int hashCode() {
        int iHashCode = (((((this.a ^ 1000003) * 1000003) ^ this.f4645b.hashCode()) * 1000003) ^ this.c) * 1000003;
        long j = this.d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f4646e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public int i() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.b
    public long j() {
        return this.d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.a + ", model=" + this.f4645b + ", availableProcessors=" + this.c + ", totalRam=" + this.d + ", diskSpace=" + this.f4646e + ", isEmulator=" + this.f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + "}";
    }
}
