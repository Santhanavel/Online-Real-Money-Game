package live.hms.video.media.tracks;

import com.reactnativecommunity.webview.RNCWebViewManager;
import kotlin.collections.n;
import kotlin.m;
import kotlin.q;
import kotlin.u.c.l;
import kotlin.u.c.p;
import kotlinx.coroutines.o0;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;
import org.webrtc.AudioTrack;
import org.webrtc.RtpParameters;
import org.webrtc.RtpTransceiver;

/* JADX INFO: compiled from: HMSLocalAudioTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends live.hms.video.media.tracks.a implements d {
    private final live.hms.video.d.a.a i;
    private live.hms.video.signal.a j;
    private RtpTransceiver k;
    private l<? super d, q> l;
    private live.hms.video.media.settings.b m;
    private double n;

    /* JADX INFO: compiled from: HMSLocalAudioTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSLocalAudioTrack$setMute$1", f = "HMSLocalAudioTrack.kt", l = {96}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6335b;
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
            return c.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6335b;
            if (i == 0) {
                m.b(obj);
                c cVar = c.this;
                boolean z = !this.d;
                this.f6335b = 1;
                if (cVar.k(z, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            live.hms.video.signal.a aVarQ = c.this.q();
            if (aVarQ != null) {
                aVarQ.u(n.d(live.hms.video.sdk.models.k.z.h.a(c.this)));
            }
            l<d, q> lVarO = c.this.o();
            if (lVarO != null) {
                lVarO.invoke(c.this);
            }
            return q.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(live.hms.video.d.a.a aVar, AudioTrack audioTrack, live.hms.video.media.settings.b bVar, String str) {
        super(aVar, audioTrack, str);
        kotlin.u.d.l.e(aVar, "stream");
        kotlin.u.d.l.e(audioTrack, "nativeTrack");
        kotlin.u.d.l.e(bVar, "settings");
        kotlin.u.d.l.e(str, "source");
        this.i = aVar;
        this.m = bVar;
        d().c().add(this);
        audioTrack.h(bVar.e());
        this.n = bVar.e();
    }

    public final l<d, q> o() {
        return this.l;
    }

    public final live.hms.video.media.settings.b p() {
        return this.m;
    }

    public final live.hms.video.signal.a q() {
        return this.j;
    }

    @Override // live.hms.video.media.tracks.i
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public live.hms.video.d.a.a d() {
        return this.i;
    }

    public final RtpTransceiver s() {
        return this.k;
    }

    public final double t() {
        return this.n;
    }

    @Override // live.hms.video.media.tracks.a, live.hms.video.media.tracks.i
    public String toString() {
        return "HMSLocalAudioTrack{trackId=" + e() + ", isEnabled=" + g() + ", settings=" + this.m + '}';
    }

    public void u(boolean z) {
        if (h() == z) {
            return;
        }
        m(z);
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new a(z, null), 3, null);
    }

    public final void v(l<? super d, q> lVar) {
        this.l = lVar;
    }

    public final Object w(live.hms.video.media.settings.b bVar, kotlin.t.d<? super q> dVar) throws HMSException {
        if (p().b() != bVar.b()) {
            throw ErrorFactory.c.d(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "Cannot change from " + p().b() + " to " + bVar.b() + " for " + this, null, null, 12, null);
        }
        if (s() != null && bVar.c() != p().c()) {
            RtpParameters.a aVar = new RtpParameters.a(null, true, null);
            kotlin.t.j.a.b.c(bVar.c() * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
            RtpTransceiver rtpTransceiverS = s();
            kotlin.u.d.l.c(rtpTransceiverS);
            RtpParameters rtpParametersD = rtpTransceiverS.c().d();
            rtpParametersD.a.clear();
            rtpParametersD.a.add(aVar);
            RtpTransceiver rtpTransceiverS2 = s();
            kotlin.u.d.l.c(rtpTransceiverS2);
            rtpTransceiverS2.c().e(rtpParametersD);
        }
        z(bVar.e());
        this.m = bVar;
        return q.a;
    }

    public final void x(live.hms.video.signal.a aVar) {
        this.j = aVar;
    }

    public final void y(RtpTransceiver rtpTransceiver) {
        this.k = rtpTransceiver;
    }

    public final void z(double d) {
        ((AudioTrack) b()).h(d);
        this.n = d;
    }
}
