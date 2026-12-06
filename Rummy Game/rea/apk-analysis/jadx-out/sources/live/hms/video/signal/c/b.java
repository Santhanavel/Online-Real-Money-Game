package live.hms.video.signal.c;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: InitConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @SerializedName("endpoint")
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("log_level")
    private final String f6473b;

    @SerializedName("policy")
    private final String c;

    @SerializedName("rtcConfiguration")
    private final f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName(PaymentConstants.Category.CONFIG)
    private final g f6474e;

    public final String a() {
        return this.a;
    }

    public final f b() {
        return this.d;
    }

    public final g c() {
        return this.f6474e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && l.a(this.f6473b, bVar.f6473b) && l.a(this.c, bVar.c) && l.a(this.d, bVar.d) && l.a(this.f6474e, bVar.f6474e);
    }

    public int hashCode() {
        int iHashCode = ((((((this.a.hashCode() * 31) + this.f6473b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        g gVar = this.f6474e;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "InitConfig(endpoint=" + this.a + ", logLevel=" + this.f6473b + ", policy=" + this.c + ", rtcConfig=" + this.d + ", serverConfiguration=" + this.f6474e + ')';
    }
}
