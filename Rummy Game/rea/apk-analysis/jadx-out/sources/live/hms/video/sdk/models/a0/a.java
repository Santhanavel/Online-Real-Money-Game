package live.hms.video.sdk.models.a0;

import live.hms.video.media.tracks.i;
import live.hms.video.sdk.models.l;

/* JADX INFO: compiled from: HMSChangeTrackStateRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f6386b;
    private final boolean c;

    public a(i iVar, l lVar, boolean z) {
        kotlin.u.d.l.e(iVar, "track");
        this.a = iVar;
        this.f6386b = lVar;
        this.c = z;
    }

    public final boolean a() {
        return this.c;
    }

    public final l b() {
        return this.f6386b;
    }

    public final i c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f6386b, aVar.f6386b) && this.c == aVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        l lVar = this.f6386b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    public String toString() {
        return "HMSChangeTrackStateRequest(track=" + this.a + ", requestedBy=" + this.f6386b + ", mute=" + this.c + ')';
    }
}
