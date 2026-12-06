package live.hms.video.sdk.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: HMSHLSConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    @SerializedName("single_file_per_layer")
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("hls_vod")
    private final boolean f6393b;

    public g(boolean z, boolean z2) {
        this.a = z;
        this.f6393b = z2;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.f6393b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a == gVar.a && this.f6393b == gVar.f6393b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.f6393b;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "HMSHlsRecordingConfig(singleFilePerLayer=" + this.a + ", videoOnDemand=" + this.f6393b + ')';
    }
}
