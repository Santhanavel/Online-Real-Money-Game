package live.hms.video.sdk.models;

import java.util.List;

/* JADX INFO: compiled from: HMSHLSConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final List<d> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6389b;

    public c(List<d> list, g gVar) {
        kotlin.u.d.l.e(list, "meetingURLVariants");
        this.a = list;
        this.f6389b = gVar;
    }

    public final g a() {
        return this.f6389b;
    }

    public final List<d> b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.u.d.l.a(this.a, cVar.a) && kotlin.u.d.l.a(this.f6389b, cVar.f6389b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        g gVar = this.f6389b;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "HMSHLSConfig(meetingURLVariants=" + this.a + ", hmsHlsRecordingConfig=" + this.f6389b + ')';
    }
}
