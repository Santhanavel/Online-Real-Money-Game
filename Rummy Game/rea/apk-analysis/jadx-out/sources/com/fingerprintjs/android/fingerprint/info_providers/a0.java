package com.fingerprintjs.android.fingerprint.info_providers;

/* JADX INFO: compiled from: PackageManagerInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {
    private final String a;

    public a0(String str) {
        kotlin.u.d.l.e(str, "packageName");
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && kotlin.u.d.l.a(this.a, ((a0) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
