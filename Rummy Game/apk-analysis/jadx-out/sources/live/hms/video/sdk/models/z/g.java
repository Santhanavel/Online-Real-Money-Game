package live.hms.video.sdk.models.z;

import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.google.gson.annotations.SerializedName;
import live.hms.video.media.codec.HMSVideoCodec;

/* JADX INFO: compiled from: VideoParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    @SerializedName("bitRate")
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("codec")
    private final HMSVideoCodec f6466b;

    @SerializedName("frameRate")
    private final int c;

    @SerializedName(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
    private final int f6467e;

    public final int a() {
        return this.a;
    }

    public final HMSVideoCodec b() {
        return this.f6466b;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.f6467e;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a == gVar.a && this.f6466b == gVar.f6466b && this.c == gVar.c && this.d == gVar.d && this.f6467e == gVar.f6467e;
    }

    public int hashCode() {
        return (((((((this.a * 31) + this.f6466b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.f6467e;
    }

    public String toString() {
        return "VideoParams(bitRate=" + this.a + ", codec=" + this.f6466b + ", frameRate=" + this.c + ", width=" + this.d + ", height=" + this.f6467e + ')';
    }
}
