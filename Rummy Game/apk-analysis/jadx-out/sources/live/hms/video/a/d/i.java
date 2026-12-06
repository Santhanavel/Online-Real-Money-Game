package live.hms.video.a.d;

import java.util.Map;

/* JADX INFO: compiled from: WebRtcStatsMonitor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, r> f6078b;
    private final long c;

    /* JADX WARN: Multi-variable type inference failed */
    public i(long j, Map<String, ? extends r> map, long j2) {
        kotlin.u.d.l.e(map, "allStats");
        this.a = j;
        this.f6078b = map;
        this.c = j2;
    }

    public final Map<String, r> a() {
        return this.f6078b;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && kotlin.u.d.l.a(this.f6078b, iVar.f6078b) && this.c == iVar.c;
    }

    public int hashCode() {
        return (((defpackage.d.a(this.a) * 31) + this.f6078b.hashCode()) * 31) + defpackage.d.a(this.c);
    }

    public String toString() {
        return "StatsBundle(packetLoss=" + this.a + ", allStats=" + this.f6078b + ", totalPackets=" + this.c + ')';
    }
}
