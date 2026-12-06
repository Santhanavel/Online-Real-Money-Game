package live.hms.video.a.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6128b;
    private final long c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f6129e;
    private final double f;
    private final double g;

    public d(long j, long j2, long j3, long j4, double d, double d3, double d4) {
        this.a = j;
        this.f6128b = j2;
        this.c = j3;
        this.d = j4;
        this.f6129e = d;
        this.f = d3;
        this.g = d4;
    }

    public final long a() {
        return this.f6128b;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.f6128b == dVar.f6128b && this.c == dVar.c && this.d == dVar.d && l.a(Double.valueOf(this.f6129e), Double.valueOf(dVar.f6129e)) && l.a(Double.valueOf(this.f), Double.valueOf(dVar.f)) && l.a(Double.valueOf(this.g), Double.valueOf(dVar.g));
    }

    public int hashCode() {
        return (((((((((((defpackage.d.a(this.a) * 31) + defpackage.d.a(this.f6128b)) * 31) + defpackage.d.a(this.c)) * 31) + defpackage.d.a(this.d)) * 31) + defpackage.c.a(this.f6129e)) * 31) + defpackage.c.a(this.f)) * 31) + defpackage.c.a(this.g);
    }

    public String toString() {
        return "HMSRTCStats(bytesSent=" + this.a + ", bytesReceived=" + this.f6128b + ", packetsReceived=" + this.c + ", packetsLost=" + this.d + ", bitrateSent=" + this.f6129e + ", bitrateReceived=" + this.f + ", roundTripTime=" + this.g + ')';
    }
}
