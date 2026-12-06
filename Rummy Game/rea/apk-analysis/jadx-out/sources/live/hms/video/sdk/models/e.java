package live.hms.video.sdk.models;

import java.util.ArrayList;

/* JADX INFO: compiled from: HMSHLSStreamingState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<f> f6391b;

    public e(boolean z, ArrayList<f> arrayList) {
        this.a = z;
        this.f6391b = arrayList;
    }

    public final boolean a() {
        return this.a;
    }

    public final ArrayList<f> b() {
        return this.f6391b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && kotlin.u.d.l.a(this.f6391b, eVar.f6391b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ArrayList<f> arrayList = this.f6391b;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public String toString() {
        return "HMSHLSStreamingState(running=" + this.a + ", variants=" + this.f6391b + ')';
    }
}
