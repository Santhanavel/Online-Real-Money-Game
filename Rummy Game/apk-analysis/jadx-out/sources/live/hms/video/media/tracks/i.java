package live.hms.video.media.tracks;

import kotlin.q;
import kotlin.u.d.l;
import org.webrtc.MediaStreamTrack;

/* JADX INFO: compiled from: HMSTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    private final live.hms.video.d.a.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaStreamTrack f6350b;
    private String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6351e;
    private boolean f;
    private boolean g;

    public i(live.hms.video.d.a.b bVar, MediaStreamTrack mediaStreamTrack, String str) {
        l.e(bVar, "stream");
        l.e(mediaStreamTrack, "nativeTrack");
        l.e(str, "source");
        this.a = bVar;
        this.f6350b = mediaStreamTrack;
        this.c = str;
        String strE = mediaStreamTrack.e();
        l.d(strE, "nativeTrack.id()");
        this.d = strE;
        this.f6351e = new String();
        this.g = this.f6350b.c();
    }

    private final void j(boolean z) {
        this.f6350b.f(z);
        this.g = z;
    }

    static /* synthetic */ Object l(i iVar, boolean z, kotlin.t.d dVar) {
        iVar.j(z);
        return q.a;
    }

    public final String a() {
        return this.f6351e;
    }

    public final MediaStreamTrack b() {
        return this.f6350b;
    }

    public final String c() {
        return this.c;
    }

    public live.hms.video.d.a.b d() {
        return this.a;
    }

    public final String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        String str = this.d;
        if (obj != null) {
            return l.a(str, ((i) obj).d);
        }
        throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSTrack");
    }

    public abstract HMSTrackType f();

    public final boolean g() {
        return this.g;
    }

    public final boolean h() {
        return this.f;
    }

    public final void i(String str) {
        l.e(str, "<set-?>");
        this.f6351e = str;
    }

    public Object k(boolean z, kotlin.t.d<? super q> dVar) {
        return l(this, z, dVar);
    }

    public final void m(boolean z) {
        this.f = z;
    }

    public final void n(String str) {
        l.e(str, "<set-?>");
        this.c = str;
    }

    public String toString() {
        return "HMSTrack(trackId=" + this.d + ", isEnabled=" + this.g + ", type=" + f() + ')';
    }
}
