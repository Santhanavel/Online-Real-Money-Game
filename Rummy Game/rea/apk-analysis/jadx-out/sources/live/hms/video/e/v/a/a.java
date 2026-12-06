package live.hms.video.e.v.a;

import com.google.gson.annotations.SerializedName;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Recording.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @SerializedName("enabled")
    private final Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("started_at")
    private final Long f6269b;

    @SerializedName("stopped_at")
    private final Long c;

    public final Boolean a() {
        return this.a;
    }

    public final Long b() {
        return this.f6269b;
    }

    public final Long c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.a, aVar.a) && l.a(this.f6269b, aVar.f6269b) && l.a(this.c, aVar.c);
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.f6269b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "Browser(enabled=" + this.a + ", startedAt=" + this.f6269b + ", stoppedAt=" + this.c + ')';
    }
}
