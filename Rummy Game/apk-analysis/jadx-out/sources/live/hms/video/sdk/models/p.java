package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSRoleChangeRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    private final l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final live.hms.video.sdk.models.z.b f6440b;
    private final String c;

    public p(l lVar, live.hms.video.sdk.models.z.b bVar, String str) {
        kotlin.u.d.l.e(bVar, "suggestedRole");
        kotlin.u.d.l.e(str, "token");
        this.a = lVar;
        this.f6440b = bVar;
        this.c = str;
    }

    public final l a() {
        return this.a;
    }

    public final live.hms.video.sdk.models.z.b b() {
        return this.f6440b;
    }

    public final String c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.u.d.l.a(this.a, pVar.a) && kotlin.u.d.l.a(this.f6440b, pVar.f6440b) && kotlin.u.d.l.a(this.c, pVar.c);
    }

    public int hashCode() {
        l lVar = this.a;
        return ((((lVar == null ? 0 : lVar.hashCode()) * 31) + this.f6440b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "HMSRoleChangeRequest(requestedBy=" + this.a + ", suggestedRole=" + this.f6440b + ", token=" + this.c + ')';
    }
}
