package com.fingerprintjs.android.fingerprint.info_providers;

/* JADX INFO: compiled from: InputDevicesInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class s {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3251b;

    public s(String str, String str2) {
        kotlin.u.d.l.e(str, "name");
        kotlin.u.d.l.e(str2, "vendor");
        this.a = str;
        this.f3251b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f3251b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.u.d.l.a(this.a, sVar.a) && kotlin.u.d.l.a(this.f3251b, sVar.f3251b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f3251b.hashCode();
    }

    public String toString() {
        return "InputDeviceData(name=" + this.a + ", vendor=" + this.f3251b + ')';
    }
}
