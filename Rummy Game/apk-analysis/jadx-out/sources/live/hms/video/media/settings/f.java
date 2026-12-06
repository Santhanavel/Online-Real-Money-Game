package live.hms.video.media.settings;

/* JADX INFO: compiled from: HMSVideoResolution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6334b;

    public f(int i, int i2) {
        this.a = i;
        this.f6334b = i2;
    }

    public final int a() {
        return this.f6334b;
    }

    public final int b() {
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
        return this.a == fVar.a && this.f6334b == fVar.f6334b;
    }

    public int hashCode() {
        return (this.a * 31) + this.f6334b;
    }

    public String toString() {
        return "HMSVideoResolution(width=" + this.a + ", height=" + this.f6334b + ')';
    }
}
