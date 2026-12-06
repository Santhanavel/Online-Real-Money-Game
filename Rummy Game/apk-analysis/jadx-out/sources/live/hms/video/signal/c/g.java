package live.hms.video.signal.c;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ServerConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    @SerializedName("enabledFlags")
    private final List<String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("networkHealth")
    private final d f6477b;

    public final List<String> a() {
        return this.a;
    }

    public final d b() {
        return this.f6477b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.a(this.a, gVar.a) && l.a(this.f6477b, gVar.f6477b);
    }

    public int hashCode() {
        List<String> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        d dVar = this.f6477b;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    public String toString() {
        return "ServerConfiguration(enabledFlags=" + this.a + ", networkHealth=" + this.f6477b + ')';
    }
}
