package live.hms.video.sdk.models.z;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: SubscribeDegradationParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @SerializedName("packetLossThreshold")
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("degradeGracePeriodSeconds")
    private final long f6464b;

    @SerializedName("recoverGracePeriodSeconds")
    private final long c;

    public final long a() {
        return this.f6464b;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final boolean d() {
        return (this.a == 0 || this.f6464b == 0 || this.c == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.f6464b == eVar.f6464b && this.c == eVar.c;
    }

    public int hashCode() {
        return (((defpackage.d.a(this.a) * 31) + defpackage.d.a(this.f6464b)) * 31) + defpackage.d.a(this.c);
    }

    public String toString() {
        return "SubscribeDegradationParams(packetLossThreshold=" + this.a + ", degradeGracePeriodSeconds=" + this.f6464b + ", recoverGracePeriodSeconds=" + this.c + ')';
    }
}
