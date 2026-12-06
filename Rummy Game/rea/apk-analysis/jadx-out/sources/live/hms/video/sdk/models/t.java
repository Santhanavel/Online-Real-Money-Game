package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSSpeaker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6445b;
    private final int c;
    private final live.hms.video.e.p d;

    public t(String str, String str2, int i, live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(str, "peerId");
        kotlin.u.d.l.e(str2, "trackId");
        kotlin.u.d.l.e(pVar, "sdkStore");
        this.a = str;
        this.f6445b = str2;
        this.c = i;
        this.d = pVar;
    }

    public final live.hms.video.media.tracks.i a() {
        return this.d.y(this.f6445b);
    }

    public final int b() {
        return this.c;
    }

    public final l c() {
        return this.d.q(this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.u.d.l.a(this.a, tVar.a) && kotlin.u.d.l.a(this.f6445b, tVar.f6445b) && this.c == tVar.c && kotlin.u.d.l.a(this.d, tVar.d);
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.f6445b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "PeerId: " + this.a + ", Peer: " + c() + ", TrackId: " + this.f6445b + ", Level: " + this.c;
    }
}
