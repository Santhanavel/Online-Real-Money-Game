package live.hms.video.sdk.models.z;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PublishParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @SerializedName("audio")
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("video")
    private final g f6463b;

    @SerializedName(PaymentConstants.Event.SCREEN)
    private final g c;

    @SerializedName("allowed")
    private final ArrayList<String> d;

    public final ArrayList<String> a() {
        return this.d;
    }

    public final a b() {
        return this.a;
    }

    public final g c() {
        return this.c;
    }

    public final g d() {
        return this.f6463b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.a(this.a, dVar.a) && l.a(this.f6463b, dVar.f6463b) && l.a(this.c, dVar.c) && l.a(this.d, dVar.d);
    }

    public int hashCode() {
        a aVar = this.a;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        g gVar = this.f6463b;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        g gVar2 = this.c;
        return ((iHashCode2 + (gVar2 != null ? gVar2.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "PublishParams(audio=" + this.a + ", video=" + this.f6463b + ", screen=" + this.c + ", allowed=" + this.d + ')';
    }
}
