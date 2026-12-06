package live.hms.video.a.d;

import java.math.BigInteger;
import java.util.Map;
import org.webrtc.m1;

/* JADX INFO: compiled from: WebrtcStats.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends h {
    public static final a z = new a(null);
    private final Double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f6111b;
    private final Double c;
    private final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BigInteger f6112e;
    private final String f;
    private final Double g;
    private final Long h;
    private final Double i;
    private final Double j;
    private final Integer k;
    private final Double l;
    private final Long m;
    private final Long n;
    private final Double o;
    private final Double p;
    private final Double q;
    private final Long r;
    private final Long s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Long f6113t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Long f6114u;
    private final Long v;
    private final Long w;
    private final Double x;
    private final Double y;

    /* JADX INFO: compiled from: WebrtcStats.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final o a(Map<String, Object> map, m1 m1Var, double d) {
            Map<String, Object> mapB;
            Map<String, Object> mapB2;
            Map<String, Object> mapB3;
            Map<String, Object> mapB4;
            kotlin.u.d.l.e(map, "videoStat");
            Object obj = null;
            Double dValueOf = m1Var == null ? null : Double.valueOf(m1Var.c());
            Double d3 = (Double) map.get("jitter");
            Integer num = (Integer) map.get("packetsLost");
            BigInteger bigInteger = (BigInteger) map.get("bytesReceived");
            Long l = (Long) map.get("packetsReceived");
            Long l2 = (Long) map.get("ssrc");
            Double d4 = (Double) map.get("lastPacketReceivedTimestamp");
            String str = (String) ((m1Var == null || (mapB = m1Var.b()) == null) ? null : mapB.get("trackIdentifier"));
            Double d5 = (Double) map.get("jitterBufferDelay");
            Integer num2 = (Integer) map.get("framesReceived");
            Double d6 = (Double) map.get("framesPerSecond");
            Long l3 = (Long) map.get("framesDecoded");
            Long l4 = (Long) map.get("framesDropped");
            Double d7 = (Double) map.get("totalDecodeTime");
            Double d8 = (Double) map.get("totalInterFrameDelay");
            Double d9 = (Double) map.get("totalSquaredInterFrameDelay");
            Long l5 = (Long) map.get("firCount");
            Long l6 = (Long) map.get("pliCount");
            Long l7 = (Long) map.get("nackCount");
            Long l8 = (Long) map.get("frameHeight");
            Long l9 = (Long) map.get("frameWidth");
            Long l10 = (Long) ((m1Var == null || (mapB2 = m1Var.b()) == null) ? null : mapB2.get("freezeCount"));
            Double d10 = (Double) ((m1Var == null || (mapB3 = m1Var.b()) == null) ? null : mapB3.get("totalFreezesDuration"));
            if (m1Var != null && (mapB4 = m1Var.b()) != null) {
                obj = mapB4.get("totalFramesDuration");
            }
            return new o(d3, num, Double.valueOf(d), l, bigInteger, str, dValueOf, l2, d4, d5, num2, d6, l3, l4, d7, d8, d9, l5, l6, l7, l9, l8, l10, d10, (Double) obj, null);
        }
    }

    private o(Double d, Integer num, Double d3, Long l, BigInteger bigInteger, String str, Double d4, Long l2, Double d5, Double d6, Integer num2, Double d7, Long l3, Long l4, Double d8, Double d9, Double d10, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Double d11, Double d12) {
        this.a = d;
        this.f6111b = num;
        this.c = d3;
        this.d = l;
        this.f6112e = bigInteger;
        this.f = str;
        this.g = d4;
        this.h = l2;
        this.i = d5;
        this.j = d6;
        this.k = num2;
        this.l = d7;
        this.m = l3;
        this.n = l4;
        this.o = d8;
        this.p = d9;
        this.q = d10;
        this.r = l5;
        this.s = l6;
        this.f6113t = l7;
        this.f6114u = l8;
        this.v = l9;
        this.w = l10;
        this.x = d11;
        this.y = d12;
    }

    public /* synthetic */ o(Double d, Integer num, Double d3, Long l, BigInteger bigInteger, String str, Double d4, Long l2, Double d5, Double d6, Integer num2, Double d7, Long l3, Long l4, Double d8, Double d9, Double d10, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Double d11, Double d12, kotlin.u.d.g gVar) {
        this(d, num, d3, l, bigInteger, str, d4, l2, d5, d6, num2, d7, l3, l4, d8, d9, d10, l5, l6, l7, l8, l9, l10, d11, d12);
    }

    @Override // live.hms.video.a.d.l
    public BigInteger a() {
        return this.f6112e;
    }

    @Override // live.hms.video.a.d.l
    public Double b() {
        return this.g;
    }

    @Override // live.hms.video.a.d.l
    public String c() {
        return this.f;
    }

    public final Long d() {
        return this.v;
    }

    public final Long e() {
        return this.f6114u;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.u.d.l.a(g(), oVar.g()) && kotlin.u.d.l.a(j(), oVar.j()) && kotlin.u.d.l.a(m(), oVar.m()) && kotlin.u.d.l.a(k(), oVar.k()) && kotlin.u.d.l.a(a(), oVar.a()) && kotlin.u.d.l.a(c(), oVar.c()) && kotlin.u.d.l.a(b(), oVar.b()) && kotlin.u.d.l.a(l(), oVar.l()) && kotlin.u.d.l.a(i(), oVar.i()) && kotlin.u.d.l.a(h(), oVar.h()) && kotlin.u.d.l.a(this.k, oVar.k) && kotlin.u.d.l.a(this.l, oVar.l) && kotlin.u.d.l.a(this.m, oVar.m) && kotlin.u.d.l.a(this.n, oVar.n) && kotlin.u.d.l.a(this.o, oVar.o) && kotlin.u.d.l.a(this.p, oVar.p) && kotlin.u.d.l.a(this.q, oVar.q) && kotlin.u.d.l.a(this.r, oVar.r) && kotlin.u.d.l.a(this.s, oVar.s) && kotlin.u.d.l.a(this.f6113t, oVar.f6113t) && kotlin.u.d.l.a(this.f6114u, oVar.f6114u) && kotlin.u.d.l.a(this.v, oVar.v) && kotlin.u.d.l.a(this.w, oVar.w) && kotlin.u.d.l.a(this.x, oVar.x) && kotlin.u.d.l.a(this.y, oVar.y);
    }

    public final Double f() {
        return this.l;
    }

    public Double g() {
        return this.a;
    }

    public Double h() {
        return this.j;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((g() == null ? 0 : g().hashCode()) * 31) + (j() == null ? 0 : j().hashCode())) * 31) + (m() == null ? 0 : m().hashCode())) * 31) + (k() == null ? 0 : k().hashCode())) * 31) + (a() == null ? 0 : a().hashCode())) * 31) + (c() == null ? 0 : c().hashCode())) * 31) + (b() == null ? 0 : b().hashCode())) * 31) + (l() == null ? 0 : l().hashCode())) * 31) + (i() == null ? 0 : i().hashCode())) * 31) + (h() == null ? 0 : h().hashCode())) * 31;
        Integer num = this.k;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.l;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.m;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.n;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d3 = this.o;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.p;
        int iHashCode7 = (iHashCode6 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.q;
        int iHashCode8 = (iHashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Long l3 = this.r;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.s;
        int iHashCode10 = (iHashCode9 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f6113t;
        int iHashCode11 = (iHashCode10 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.f6114u;
        int iHashCode12 = (iHashCode11 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.v;
        int iHashCode13 = (iHashCode12 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.w;
        int iHashCode14 = (iHashCode13 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Double d6 = this.x;
        int iHashCode15 = (iHashCode14 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.y;
        return iHashCode15 + (d7 != null ? d7.hashCode() : 0);
    }

    public Double i() {
        return this.i;
    }

    public Integer j() {
        return this.f6111b;
    }

    public Long k() {
        return this.d;
    }

    public Long l() {
        return this.h;
    }

    public Double m() {
        return this.c;
    }

    public String toString() {
        return "Video(jitter=" + g() + ", packetsLost=" + j() + ", timestampUs=" + m() + ", packetsReceived=" + k() + ", bytesTransported=" + a() + ", trackIdentifier=" + ((Object) c()) + ", remoteTimestamp=" + b() + ", ssrc=" + l() + ", lastPacketReceivedTimestamp=" + i() + ", jitterBufferDelay=" + h() + ", framesReceived=" + this.k + ", framesPerSecond=" + this.l + ", framesDecoded=" + this.m + ", framesDropped=" + this.n + ", totalDecodeTime=" + this.o + ", totalInterFrameDelay=" + this.p + ", totalSquaredInterFrameDelay=" + this.q + ", firCount=" + this.r + ", pliCount=" + this.s + ", nackCount=" + this.f6113t + ", frameWidth=" + this.f6114u + ", frameHeight=" + this.v + ", freezeCount=" + this.w + ", totalFreezesDuration=" + this.x + ", totalFramesDuration=" + this.y + ')';
    }
}
