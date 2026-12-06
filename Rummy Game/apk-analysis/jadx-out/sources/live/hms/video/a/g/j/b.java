package live.hms.video.a.g.j;

/* JADX INFO: compiled from: HMSNetworkObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final int a;

    public b(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a == ((b) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return "HMSNetworkQuality(downlinkQuality=" + this.a + ')';
    }
}
