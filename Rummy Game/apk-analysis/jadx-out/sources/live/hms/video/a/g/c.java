package live.hms.video.a.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends h.a {
    private final Double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f6126b;
    private final Double c;
    private final live.hms.video.media.settings.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Double f6127e;

    public c(Double d, Long l, Double d3, live.hms.video.media.settings.f fVar, Double d4) {
        super(null);
        this.a = d;
        this.f6126b = l;
        this.c = d3;
        this.d = fVar;
        this.f6127e = d4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.a, cVar.a) && l.a(this.f6126b, cVar.f6126b) && l.a(this.c, cVar.c) && l.a(this.d, cVar.d) && l.a(this.f6127e, cVar.f6127e);
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Long l = this.f6126b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        live.hms.video.media.settings.f fVar = this.d;
        int iHashCode4 = (iHashCode3 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Double d4 = this.f6127e;
        return iHashCode4 + (d4 != null ? d4.hashCode() : 0);
    }

    public String toString() {
        return "HMSLocalVideoStats(roundTripTime=" + this.a + ", bytesSent=" + this.f6126b + ", bitrate=" + this.c + ", resolution=" + this.d + ", frameRate=" + this.f6127e + ')';
    }
}
