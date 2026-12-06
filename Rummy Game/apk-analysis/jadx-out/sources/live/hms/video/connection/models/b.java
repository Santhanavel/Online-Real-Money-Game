package live.hms.video.connection.models;

import com.google.gson.annotations.SerializedName;
import kotlin.u.d.l;
import org.webrtc.IceCandidate;

/* JADX INFO: compiled from: HMSIceCandidate.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @SerializedName("candidate")
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("sdpMLineIndex")
    private final int f6151b;

    @SerializedName("sdpMid")
    private final String c;

    public final IceCandidate a() {
        return new IceCandidate(this.c, this.f6151b, this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && this.f6151b == bVar.f6151b && l.a(this.c, bVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6151b) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "HMSIceCandidate(candidate=" + this.a + ", sdpMLineIndex=" + this.f6151b + ", sdpMid=" + this.c + ')';
    }
}
