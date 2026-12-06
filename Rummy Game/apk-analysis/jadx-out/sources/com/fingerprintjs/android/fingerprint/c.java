package com.fingerprintjs.android.fingerprint;

import kotlin.u.d.l;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.j.b.a f3238b;

    public c(int i, com.fingerprintjs.android.fingerprint.j.b.a aVar) {
        l.e(aVar, "hasher");
        this.a = i;
        this.f3238b = aVar;
    }

    public final com.fingerprintjs.android.fingerprint.j.b.a a() {
        return this.f3238b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && l.a(this.f3238b, cVar.f3238b);
    }

    public int hashCode() {
        return (this.a * 31) + this.f3238b.hashCode();
    }

    public String toString() {
        return "Configuration(version=" + this.a + ", hasher=" + this.f3238b + ')';
    }

    public /* synthetic */ c(int i, com.fingerprintjs.android.fingerprint.j.b.a aVar, int i2, kotlin.u.d.g gVar) {
        this(i, (i2 & 2) != 0 ? new com.fingerprintjs.android.fingerprint.j.b.b() : aVar);
    }
}
