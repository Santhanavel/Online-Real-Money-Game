package live.hms.video.a.d;

/* JADX INFO: compiled from: TrackDegradation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6074b;

    public d(int i, int i2) {
        this.a = i;
        this.f6074b = i2;
    }

    public static /* synthetic */ d b(d dVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dVar.a;
        }
        if ((i3 & 2) != 0) {
            i2 = dVar.f6074b;
        }
        return dVar.a(i, i2);
    }

    public final d a(int i, int i2) {
        return new d(i, i2);
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.f6074b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.f6074b == dVar.f6074b;
    }

    public int hashCode() {
        return (this.a * 31) + this.f6074b;
    }

    public String toString() {
        return "CurrentVideosToDisplay(maxVideosToDisplay=" + this.a + ", numVideosToDisplay=" + this.f6074b + ')';
    }
}
