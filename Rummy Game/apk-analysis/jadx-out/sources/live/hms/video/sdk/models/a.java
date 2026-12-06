package live.hms.video.sdk.models;

import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HMSBrowserRecordingState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSException f6385b;
    private final Long c;
    private final Long d;

    public a(boolean z, HMSException hMSException, Long l, Long l2) {
        this.a = z;
        this.f6385b = hMSException;
        this.c = l;
        this.d = l2;
    }

    public final HMSException a() {
        return this.f6385b;
    }

    public final boolean b() {
        return this.a;
    }

    public final Long c() {
        return this.c;
    }

    public final Long d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && kotlin.u.d.l.a(this.f6385b, aVar.f6385b) && kotlin.u.d.l.a(this.c, aVar.c) && kotlin.u.d.l.a(this.d, aVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        HMSException hMSException = this.f6385b;
        int iHashCode = (i + (hMSException == null ? 0 : hMSException.hashCode())) * 31;
        Long l = this.c;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "HMSBrowserRecordingState(running=" + this.a + ", error=" + this.f6385b + ", startedAt=" + this.c + ", stoppedAt=" + this.d + ')';
    }
}
