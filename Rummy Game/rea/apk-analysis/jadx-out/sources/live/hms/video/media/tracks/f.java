package live.hms.video.media.tracks;

import kotlin.m;
import kotlin.q;
import kotlin.u.c.p;
import kotlinx.coroutines.o0;
import org.webrtc.AudioTrack;

/* JADX INFO: compiled from: HMSRemoteAudioTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends live.hms.video.media.tracks.a {
    private final live.hms.video.d.a.c i;
    private double j;

    /* JADX INFO: compiled from: HMSRemoteAudioTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSRemoteAudioTrack$isPlaybackAllowed$1", f = "HMSRemoteAudioTrack.kt", l = {36}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6341b;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = z;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return f.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6341b;
            if (i == 0) {
                m.b(obj);
                f fVar = f.this;
                boolean z = this.d;
                this.f6341b = 1;
                if (f.super.k(z, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            return q.a;
        }
    }

    @Override // live.hms.video.media.tracks.i
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public live.hms.video.d.a.c d() {
        return this.i;
    }

    public final double q() {
        return this.j;
    }

    public boolean r() {
        return g();
    }

    public void s(boolean z) {
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new a(z, null), 3, null);
    }

    public final void t(double d) {
        ((AudioTrack) b()).h(d);
        this.j = d;
    }

    @Override // live.hms.video.media.tracks.a, live.hms.video.media.tracks.i
    public String toString() {
        return "HMSRemoteAudioTrack{trackId=" + e() + ", isEnabled=" + g() + '}';
    }
}
