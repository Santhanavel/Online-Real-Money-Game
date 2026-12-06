package live.hms.video.media.settings;

import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: HMSRtmpVideoResolution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @SerializedName(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
    private final int f6331b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.f6331b == dVar.f6331b;
    }

    public int hashCode() {
        return (this.a * 31) + this.f6331b;
    }

    public String toString() {
        return "HMSRtmpVideoResolution(width=" + this.a + ", height=" + this.f6331b + ')';
    }
}
