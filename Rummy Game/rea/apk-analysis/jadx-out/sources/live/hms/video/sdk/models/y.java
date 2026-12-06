package live.hms.video.sdk.models;

import com.google.gson.annotations.SerializedName;
import kotlin.NoWhenBranchMatchedException;
import live.hms.video.media.settings.HMSSimulcastLayer;

/* JADX INFO: compiled from: TrackForLayerUpdate.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y {

    @SerializedName("expected_layer")
    private final Layer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("current_layer")
    private final Layer f6457b;

    @SerializedName("track_id")
    private final String c;

    /* JADX INFO: compiled from: TrackForLayerUpdate.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Layer.values().length];
            iArr[Layer.none.ordinal()] = 1;
            iArr[Layer.low.ordinal()] = 2;
            iArr[Layer.medium.ordinal()] = 3;
            iArr[Layer.high.ordinal()] = 4;
            a = iArr;
        }
    }

    private final HMSSimulcastLayer b(Layer layer) {
        int i = a.a[layer.ordinal()];
        if (i == 1) {
            return HMSSimulcastLayer.NONE;
        }
        if (i == 2) {
            return HMSSimulcastLayer.LOW;
        }
        if (i == 3) {
            return HMSSimulcastLayer.MEDIUM;
        }
        if (i == 4) {
            return HMSSimulcastLayer.HIGH;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final HMSSimulcastLayer a() {
        return b(this.f6457b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.a == yVar.a && this.f6457b == yVar.f6457b && kotlin.u.d.l.a(this.c, yVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6457b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "TrackForLayerUpdate(expectedLayer=" + this.a + ", currentLayer=" + this.f6457b + ", trackId=" + this.c + ')';
    }
}
