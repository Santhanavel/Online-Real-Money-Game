package live.hms.video.connection.models;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSTrickle.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSConnectionRole f6152b;

    public c(b bVar, HMSConnectionRole hMSConnectionRole) {
        l.e(bVar, "candidate");
        l.e(hMSConnectionRole, "role");
        this.a = bVar;
        this.f6152b = hMSConnectionRole;
    }

    public final b a() {
        return this.a;
    }

    public final HMSConnectionRole b() {
        return this.f6152b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.a, cVar.a) && this.f6152b == cVar.f6152b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f6152b.hashCode();
    }

    public String toString() {
        return "HMSTrickle(candidate=" + this.a + ", role=" + this.f6152b + ')';
    }
}
