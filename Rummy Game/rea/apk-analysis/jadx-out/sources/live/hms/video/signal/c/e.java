package live.hms.video.signal.c;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: ServerConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @SerializedName("low")
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("high")
    private final long f6476b;

    public final long a() {
        return this.f6476b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.f6476b == eVar.f6476b;
    }

    public int hashCode() {
        return (defpackage.d.a(this.a) * 31) + defpackage.d.a(this.f6476b);
    }

    public String toString() {
        return "RangeLimits(low=" + this.a + ", high=" + this.f6476b + ')';
    }
}
