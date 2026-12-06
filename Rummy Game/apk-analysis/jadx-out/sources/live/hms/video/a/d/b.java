package live.hms.video.a.d;

import java.math.BigInteger;
import java.util.Map;
import org.webrtc.m1;

/* JADX INFO: compiled from: WebrtcStats.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends h {
    public static final a C = new a(null);
    private final Long A;
    private final Double B;
    private final Double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f6066b;
    private final BigInteger c;
    private final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Double f6067e;
    private final Double f;
    private final String g;
    private final Long h;
    private final Double i;
    private final Boolean j;
    private final Boolean k;
    private final Double l;
    private final BigInteger m;
    private final Double n;
    private final Double o;
    private final BigInteger p;
    private final Double q;
    private final BigInteger r;
    private final BigInteger s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final BigInteger f6068t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final BigInteger f6069u;
    private final BigInteger v;
    private final BigInteger w;
    private final BigInteger x;
    private final Double y;
    private final Double z;

    /* JADX INFO: compiled from: WebrtcStats.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final b a(Map<String, Object> map, m1 m1Var, double d) {
            Map<String, Object> mapB;
            Map<String, Object> mapB2;
            Map<String, Object> mapB3;
            Map<String, Object> mapB4;
            Map<String, Object> mapB5;
            Map<String, Object> mapB6;
            Map<String, Object> mapB7;
            Map<String, Object> mapB8;
            Map<String, Object> mapB9;
            kotlin.u.d.l.e(map, "audioStat");
            Object obj = null;
            Double dValueOf = m1Var == null ? null : Double.valueOf(m1Var.c());
            Double d3 = (Double) map.get("jitter");
            Integer num = (Integer) map.get("packetsLost");
            BigInteger bigInteger = (BigInteger) map.get("bytesReceived");
            Long l = (Long) map.get("packetsReceived");
            Long l2 = (Long) map.get("ssrc");
            Double d4 = (Double) map.get("lastPacketReceivedTimestamp");
            Double d5 = (Double) map.get("jitterBufferDelay");
            BigInteger bigInteger2 = (BigInteger) map.get("jitterBufferEmittedCount");
            BigInteger bigInteger3 = (BigInteger) map.get("totalSamplesReceived");
            Double d6 = (Double) map.get("totalSamplesDuration");
            BigInteger bigInteger4 = (BigInteger) map.get("concealedSamples");
            BigInteger bigInteger5 = (BigInteger) map.get("silentConcealedSamples");
            BigInteger bigInteger6 = (BigInteger) map.get("concealmentEvents");
            BigInteger bigInteger7 = (BigInteger) map.get("insertedSamplesForDeceleration");
            BigInteger bigInteger8 = (BigInteger) map.get("removedSamplesForAcceleration");
            Double d7 = (Double) map.get("audioLevel");
            Double d8 = (Double) map.get("totalAudioEnergy");
            Boolean bool = (Boolean) ((m1Var == null || (mapB = m1Var.b()) == null) ? null : mapB.get("ended"));
            Boolean bool2 = (Boolean) ((m1Var == null || (mapB2 = m1Var.b()) == null) ? null : mapB2.get("detached"));
            String str = (String) ((m1Var == null || (mapB3 = m1Var.b()) == null) ? null : mapB3.get("trackIdentifier"));
            BigInteger bigInteger9 = (BigInteger) ((m1Var == null || (mapB4 = m1Var.b()) == null) ? null : mapB4.get("jitterBufferFlushes"));
            BigInteger bigInteger10 = (BigInteger) ((m1Var == null || (mapB5 = m1Var.b()) == null) ? null : mapB5.get("delayedPacketOutageSamples"));
            Double d9 = (Double) ((m1Var == null || (mapB6 = m1Var.b()) == null) ? null : mapB6.get("relativePacketArrivalDelay"));
            Double d10 = (Double) ((m1Var == null || (mapB7 = m1Var.b()) == null) ? null : mapB7.get("jitterBufferTargetDelay"));
            Long l3 = (Long) ((m1Var == null || (mapB8 = m1Var.b()) == null) ? null : mapB8.get("interruptionCount"));
            if (m1Var != null && (mapB9 = m1Var.b()) != null) {
                obj = mapB9.get("totalInterruptionDuration");
            }
            return new b(d3, num, bigInteger, l, dValueOf, Double.valueOf(d), str, l2, d4, bool, bool2, d5, bigInteger2, d7, d8, bigInteger3, d6, bigInteger4, bigInteger5, bigInteger6, bigInteger7, bigInteger8, bigInteger9, bigInteger10, d9, d10, l3, (Double) obj, null);
        }
    }

    private b(Double d, Integer num, BigInteger bigInteger, Long l, Double d3, Double d4, String str, Long l2, Double d5, Boolean bool, Boolean bool2, Double d6, BigInteger bigInteger2, Double d7, Double d8, BigInteger bigInteger3, Double d9, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8, BigInteger bigInteger9, BigInteger bigInteger10, Double d10, Double d11, Long l3, Double d12) {
        this.a = d;
        this.f6066b = num;
        this.c = bigInteger;
        this.d = l;
        this.f6067e = d3;
        this.f = d4;
        this.g = str;
        this.h = l2;
        this.i = d5;
        this.j = bool;
        this.k = bool2;
        this.l = d6;
        this.m = bigInteger2;
        this.n = d7;
        this.o = d8;
        this.p = bigInteger3;
        this.q = d9;
        this.r = bigInteger4;
        this.s = bigInteger5;
        this.f6068t = bigInteger6;
        this.f6069u = bigInteger7;
        this.v = bigInteger8;
        this.w = bigInteger9;
        this.x = bigInteger10;
        this.y = d10;
        this.z = d11;
        this.A = l3;
        this.B = d12;
    }

    public /* synthetic */ b(Double d, Integer num, BigInteger bigInteger, Long l, Double d3, Double d4, String str, Long l2, Double d5, Boolean bool, Boolean bool2, Double d6, BigInteger bigInteger2, Double d7, Double d8, BigInteger bigInteger3, Double d9, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8, BigInteger bigInteger9, BigInteger bigInteger10, Double d10, Double d11, Long l3, Double d12, kotlin.u.d.g gVar) {
        this(d, num, bigInteger, l, d3, d4, str, l2, d5, bool, bool2, d6, bigInteger2, d7, d8, bigInteger3, d9, bigInteger4, bigInteger5, bigInteger6, bigInteger7, bigInteger8, bigInteger9, bigInteger10, d10, d11, l3, d12);
    }

    @Override // live.hms.video.a.d.l
    public BigInteger a() {
        return this.c;
    }

    @Override // live.hms.video.a.d.l
    public Double b() {
        return this.f6067e;
    }

    @Override // live.hms.video.a.d.l
    public String c() {
        return this.g;
    }

    public Double d() {
        return this.a;
    }

    public Double e() {
        return this.l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.u.d.l.a(d(), bVar.d()) && kotlin.u.d.l.a(g(), bVar.g()) && kotlin.u.d.l.a(a(), bVar.a()) && kotlin.u.d.l.a(h(), bVar.h()) && kotlin.u.d.l.a(b(), bVar.b()) && kotlin.u.d.l.a(j(), bVar.j()) && kotlin.u.d.l.a(c(), bVar.c()) && kotlin.u.d.l.a(i(), bVar.i()) && kotlin.u.d.l.a(f(), bVar.f()) && kotlin.u.d.l.a(this.j, bVar.j) && kotlin.u.d.l.a(this.k, bVar.k) && kotlin.u.d.l.a(e(), bVar.e()) && kotlin.u.d.l.a(this.m, bVar.m) && kotlin.u.d.l.a(this.n, bVar.n) && kotlin.u.d.l.a(this.o, bVar.o) && kotlin.u.d.l.a(this.p, bVar.p) && kotlin.u.d.l.a(this.q, bVar.q) && kotlin.u.d.l.a(this.r, bVar.r) && kotlin.u.d.l.a(this.s, bVar.s) && kotlin.u.d.l.a(this.f6068t, bVar.f6068t) && kotlin.u.d.l.a(this.f6069u, bVar.f6069u) && kotlin.u.d.l.a(this.v, bVar.v) && kotlin.u.d.l.a(this.w, bVar.w) && kotlin.u.d.l.a(this.x, bVar.x) && kotlin.u.d.l.a(this.y, bVar.y) && kotlin.u.d.l.a(this.z, bVar.z) && kotlin.u.d.l.a(this.A, bVar.A) && kotlin.u.d.l.a(this.B, bVar.B);
    }

    public Double f() {
        return this.i;
    }

    public Integer g() {
        return this.f6066b;
    }

    public Long h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((d() == null ? 0 : d().hashCode()) * 31) + (g() == null ? 0 : g().hashCode())) * 31) + (a() == null ? 0 : a().hashCode())) * 31) + (h() == null ? 0 : h().hashCode())) * 31) + (b() == null ? 0 : b().hashCode())) * 31) + (j() == null ? 0 : j().hashCode())) * 31) + (c() == null ? 0 : c().hashCode())) * 31) + (i() == null ? 0 : i().hashCode())) * 31) + (f() == null ? 0 : f().hashCode())) * 31;
        Boolean bool = this.j;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.k;
        int iHashCode3 = (((iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + (e() == null ? 0 : e().hashCode())) * 31;
        BigInteger bigInteger = this.m;
        int iHashCode4 = (iHashCode3 + (bigInteger == null ? 0 : bigInteger.hashCode())) * 31;
        Double d = this.n;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d3 = this.o;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        BigInteger bigInteger2 = this.p;
        int iHashCode7 = (iHashCode6 + (bigInteger2 == null ? 0 : bigInteger2.hashCode())) * 31;
        Double d4 = this.q;
        int iHashCode8 = (iHashCode7 + (d4 == null ? 0 : d4.hashCode())) * 31;
        BigInteger bigInteger3 = this.r;
        int iHashCode9 = (iHashCode8 + (bigInteger3 == null ? 0 : bigInteger3.hashCode())) * 31;
        BigInteger bigInteger4 = this.s;
        int iHashCode10 = (iHashCode9 + (bigInteger4 == null ? 0 : bigInteger4.hashCode())) * 31;
        BigInteger bigInteger5 = this.f6068t;
        int iHashCode11 = (iHashCode10 + (bigInteger5 == null ? 0 : bigInteger5.hashCode())) * 31;
        BigInteger bigInteger6 = this.f6069u;
        int iHashCode12 = (iHashCode11 + (bigInteger6 == null ? 0 : bigInteger6.hashCode())) * 31;
        BigInteger bigInteger7 = this.v;
        int iHashCode13 = (iHashCode12 + (bigInteger7 == null ? 0 : bigInteger7.hashCode())) * 31;
        BigInteger bigInteger8 = this.w;
        int iHashCode14 = (iHashCode13 + (bigInteger8 == null ? 0 : bigInteger8.hashCode())) * 31;
        BigInteger bigInteger9 = this.x;
        int iHashCode15 = (iHashCode14 + (bigInteger9 == null ? 0 : bigInteger9.hashCode())) * 31;
        Double d5 = this.y;
        int iHashCode16 = (iHashCode15 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.z;
        int iHashCode17 = (iHashCode16 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Long l = this.A;
        int iHashCode18 = (iHashCode17 + (l == null ? 0 : l.hashCode())) * 31;
        Double d7 = this.B;
        return iHashCode18 + (d7 != null ? d7.hashCode() : 0);
    }

    public Long i() {
        return this.h;
    }

    public Double j() {
        return this.f;
    }

    public String toString() {
        return "Audio(jitter=" + d() + ", packetsLost=" + g() + ", bytesTransported=" + a() + ", packetsReceived=" + h() + ", remoteTimestamp=" + b() + ", timestampUs=" + j() + ", trackIdentifier=" + ((Object) c()) + ", ssrc=" + i() + ", lastPacketReceivedTimestamp=" + f() + ", ended=" + this.j + ", detached=" + this.k + ", jitterBufferDelay=" + e() + ", jitterBufferEmittedCount=" + this.m + ", audioLevel=" + this.n + ", totalAudioEnergy=" + this.o + ", totalSamplesReceived=" + this.p + ", totalSamplesDuration=" + this.q + ", concealedSamples=" + this.r + ", silentConcealedSamples=" + this.s + ", concealmentEvents=" + this.f6068t + ", insertedSamplesForDeceleration=" + this.f6069u + ", removedSamplesForAcceleration=" + this.v + ", jitterBufferFlushes=" + this.w + ", delayedPacketOutageSamples=" + this.x + ", relativePacketArrivalDelay=" + this.y + ", jitterBufferTargetDelay=" + this.z + ", interruptionCount=" + this.A + ", totalInterruptionDuration=" + this.B + ')';
    }
}
