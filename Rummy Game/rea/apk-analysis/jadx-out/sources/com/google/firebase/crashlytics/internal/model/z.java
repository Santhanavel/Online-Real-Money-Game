package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_OsData.java */
/* JADX INFO: loaded from: classes2.dex */
final class z extends b0.c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4647b;
    private final boolean c;

    z(String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f4647b = str2;
        this.c = z;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.c
    public boolean b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.c
    public String c() {
        return this.f4647b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.b0.c
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.c)) {
            return false;
        }
        b0.c cVar = (b0.c) obj;
        return this.a.equals(cVar.d()) && this.f4647b.equals(cVar.c()) && this.c == cVar.b();
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4647b.hashCode()) * 1000003) ^ (this.c ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.a + ", osCodeName=" + this.f4647b + ", isRooted=" + this.c + "}";
    }
}
