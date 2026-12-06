package live.hms.video.e.v.a;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;
import live.hms.video.sdk.models.g;

/* JADX INFO: compiled from: Recording.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @SerializedName("enabled")
    private final Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("started_at")
    private final Long f6270b;

    @SerializedName(PaymentConstants.Category.CONFIG)
    private final g c;

    public final Boolean a() {
        return this.a;
    }

    public final g b() {
        return this.c;
    }

    public final Long c() {
        return this.f6270b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && l.a(this.f6270b, bVar.f6270b) && l.a(this.c, bVar.c);
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.f6270b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        g gVar = this.c;
        return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "Hls(enabled=" + this.a + ", startedAt=" + this.f6270b + ", hlsRecordingConfig=" + this.c + ')';
    }
}
