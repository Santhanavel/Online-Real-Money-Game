package com.fingerprintjs.android.fingerprint.info_providers;

/* JADX INFO: compiled from: CameraInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3244b;
    private final String c;

    public c(String str, String str2, String str3) {
        kotlin.u.d.l.e(str, "cameraName");
        kotlin.u.d.l.e(str2, "cameraType");
        kotlin.u.d.l.e(str3, "cameraOrientation");
        this.a = str;
        this.f3244b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.f3244b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.u.d.l.a(this.a, cVar.a) && kotlin.u.d.l.a(this.f3244b, cVar.f3244b) && kotlin.u.d.l.a(this.c, cVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f3244b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "CameraInfo(cameraName=" + this.a + ", cameraType=" + this.f3244b + ", cameraOrientation=" + this.c + ')';
    }
}
