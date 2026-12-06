package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HmsHlsRecordingState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v {
    private final Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f6447b;
    private final g c;

    public v(Boolean bool, Long l, g gVar) {
        this.a = bool;
        this.f6447b = l;
        this.c = gVar;
    }

    public final g a() {
        return this.c;
    }

    public final Boolean b() {
        return this.a;
    }

    public final Long c() {
        return this.f6447b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.u.d.l.a(this.a, vVar.a) && kotlin.u.d.l.a(this.f6447b, vVar.f6447b) && kotlin.u.d.l.a(this.c, vVar.c);
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.f6447b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        g gVar = this.c;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "HmsHlsRecordingState(running=" + this.a + ", startedAt=" + this.f6447b + ", hlsRecordingConfig=" + this.c + ')';
    }

    public v(live.hms.video.e.v.a.b bVar) {
        this(bVar == null ? null : bVar.a(), bVar == null ? null : bVar.c(), bVar != null ? bVar.b() : null);
    }
}
