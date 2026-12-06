package live.hms.video.a.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f6130b;
    private final d c;

    public e(d dVar, d dVar2, d dVar3) {
        l.e(dVar, "combined");
        l.e(dVar2, "audio");
        l.e(dVar3, "video");
        this.a = dVar;
        this.f6130b = dVar2;
        this.c = dVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return l.a(this.a, eVar.a) && l.a(this.f6130b, eVar.f6130b) && l.a(this.c, eVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6130b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "HMSRTCStatsReport(combined=" + this.a + ", audio=" + this.f6130b + ", video=" + this.c + ')';
    }
}
