package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSRemovedFromRoom.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f6439b;
    private final boolean c;

    public o(String str, l lVar, boolean z) {
        kotlin.u.d.l.e(str, "reason");
        this.a = str;
        this.f6439b = lVar;
        this.c = z;
    }

    public final l a() {
        return this.f6439b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.u.d.l.a(this.a, oVar.a) && kotlin.u.d.l.a(this.f6439b, oVar.f6439b) && this.c == oVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        l lVar = this.f6439b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    public String toString() {
        return "HMSRemovedFromRoom(reason=" + this.a + ", peerWhoRemoved=" + this.f6439b + ", roomWasEnded=" + this.c + ')';
    }
}
