package live.hms.video.sdk.models;

import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HMSServerRecordingState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSException f6444b;
    private final Long c;

    public s(boolean z, HMSException hMSException, Long l) {
        this.a = z;
        this.f6444b = hMSException;
        this.c = l;
    }

    public final HMSException a() {
        return this.f6444b;
    }

    public final boolean b() {
        return this.a;
    }

    public final Long c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.a == sVar.a && kotlin.u.d.l.a(this.f6444b, sVar.f6444b) && kotlin.u.d.l.a(this.c, sVar.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        HMSException hMSException = this.f6444b;
        int iHashCode = (i + (hMSException == null ? 0 : hMSException.hashCode())) * 31;
        Long l = this.c;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "HMSServerRecordingState(running=" + this.a + ", error=" + this.f6444b + ", startedAt=" + this.c + ')';
    }
}
