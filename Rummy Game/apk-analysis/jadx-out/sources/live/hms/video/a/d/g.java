package live.hms.video.a.d;

import java.math.BigInteger;
import java.util.Map;
import org.webrtc.m1;

/* JADX INFO: compiled from: WebrtcStats.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends r {
    public static final a j = new a(null);
    private static final String k = "LOCAL_PEER";
    private final BigInteger a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f6076b;
    private final BigInteger c;
    private final BigInteger d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Double f6077e;
    private final Double f;
    private final Double g;
    private final Double h;
    private final Double i;

    /* JADX INFO: compiled from: WebrtcStats.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final g a(m1 m1Var, m1 m1Var2) {
            kotlin.u.d.l.e(m1Var, "transportInfo");
            kotlin.u.d.l.e(m1Var2, "icePairInfo");
            double dC = m1Var.c();
            Map<String, Object> mapB = m1Var2.b();
            return new g((BigInteger) mapB.get("bytesSent"), (BigInteger) m1Var.b().get("packetsSent"), (BigInteger) mapB.get("bytesReceived"), (BigInteger) m1Var.b().get("packetsReceived"), (Double) mapB.get("totalRoundTripTime"), (Double) mapB.get("currentRoundTripTime"), (Double) mapB.get("availableOutgoingBitrate"), (Double) mapB.get("availableIncomingBitrate"), Double.valueOf(dC));
        }

        public final String b() {
            return g.k;
        }
    }

    public g(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, Double d, Double d3, Double d4, Double d5, Double d6) {
        super(null);
        this.a = bigInteger;
        this.f6076b = bigInteger2;
        this.c = bigInteger3;
        this.d = bigInteger4;
        this.f6077e = d;
        this.f = d3;
        this.g = d4;
        this.h = d5;
        this.i = d6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.u.d.l.a(this.a, gVar.a) && kotlin.u.d.l.a(this.f6076b, gVar.f6076b) && kotlin.u.d.l.a(this.c, gVar.c) && kotlin.u.d.l.a(this.d, gVar.d) && kotlin.u.d.l.a(this.f6077e, gVar.f6077e) && kotlin.u.d.l.a(this.f, gVar.f) && kotlin.u.d.l.a(this.g, gVar.g) && kotlin.u.d.l.a(this.h, gVar.h) && kotlin.u.d.l.a(this.i, gVar.i);
    }

    public int hashCode() {
        BigInteger bigInteger = this.a;
        int iHashCode = (bigInteger == null ? 0 : bigInteger.hashCode()) * 31;
        BigInteger bigInteger2 = this.f6076b;
        int iHashCode2 = (iHashCode + (bigInteger2 == null ? 0 : bigInteger2.hashCode())) * 31;
        BigInteger bigInteger3 = this.c;
        int iHashCode3 = (iHashCode2 + (bigInteger3 == null ? 0 : bigInteger3.hashCode())) * 31;
        BigInteger bigInteger4 = this.d;
        int iHashCode4 = (iHashCode3 + (bigInteger4 == null ? 0 : bigInteger4.hashCode())) * 31;
        Double d = this.f6077e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d3 = this.f;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.g;
        int iHashCode7 = (iHashCode6 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.h;
        int iHashCode8 = (iHashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.i;
        return iHashCode8 + (d6 != null ? d6.hashCode() : 0);
    }

    public String toString() {
        return "Peer(bytesSent=" + this.a + ", packetsSent=" + this.f6076b + ", bytesReceived=" + this.c + ", packetsReceived=" + this.d + ", totalRoundTripTime=" + this.f6077e + ", currentRoundTripTime=" + this.f + ", availableOutgoingBitrate=" + this.g + ", availableIncomingBitrate=" + this.h + ", timestampUs=" + this.i + ')';
    }
}
