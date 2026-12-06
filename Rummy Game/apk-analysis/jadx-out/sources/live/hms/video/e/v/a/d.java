package live.hms.video.e.v.a;

import com.google.gson.annotations.SerializedName;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Recording.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @SerializedName("enabled")
    private final Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("started_at")
    private final Long f6272b;

    public final Boolean a() {
        return this.a;
    }

    public final Long b() {
        return this.f6272b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.a(this.a, dVar.a) && l.a(this.f6272b, dVar.f6272b);
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.f6272b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "Sfu(enabled=" + this.a + ", startedAt=" + this.f6272b + ')';
    }
}
