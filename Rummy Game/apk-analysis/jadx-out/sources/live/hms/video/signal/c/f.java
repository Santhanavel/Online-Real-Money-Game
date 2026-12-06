package live.hms.video.signal.c;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RtcConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    @SerializedName("ice_servers")
    private final ArrayList<a> a;

    public final ArrayList<a> a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && l.a(this.a, ((f) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "RtcConfiguration(iceServers=" + this.a + ')';
    }
}
