package live.hms.video.sdk.models.z;

import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.Labels;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSRole.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @SerializedName("name")
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("publishParams")
    private d f6459b;

    @SerializedName("subscribeParams")
    private final f c;

    @SerializedName("permissions")
    private final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("priority")
    private final int f6460e;

    public b(String str, d dVar, f fVar, c cVar, int i) {
        l.e(str, "name");
        l.e(cVar, Labels.System.PERMISSION);
        this.a = str;
        this.f6459b = dVar;
        this.c = fVar;
        this.d = cVar;
        this.f6460e = i;
    }

    public final String a() {
        return this.a;
    }

    public final c b() {
        return this.d;
    }

    public final int c() {
        return this.f6460e;
    }

    public final d d() {
        return this.f6459b;
    }

    public final f e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && l.a(this.f6459b, bVar.f6459b) && l.a(this.c, bVar.c) && l.a(this.d, bVar.d) && this.f6460e == bVar.f6460e;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        d dVar = this.f6459b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        f fVar = this.c;
        return ((((iHashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + this.f6460e;
    }

    public String toString() {
        return "HMSRole(name=" + this.a + ", publishParams=" + this.f6459b + ", subscribeParams=" + this.c + ", permission=" + this.d + ", priority=" + this.f6460e + ')';
    }
}
