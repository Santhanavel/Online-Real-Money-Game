package live.hms.video.a.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends h.a {
    private final Double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f6125b;
    private final Double c;

    public b(Double d, Long l, Double d3) {
        super(null);
        this.a = d;
        this.f6125b = l;
        this.c = d3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && l.a(this.f6125b, bVar.f6125b) && l.a(this.c, bVar.c);
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.f6125b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d3 = this.c;
        return iHashCode2 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "HMSLocalAudioStats(roundTripTime=" + this.a + ", bytesSent=" + this.f6125b + ", bitrate=" + this.c + ')';
    }
}
