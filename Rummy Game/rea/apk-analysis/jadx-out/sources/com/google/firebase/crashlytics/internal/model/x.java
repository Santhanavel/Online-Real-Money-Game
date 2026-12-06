package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_AppData.java */
/* JADX INFO: loaded from: classes2.dex */
final class x extends b0.a {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4643b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4644e;
    private final com.google.firebase.crashlytics.h.e f;

    x(String str, String str2, String str3, String str4, int i, com.google.firebase.crashlytics.h.e eVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f4643b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.d = str4;
        this.f4644e = i;
        if (eVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f = eVar;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.a
    public String a() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.a
    public int c() {
        return this.f4644e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.a
    public com.google.firebase.crashlytics.h.e d() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a)) {
            return false;
        }
        b0.a aVar = (b0.a) obj;
        return this.a.equals(aVar.a()) && this.f4643b.equals(aVar.f()) && this.c.equals(aVar.g()) && this.d.equals(aVar.e()) && this.f4644e == aVar.c() && this.f.equals(aVar.d());
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.a
    public String f() {
        return this.f4643b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.a
    public String g() {
        return this.c;
    }

    public int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4643b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.f4644e) * 1000003) ^ this.f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.f4643b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.f4644e + ", developmentPlatformProvider=" + this.f + "}";
    }
}
