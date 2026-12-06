package live.hms.video.a.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends h.b {
    private final Double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f6131b;
    private final Double c;
    private final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f6132e;

    public f(Double d, Long l, Double d3, Long l2, Integer num) {
        super(null);
        this.a = d;
        this.f6131b = l;
        this.c = d3;
        this.d = l2;
        this.f6132e = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.a(this.a, fVar.a) && l.a(this.f6131b, fVar.f6131b) && l.a(this.c, fVar.c) && l.a(this.d, fVar.d) && l.a(this.f6132e, fVar.f6132e);
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.f6131b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.f6132e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "HMSRemoteAudioStats(jitter=" + this.a + ", bytesReceived=" + this.f6131b + ", bitrate=" + this.c + ", packetsReceived=" + this.d + ", packetsLost=" + this.f6132e + ')';
    }
}
