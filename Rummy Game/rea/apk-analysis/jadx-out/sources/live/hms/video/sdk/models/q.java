package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSRoom.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6441b;
    private final live.hms.video.e.p c;
    private Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f6442e;
    private s f;
    private a g;
    private e h;
    private v i;
    private int j;
    private String k;

    public q(String str, String str2, live.hms.video.e.p pVar, Long l) {
        kotlin.u.d.l.e(str, "roomId");
        kotlin.u.d.l.e(str2, "name");
        kotlin.u.d.l.e(pVar, "store");
        this.a = str;
        this.f6441b = str2;
        this.c = pVar;
        this.d = l;
    }

    public final a a() {
        return this.g;
    }

    public final v b() {
        return this.i;
    }

    public final e c() {
        return this.h;
    }

    public final h d() {
        return this.c.n();
    }

    public final String e() {
        return this.f6441b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.u.d.l.a(this.a, qVar.a) && kotlin.u.d.l.a(this.f6441b, qVar.f6441b) && kotlin.u.d.l.a(this.c, qVar.c) && kotlin.u.d.l.a(this.d, qVar.d);
    }

    public final int f() {
        return this.j;
    }

    public final l[] g() {
        return this.c.s();
    }

    public final String h() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.f6441b.hashCode()) * 31) + this.c.hashCode()) * 31;
        Long l = this.d;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final r i() {
        return this.f6442e;
    }

    public final s j() {
        return this.f;
    }

    public final String k() {
        return this.k;
    }

    public final Long l() {
        return this.d;
    }

    public final void m(a aVar) {
        this.g = aVar;
    }

    public final void n(v vVar) {
        this.i = vVar;
    }

    public final void o(e eVar) {
        this.h = eVar;
    }

    public final void p(String str) {
        kotlin.u.d.l.e(str, "<set-?>");
        this.f6441b = str;
    }

    public final void q(int i) {
        this.j = i;
    }

    public final void r(String str) {
        kotlin.u.d.l.e(str, "<set-?>");
        this.a = str;
    }

    public final void s(r rVar) {
        this.f6442e = rVar;
    }

    public final void t(s sVar) {
        this.f = sVar;
    }

    public String toString() {
        return "HMSRoom(roomId=" + this.a + ", name=" + this.f6441b + ", store=" + this.c + ", startedAt=" + this.d + ')';
    }

    public final void u(String str) {
        this.k = str;
    }

    public final void v(Long l) {
        this.d = l;
    }

    public /* synthetic */ q(String str, String str2, live.hms.video.e.p pVar, Long l, int i, kotlin.u.d.g gVar) {
        this(str, str2, pVar, (i & 8) != 0 ? null : l);
    }
}
