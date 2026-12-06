package androidx.work.impl.n;

/* JADX INFO: compiled from: Preference.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f1822b;

    public d(String str, boolean z) {
        this(str, z ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.a.equals(dVar.a)) {
            return false;
        }
        Long l = this.f1822b;
        Long l2 = dVar.f1822b;
        if (l != null) {
            return l.equals(l2);
        }
        return l2 == null;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.f1822b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public d(String str, long j) {
        this.a = str;
        this.f1822b = Long.valueOf(j);
    }
}
