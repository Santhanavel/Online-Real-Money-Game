package live.hms.video.a.d;

import java.math.BigInteger;
import java.util.Map;
import org.webrtc.m1;

/* JADX INFO: compiled from: WebrtcStats.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends r {

    /* JADX INFO: compiled from: WebrtcStats.kt */
    public static final class a extends c {
        public static final C0352a f = new C0352a(null);
        private static final String g = "PUBLISH_CONNECTION";
        private BigInteger a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Double f6070b;
        private Double c;
        private Double d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private BigInteger f6071e;

        /* JADX INFO: renamed from: live.hms.video.a.d.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WebrtcStats.kt */
        public static final class C0352a {
            private C0352a() {
            }

            public /* synthetic */ C0352a(kotlin.u.d.g gVar) {
                this();
            }

            public final a a(m1 m1Var) {
                kotlin.u.d.l.e(m1Var, "publishInfo");
                Map<String, Object> mapB = m1Var.b();
                return new a((BigInteger) mapB.get("bytesSent"), (Double) mapB.get("availableOutgoingBitrate"), (Double) mapB.get("totalRoundTripTime"), (Double) mapB.get("currentRoundTripTime"), (BigInteger) mapB.get("packetsSent"));
            }

            public final String b() {
                return a.g;
            }
        }

        public a(BigInteger bigInteger, Double d, Double d3, Double d4, BigInteger bigInteger2) {
            super(null);
            this.a = bigInteger;
            this.f6070b = d;
            this.c = d3;
            this.d = d4;
            this.f6071e = bigInteger2;
        }

        public final Double b() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f6070b, aVar.f6070b) && kotlin.u.d.l.a(this.c, aVar.c) && kotlin.u.d.l.a(this.d, aVar.d) && kotlin.u.d.l.a(this.f6071e, aVar.f6071e);
        }

        public int hashCode() {
            BigInteger bigInteger = this.a;
            int iHashCode = (bigInteger == null ? 0 : bigInteger.hashCode()) * 31;
            Double d = this.f6070b;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d3 = this.c;
            int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
            Double d4 = this.d;
            int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
            BigInteger bigInteger2 = this.f6071e;
            return iHashCode4 + (bigInteger2 != null ? bigInteger2.hashCode() : 0);
        }

        public String toString() {
            return "PublishConnection(bytesSent=" + this.a + ", availableOutgoingBitrate=" + this.f6070b + ", totalRoundTripTime=" + this.c + ", currentRoundTripTime=" + this.d + ", packetsSent=" + this.f6071e + ')';
        }
    }

    /* JADX INFO: compiled from: WebrtcStats.kt */
    public static final class b extends c {
        public static final a f = new a(null);
        private static final String g = "SUBSCRIBE-CONNECTION";
        private BigInteger a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Double f6072b;
        private Double c;
        private Double d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private BigInteger f6073e;

        /* JADX INFO: compiled from: WebrtcStats.kt */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.u.d.g gVar) {
                this();
            }

            public final b a(m1 m1Var) {
                kotlin.u.d.l.e(m1Var, "subscribeInfo");
                Map<String, Object> mapB = m1Var.b();
                return new b((BigInteger) mapB.get("bytesReceived"), (Double) mapB.get("availableIncomingBitrate"), (Double) mapB.get("totalRoundTripTime"), (Double) mapB.get("currentRoundTripTime"), (BigInteger) mapB.get("packetsReceived"));
            }

            public final String b() {
                return b.g;
            }
        }

        public b(BigInteger bigInteger, Double d, Double d3, Double d4, BigInteger bigInteger2) {
            super(null);
            this.a = bigInteger;
            this.f6072b = d;
            this.c = d3;
            this.d = d4;
            this.f6073e = bigInteger2;
        }

        public final Double b() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.u.d.l.a(this.a, bVar.a) && kotlin.u.d.l.a(this.f6072b, bVar.f6072b) && kotlin.u.d.l.a(this.c, bVar.c) && kotlin.u.d.l.a(this.d, bVar.d) && kotlin.u.d.l.a(this.f6073e, bVar.f6073e);
        }

        public int hashCode() {
            BigInteger bigInteger = this.a;
            int iHashCode = (bigInteger == null ? 0 : bigInteger.hashCode()) * 31;
            Double d = this.f6072b;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d3 = this.c;
            int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
            Double d4 = this.d;
            int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
            BigInteger bigInteger2 = this.f6073e;
            return iHashCode4 + (bigInteger2 != null ? bigInteger2.hashCode() : 0);
        }

        public String toString() {
            return "SubscribeConnection(bytesReceived=" + this.a + ", availableIncomingBitrate=" + this.f6072b + ", totalRoundTripTime=" + this.c + ", currentRoundTripTime=" + this.d + ", packetsReceived=" + this.f6073e + ')';
        }
    }

    private c() {
        super(null);
    }

    public /* synthetic */ c(kotlin.u.d.g gVar) {
        this();
    }
}
