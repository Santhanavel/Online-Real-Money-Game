package live.hms.video.a.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends h.b {
    private final Double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f6133b;
    private final Double c;
    private final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f6134e;
    private final live.hms.video.media.settings.f f;
    private final Double g;

    public g(Double d, Long l, Double d3, Long l2, Integer num, live.hms.video.media.settings.f fVar, Double d4) {
        super(null);
        this.a = d;
        this.f6133b = l;
        this.c = d3;
        this.d = l2;
        this.f6134e = num;
        this.f = fVar;
        this.g = d4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.a(this.a, gVar.a) && l.a(this.f6133b, gVar.f6133b) && l.a(this.c, gVar.c) && l.a(this.d, gVar.d) && l.a(this.f6134e, gVar.f6134e) && l.a(this.f, gVar.f) && l.a(this.g, gVar.g);
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.f6133b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.f6134e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        live.hms.video.media.settings.f fVar = this.f;
        int iHashCode6 = (iHashCode5 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Double d4 = this.g;
        return iHashCode6 + (d4 != null ? d4.hashCode() : 0);
    }

    public String toString() {
        return "HMSRemoteVideoStats(jitter=" + this.a + ", bytesReceived=" + this.f6133b + ", bitrate=" + this.c + ", packetsReceived=" + this.d + ", packetsLost=" + this.f6134e + ", resolution=" + this.f + ", frameRate=" + this.g + ')';
    }
}
