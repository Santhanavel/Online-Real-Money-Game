package com.google.firebase.heartbeatinfo;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_HeartBeatResult.java */
/* JADX INFO: loaded from: classes2.dex */
final class f extends l {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f4693b;

    f(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f4693b = list;
    }

    @Override // com.google.firebase.heartbeatinfo.l
    public List<String> b() {
        return this.f4693b;
    }

    @Override // com.google.firebase.heartbeatinfo.l
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.a.equals(lVar.c()) && this.f4693b.equals(lVar.b());
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4693b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.a + ", usedDates=" + this.f4693b + "}";
    }
}
