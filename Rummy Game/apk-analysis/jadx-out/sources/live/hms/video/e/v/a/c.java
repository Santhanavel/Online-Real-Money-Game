package live.hms.video.e.v.a;

import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Browser;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Recording.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    @SerializedName("sfu")
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(Browser.TYPE)
    private final a f6271b;

    @SerializedName("hls")
    private final b c;

    public final a a() {
        return this.f6271b;
    }

    public final b b() {
        return this.c;
    }

    public final d c() {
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
        return l.a(this.a, cVar.a) && l.a(this.f6271b, cVar.f6271b) && l.a(this.c, cVar.c);
    }

    public int hashCode() {
        d dVar = this.a;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        a aVar = this.f6271b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        b bVar = this.c;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "Recording(sfu=" + this.a + ", browser=" + this.f6271b + ", hls=" + this.c + ')';
    }
}
