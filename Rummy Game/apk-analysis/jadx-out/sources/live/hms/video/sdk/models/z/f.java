package live.hms.video.sdk.models.z;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.u.d.l;

/* JADX INFO: compiled from: SubscribeParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    @SerializedName("subscribeToRoles")
    private final ArrayList<String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("maxSubsBitRate")
    private final int f6465b;

    @SerializedName("subscribeDegradation")
    private final e c;

    public final int a() {
        return this.f6465b;
    }

    public final e b() {
        return this.c;
    }

    public final ArrayList<String> c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.a(this.a, fVar.a) && this.f6465b == fVar.f6465b && l.a(this.c, fVar.c);
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.f6465b) * 31;
        e eVar = this.c;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public String toString() {
        return "SubscribeParams(subscribeTo=" + this.a + ", maxSubsBitRate=" + this.f6465b + ", subscribeDegradationParam=" + this.c + ')';
    }
}
