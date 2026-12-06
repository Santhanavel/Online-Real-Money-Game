package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6387b;
    private String c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6388e;

    public b(String str, String str2, String str3, boolean z, String str4) {
        kotlin.u.d.l.e(str, "userName");
        kotlin.u.d.l.e(str2, "authtoken");
        kotlin.u.d.l.e(str3, "metadata");
        kotlin.u.d.l.e(str4, "initEndpoint");
        this.a = str;
        this.f6387b = str2;
        this.c = str3;
        this.d = z;
        this.f6388e = str4;
    }

    public final String a() {
        return this.f6387b;
    }

    public final boolean b() {
        return this.d;
    }

    public final String c() {
        return this.f6388e;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.u.d.l.a(this.a, bVar.a) && kotlin.u.d.l.a(this.f6387b, bVar.f6387b) && kotlin.u.d.l.a(this.c, bVar.c) && this.d == bVar.d && kotlin.u.d.l.a(this.f6388e, bVar.f6388e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.f6387b.hashCode()) * 31) + this.c.hashCode()) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.f6388e.hashCode();
    }

    public String toString() {
        return "HMSConfig(userName=" + this.a + ", authtoken=" + this.f6387b + ", metadata=" + this.c + ", captureNetworkQualityInPreview=" + this.d + ", initEndpoint=" + this.f6388e + ')';
    }

    public /* synthetic */ b(String str, String str2, String str3, boolean z, String str4, int i, kotlin.u.d.g gVar) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? "https://prod-init.100ms.live/init" : str4);
    }
}
