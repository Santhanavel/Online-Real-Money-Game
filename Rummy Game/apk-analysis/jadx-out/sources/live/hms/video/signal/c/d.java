package live.hms.video.signal.c;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.SortedMap;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ServerConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @SerializedName("timeout")
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(PaymentConstants.URL)
    private final String f6475b;

    @SerializedName("scoreMap")
    private final SortedMap<Integer, e> c;

    public final SortedMap<Integer, e> a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    public final String c() {
        return this.f6475b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && l.a(this.f6475b, dVar.f6475b) && l.a(this.c, dVar.c);
    }

    public int hashCode() {
        return (((defpackage.d.a(this.a) * 31) + this.f6475b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "NetworkHealth(timeout=" + this.a + ", url=" + this.f6475b + ", scoreMap=" + this.c + ')';
    }
}
