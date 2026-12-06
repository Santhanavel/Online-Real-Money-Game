package live.hms.video.a.d;

import java.math.BigInteger;
import java.util.Map;
import org.webrtc.m1;

/* JADX INFO: compiled from: WebrtcStats.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l extends r {

    /* JADX INFO: compiled from: WebrtcStats.kt */
    public static abstract class a extends l {

        /* JADX INFO: renamed from: live.hms.video.a.d.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WebrtcStats.kt */
        public static final class C0353a extends a {
            public static final C0354a f = new C0354a(null);
            private final Double a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final BigInteger f6084b;
            private final Double c;
            private final String d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Long f6085e;

            /* JADX INFO: renamed from: live.hms.video.a.d.l$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WebrtcStats.kt */
            public static final class C0354a {
                private C0354a() {
                }

                public /* synthetic */ C0354a(kotlin.u.d.g gVar) {
                    this();
                }

                public final C0353a a(Map<String, Object> map, m1 m1Var, m1 m1Var2, Double d) {
                    Map<String, Object> mapB;
                    Map<String, Object> mapB2;
                    kotlin.u.d.l.e(map, "audioStat");
                    Object obj = null;
                    Double dValueOf = m1Var == null ? null : Double.valueOf(m1Var.c());
                    Double d3 = (Double) ((m1Var2 == null || (mapB = m1Var2.b()) == null) ? null : mapB.get("currentRoundTripTime"));
                    BigInteger bigInteger = (BigInteger) map.get("bytesSent");
                    if (m1Var != null && (mapB2 = m1Var.b()) != null) {
                        obj = mapB2.get("trackIdentifier");
                    }
                    return new C0353a(d3, bigInteger, dValueOf, (String) obj, (Long) map.get("packetsSent"), null);
                }
            }

            private C0353a(Double d, BigInteger bigInteger, Double d3, String str, Long l) {
                this.a = d;
                this.f6084b = bigInteger;
                this.c = d3;
                this.d = str;
                this.f6085e = l;
            }

            public /* synthetic */ C0353a(Double d, BigInteger bigInteger, Double d3, String str, Long l, kotlin.u.d.g gVar) {
                this(d, bigInteger, d3, str, l);
            }

            @Override // live.hms.video.a.d.l
            public BigInteger a() {
                return this.f6084b;
            }

            @Override // live.hms.video.a.d.l
            public Double b() {
                return this.c;
            }

            @Override // live.hms.video.a.d.l
            public String c() {
                return this.d;
            }

            public final Long d() {
                return this.f6085e;
            }

            public final Double e() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0353a)) {
                    return false;
                }
                C0353a c0353a = (C0353a) obj;
                return kotlin.u.d.l.a(this.a, c0353a.a) && kotlin.u.d.l.a(a(), c0353a.a()) && kotlin.u.d.l.a(b(), c0353a.b()) && kotlin.u.d.l.a(c(), c0353a.c()) && kotlin.u.d.l.a(this.f6085e, c0353a.f6085e);
            }

            public int hashCode() {
                Double d = this.a;
                int iHashCode = (((((((d == null ? 0 : d.hashCode()) * 31) + (a() == null ? 0 : a().hashCode())) * 31) + (b() == null ? 0 : b().hashCode())) * 31) + (c() == null ? 0 : c().hashCode())) * 31;
                Long l = this.f6085e;
                return iHashCode + (l != null ? l.hashCode() : 0);
            }

            public String toString() {
                return "LocalAudio(roundTripTime=" + this.a + ", bytesTransported=" + a() + ", remoteTimestamp=" + b() + ", trackIdentifier=" + ((Object) c()) + ", packetsSent=" + this.f6085e + ')';
            }
        }

        /* JADX INFO: compiled from: WebrtcStats.kt */
        public static final class b extends a {
            public static final C0355a h = new C0355a(null);
            private final Double a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final BigInteger f6086b;
            private final live.hms.video.media.settings.f c;
            private final Number d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String f6087e;
            private final Double f;
            private final Long g;

            /* JADX INFO: renamed from: live.hms.video.a.d.l$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WebrtcStats.kt */
            public static final class C0355a {
                private C0355a() {
                }

                public /* synthetic */ C0355a(kotlin.u.d.g gVar) {
                    this();
                }

                public final b a(Map<String, Object> map, m1 m1Var, m1 m1Var2, Double d) {
                    Map<String, Object> mapB;
                    Map<String, Object> mapB2;
                    kotlin.u.d.l.e(map, "videoStat");
                    Long l = (Long) map.get("frameWidth");
                    Object obj = null;
                    Integer numValueOf = l == null ? null : Integer.valueOf((int) l.longValue());
                    Long l2 = (Long) map.get("frameHeight");
                    Integer numValueOf2 = l2 == null ? null : Integer.valueOf((int) l2.longValue());
                    live.hms.video.media.settings.f fVar = (numValueOf == null || numValueOf2 == null) ? null : new live.hms.video.media.settings.f(numValueOf.intValue(), numValueOf2.intValue());
                    Number number = (Number) map.get("framesPerSecond");
                    BigInteger bigInteger = (BigInteger) map.get("bytesSent");
                    Double d3 = (Double) ((m1Var2 == null || (mapB = m1Var2.b()) == null) ? null : mapB.get("currentRoundTripTime"));
                    if (m1Var != null && (mapB2 = m1Var.b()) != null) {
                        obj = mapB2.get("trackIdentifier");
                    }
                    return new b(d3, bigInteger, fVar, number, (String) obj, d, (Long) map.get("packetsSent"), null);
                }
            }

            private b(Double d, BigInteger bigInteger, live.hms.video.media.settings.f fVar, Number number, String str, Double d3, Long l) {
                this.a = d;
                this.f6086b = bigInteger;
                this.c = fVar;
                this.d = number;
                this.f6087e = str;
                this.f = d3;
                this.g = l;
            }

            public /* synthetic */ b(Double d, BigInteger bigInteger, live.hms.video.media.settings.f fVar, Number number, String str, Double d3, Long l, kotlin.u.d.g gVar) {
                this(d, bigInteger, fVar, number, str, d3, l);
            }

            @Override // live.hms.video.a.d.l
            public BigInteger a() {
                return this.f6086b;
            }

            @Override // live.hms.video.a.d.l
            public Double b() {
                return this.f;
            }

            @Override // live.hms.video.a.d.l
            public String c() {
                return this.f6087e;
            }

            public final Number d() {
                return this.d;
            }

            public final Long e() {
                return this.g;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return kotlin.u.d.l.a(this.a, bVar.a) && kotlin.u.d.l.a(a(), bVar.a()) && kotlin.u.d.l.a(this.c, bVar.c) && kotlin.u.d.l.a(this.d, bVar.d) && kotlin.u.d.l.a(c(), bVar.c()) && kotlin.u.d.l.a(b(), bVar.b()) && kotlin.u.d.l.a(this.g, bVar.g);
            }

            public final live.hms.video.media.settings.f f() {
                return this.c;
            }

            public final Double g() {
                return this.a;
            }

            public int hashCode() {
                Double d = this.a;
                int iHashCode = (((d == null ? 0 : d.hashCode()) * 31) + (a() == null ? 0 : a().hashCode())) * 31;
                live.hms.video.media.settings.f fVar = this.c;
                int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
                Number number = this.d;
                int iHashCode3 = (((((iHashCode2 + (number == null ? 0 : number.hashCode())) * 31) + (c() == null ? 0 : c().hashCode())) * 31) + (b() == null ? 0 : b().hashCode())) * 31;
                Long l = this.g;
                return iHashCode3 + (l != null ? l.hashCode() : 0);
            }

            public String toString() {
                return "LocalVideo(roundTripTime=" + this.a + ", bytesTransported=" + a() + ", resolution=" + this.c + ", frameRate=" + this.d + ", trackIdentifier=" + ((Object) c()) + ", remoteTimestamp=" + b() + ", packetsSent=" + this.g + ')';
            }
        }

        public a() {
            super(null);
        }
    }

    private l() {
        super(null);
    }

    public /* synthetic */ l(kotlin.u.d.g gVar) {
        this();
    }

    public abstract BigInteger a();

    public abstract Double b();

    public abstract String c();
}
