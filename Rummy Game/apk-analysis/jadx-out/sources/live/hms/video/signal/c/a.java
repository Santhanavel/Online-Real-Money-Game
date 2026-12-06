package live.hms.video.signal.c;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.u.d.l;

/* JADX INFO: compiled from: IceServer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @SerializedName("urls")
    private final ArrayList<String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("username")
    private final String f6472b;

    @SerializedName("credential")
    private final String c;

    public final String a() {
        return this.c;
    }

    public final ArrayList<String> b() {
        return this.a;
    }

    public final String c() {
        return this.f6472b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.a, aVar.a) && l.a(this.f6472b, aVar.f6472b) && l.a(this.c, aVar.c);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.f6472b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "IceServer(urls=" + this.a + ", username=" + ((Object) this.f6472b) + ", credential=" + ((Object) this.c) + ')';
    }
}
