package com.fingerprintjs.android.fingerprint.info_providers;

/* JADX INFO: compiled from: SensorsInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3245b;

    public d0(String str, String str2) {
        kotlin.u.d.l.e(str, "sensorName");
        kotlin.u.d.l.e(str2, "vendorName");
        this.a = str;
        this.f3245b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f3245b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.u.d.l.a(this.a, d0Var.a) && kotlin.u.d.l.a(this.f3245b, d0Var.f3245b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f3245b.hashCode();
    }

    public String toString() {
        return "SensorData(sensorName=" + this.a + ", vendorName=" + this.f3245b + ')';
    }
}
