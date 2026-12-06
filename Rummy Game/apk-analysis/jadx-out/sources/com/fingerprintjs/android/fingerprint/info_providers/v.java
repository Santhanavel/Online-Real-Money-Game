package com.fingerprintjs.android.fingerprint.info_providers;

import java.util.List;

/* JADX INFO: compiled from: CodecInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class v {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f3252b;

    public v(String str, List<String> list) {
        kotlin.u.d.l.e(str, "name");
        kotlin.u.d.l.e(list, "capabilities");
        this.a = str;
        this.f3252b = list;
    }

    public final List<String> a() {
        return this.f3252b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.u.d.l.a(this.a, vVar.a) && kotlin.u.d.l.a(this.f3252b, vVar.f3252b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f3252b.hashCode();
    }

    public String toString() {
        return "MediaCodecInfo(name=" + this.a + ", capabilities=" + this.f3252b + ')';
    }
}
