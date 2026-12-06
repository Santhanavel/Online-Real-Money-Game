package live.hms.video.a.d;

/* JADX INFO: compiled from: SubscribeDegradationAnalyticsGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6075b;

    public e(long j, long j2) {
        this.a = j;
        this.f6075b = j2;
    }

    public static /* synthetic */ e b(e eVar, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = eVar.a;
        }
        if ((i & 2) != 0) {
            j2 = eVar.f6075b;
        }
        return eVar.a(j, j2);
    }

    public final e a(long j, long j2) {
        return new e(j, j2);
    }

    public final long c() {
        return this.f6075b;
    }

    public final long d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.f6075b == eVar.f6075b;
    }

    public int hashCode() {
        return (defpackage.d.a(this.a) * 31) + defpackage.d.a(this.f6075b);
    }

    public String toString() {
        return "DegradationEvent(eventStartTime=" + this.a + ", count=" + this.f6075b + ')';
    }
}
