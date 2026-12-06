package live.hms.video.sdk.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: HMSHLSConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @SerializedName("meeting_url")
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("metadata")
    private final String f6390b;

    public d(String str, String str2) {
        kotlin.u.d.l.e(str, "meetingUrl");
        kotlin.u.d.l.e(str2, "metadata");
        this.a = str;
        this.f6390b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.u.d.l.a(this.a, dVar.a) && kotlin.u.d.l.a(this.f6390b, dVar.f6390b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f6390b.hashCode();
    }

    public String toString() {
        return "HMSHLSMeetingURLVariant(meetingUrl=" + this.a + ", metadata=" + this.f6390b + ')';
    }
}
