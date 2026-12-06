package live.hms.video.b;

import java.util.HashMap;
import kotlin.u.d.l;
import live.hms.video.sdk.models.enums.HMSAnalyticsEventLevel;

/* JADX INFO: compiled from: AnalyticsEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSAnalyticsEventLevel f6141b;
    private final boolean c;
    private final HashMap<String, Object> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6142e;

    public a(String str, HMSAnalyticsEventLevel hMSAnalyticsEventLevel, boolean z, HashMap<String, Object> map) {
        l.e(str, "name");
        l.e(hMSAnalyticsEventLevel, "level");
        l.e(map, "properties");
        this.a = str;
        this.f6141b = hMSAnalyticsEventLevel;
        this.c = z;
        this.d = map;
        this.f6142e = System.currentTimeMillis();
    }

    public final HMSAnalyticsEventLevel a() {
        return this.f6141b;
    }

    public final String b() {
        return this.a;
    }

    public final HashMap<String, Object> c() {
        return this.d;
    }

    public final long d() {
        return this.f6142e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.a, aVar.a) && this.f6141b == aVar.f6141b && this.c == aVar.c && l.a(this.d, aVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.f6141b.hashCode()) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "AnalyticsEvent(name=" + this.a + ", level=" + this.f6141b + ", includesPII=" + this.c + ", properties=" + this.d + ')';
    }
}
