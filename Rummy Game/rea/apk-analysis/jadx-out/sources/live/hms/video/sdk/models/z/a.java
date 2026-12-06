package live.hms.video.sdk.models.z;

import com.google.gson.annotations.SerializedName;
import live.hms.video.media.codec.HMSAudioCodec;

/* JADX INFO: compiled from: AudioParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @SerializedName("bitRate")
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("codec")
    private final HMSAudioCodec f6458b;

    public final int a() {
        return this.a;
    }

    public final HMSAudioCodec b() {
        return this.f6458b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.f6458b == aVar.f6458b;
    }

    public int hashCode() {
        return (this.a * 31) + this.f6458b.hashCode();
    }

    public String toString() {
        return "AudioParams(bitRate=" + this.a + ", codec=" + this.f6458b + ')';
    }
}
