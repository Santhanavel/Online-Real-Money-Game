package live.hms.video.sdk.models;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: HMSHLSStreamingState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    @SerializedName(PaymentConstants.URL)
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("meeting_url")
    private final String f6392b;

    @SerializedName("metadata")
    private final String c;

    @SerializedName("started_at")
    private final Long d;

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f6392b;
    }

    public final String c() {
        return this.c;
    }

    public final Long d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.u.d.l.a(this.a, fVar.a) && kotlin.u.d.l.a(this.f6392b, fVar.f6392b) && kotlin.u.d.l.a(this.c, fVar.c) && kotlin.u.d.l.a(this.d, fVar.d);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6392b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.d;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "HMSHLSVariant(hlsStreamUrl=" + ((Object) this.a) + ", meetingUrl=" + ((Object) this.f6392b) + ", metadata=" + ((Object) this.c) + ", startedAt=" + this.d + ')';
    }
}
