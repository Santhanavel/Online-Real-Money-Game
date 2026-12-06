package com.fingerprintjs.android.fingerprint;

import kotlin.u.d.l;

/* JADX INFO: compiled from: Fingerprinter.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3239b;
    private final String c;
    private final String d;

    public d(String str, String str2, String str3, String str4) {
        l.e(str, "deviceId");
        l.e(str3, "androidId");
        this.a = str;
        this.f3239b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.a(this.a, dVar.a) && l.a(this.f3239b, dVar.f3239b) && l.a(this.c, dVar.c) && l.a(this.d, dVar.d);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.f3239b;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode()) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DeviceIdResult(deviceId=" + this.a + ", gsfId=" + ((Object) this.f3239b) + ", androidId=" + this.c + ", mediaDrmId=" + ((Object) this.d) + ')';
    }
}
