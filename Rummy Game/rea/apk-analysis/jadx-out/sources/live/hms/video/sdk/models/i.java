package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6394b;
    private final j c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l f6395e;

    public i(String str, String str2, j jVar, long j, l lVar) {
        kotlin.u.d.l.e(str, "message");
        kotlin.u.d.l.e(str2, "type");
        kotlin.u.d.l.e(jVar, "recipient");
        kotlin.u.d.l.e(lVar, "sender");
        this.a = str;
        this.f6394b = str2;
        this.c = jVar;
        this.d = j;
        this.f6395e = lVar;
    }

    public final String a() {
        return this.a;
    }

    public final j b() {
        return this.c;
    }

    public final l c() {
        return this.f6395e;
    }

    public final long d() {
        return this.d;
    }

    public final String e() {
        return this.f6394b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.u.d.l.a(this.a, iVar.a) && kotlin.u.d.l.a(this.f6394b, iVar.f6394b) && kotlin.u.d.l.a(this.c, iVar.c) && this.d == iVar.d && kotlin.u.d.l.a(this.f6395e, iVar.f6395e);
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.f6394b.hashCode()) * 31) + this.c.hashCode()) * 31) + defpackage.d.a(this.d)) * 31) + this.f6395e.hashCode();
    }

    public String toString() {
        return "HMSMessage(message=" + this.a + ", type=" + this.f6394b + ", recipient=" + this.c + ", serverReceiveTime=" + this.d + ", sender=" + this.f6395e + ')';
    }

    public /* synthetic */ i(String str, String str2, j jVar, long j, l lVar, int i, kotlin.u.d.g gVar) {
        this(str, str2, (i & 4) != 0 ? new j(null, null, null, 7, null) : jVar, j, lVar);
    }
}
