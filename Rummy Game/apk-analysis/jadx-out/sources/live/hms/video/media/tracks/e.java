package live.hms.video.media.tracks;

import androidx.recyclerview.widget.RecyclerView;
import com.reactnativecommunity.webview.RNCWebViewManager;
import kotlin.collections.n;
import kotlin.m;
import kotlin.q;
import kotlin.u.c.l;
import kotlin.u.c.p;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;
import live.hms.video.error.ErrorFactory;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import org.webrtc.RtpParameters;
import org.webrtc.RtpTransceiver;
import org.webrtc.VideoTrack;

/* JADX INFO: compiled from: HMSLocalVideoTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends k implements live.hms.video.media.tracks.d {
    private final live.hms.video.d.a.a j;
    private final live.hms.video.media.tracks.b k;
    private live.hms.video.signal.a l;
    private RtpTransceiver m;
    private l<? super live.hms.video.media.tracks.d, q> n;
    private HMSVideoTrackSettings o;

    /* JADX INFO: compiled from: HMSLocalVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSLocalVideoTrack$setMute$1", f = "HMSLocalVideoTrack.kt", l = {112}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6336b;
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
            return e.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6336b;
            if (i == 0) {
                m.b(obj);
                e eVar = e.this;
                boolean z = !this.d;
                this.f6336b = 1;
                if (eVar.k(z, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            live.hms.video.signal.a aVarV = e.this.v();
            if (aVarV != null) {
                aVarV.u(n.d(live.hms.video.sdk.models.k.z.h.a(e.this)));
            }
            Thread.sleep(100L);
            if (this.d) {
                e.this.k.stop();
            } else {
                e.this.k.start();
            }
            l<live.hms.video.media.tracks.d, q> lVarT = e.this.t();
            if (lVarT != null) {
                lVarT.invoke(e.this);
            }
            return q.a;
        }
    }

    /* JADX INFO: compiled from: HMSLocalVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSLocalVideoTrack", f = "HMSLocalVideoTrack.kt", l = {89}, m = "setSettings")
    static final class b extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6337b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6338e;

        b(kotlin.t.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f6338e |= RecyclerView.UNDEFINED_DURATION;
            return e.this.A(null, this);
        }
    }

    /* JADX INFO: compiled from: HMSLocalVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSLocalVideoTrack$stopCapturing$1", f = "HMSLocalVideoTrack.kt", l = {}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6339b;

        c(kotlin.t.d<? super c> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return e.this.new c(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6339b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(obj);
            e.this.k.stop();
            return q.a;
        }
    }

    /* JADX INFO: compiled from: HMSLocalVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSLocalVideoTrack$switchCamera$1", f = "HMSLocalVideoTrack.kt", l = {47}, m = "invokeSuspend")
    static final class d extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6340b;
        final /* synthetic */ live.hms.video.e.d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(live.hms.video.e.d dVar, kotlin.t.d<? super d> dVar2) {
            super(2, dVar2);
            this.d = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((d) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return e.this.new d(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6340b;
            if (i == 0) {
                m.b(obj);
                j jVar = (j) e.this.k;
                live.hms.video.e.d dVar = this.d;
                this.f6340b = 1;
                if (jVar.h(dVar, this) == objD) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(live.hms.video.d.a.a aVar, VideoTrack videoTrack, HMSVideoTrackSettings hMSVideoTrackSettings, live.hms.video.media.tracks.b bVar, String str) {
        super(aVar, videoTrack, str);
        kotlin.u.d.l.e(aVar, "stream");
        kotlin.u.d.l.e(videoTrack, "nativeTrack");
        kotlin.u.d.l.e(hMSVideoTrackSettings, "settings");
        kotlin.u.d.l.e(bVar, "capturer");
        kotlin.u.d.l.e(str, "source");
        this.j = aVar;
        this.k = bVar;
        this.o = hMSVideoTrackSettings;
        d().c().add(this);
        this.k.start();
    }

    public static /* synthetic */ z1 F(e eVar, live.hms.video.e.d dVar, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = null;
        }
        return eVar.E(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(HMSVideoTrackSettings hMSVideoTrackSettings, kotlin.t.d<? super q> dVar) throws Throwable {
        b bVar;
        e eVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i = bVar.f6338e;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                bVar.f6338e = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = bVar.f6338e;
        if (i2 == 0) {
            m.b(obj);
            if (u().c() != hMSVideoTrackSettings.c()) {
                throw ErrorFactory.c.d(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "Cannot change from " + u().c() + " to " + hMSVideoTrackSettings.c() + " for " + this, null, null, 12, null);
            }
            if (x() != null && (hMSVideoTrackSettings.d() != u().d() || hMSVideoTrackSettings.e() != u().e())) {
                RtpParameters.a aVar = new RtpParameters.a(null, true, null);
                kotlin.t.j.a.b.c(hMSVideoTrackSettings.d() * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
                kotlin.t.j.a.b.c(hMSVideoTrackSettings.e());
                RtpTransceiver rtpTransceiverX = x();
                kotlin.u.d.l.c(rtpTransceiverX);
                RtpParameters rtpParametersD = rtpTransceiverX.c().d();
                rtpParametersD.a.clear();
                rtpParametersD.a.add(aVar);
                RtpTransceiver rtpTransceiverX2 = x();
                kotlin.u.d.l.c(rtpTransceiverX2);
                rtpTransceiverX2.c().e(rtpParametersD);
            }
            j jVar = (j) this.k;
            bVar.a = this;
            bVar.f6337b = hMSVideoTrackSettings;
            bVar.f6338e = 1;
            if (jVar.e(hMSVideoTrackSettings, bVar) == objD) {
                return objD;
            }
            eVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hMSVideoTrackSettings = (HMSVideoTrackSettings) bVar.f6337b;
            eVar = (e) bVar.a;
            m.b(obj);
        }
        eVar.o = hMSVideoTrackSettings;
        return q.a;
    }

    public final void B(live.hms.video.signal.a aVar) {
        this.l = aVar;
    }

    public final void C(RtpTransceiver rtpTransceiver) {
        this.m = rtpTransceiver;
    }

    public final void D() {
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new c(null), 3, null);
    }

    public final z1 E(live.hms.video.e.d dVar) {
        return kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new d(dVar, null), 3, null);
    }

    public final l<live.hms.video.media.tracks.d, q> t() {
        return this.n;
    }

    @Override // live.hms.video.media.tracks.k, live.hms.video.media.tracks.i
    public String toString() {
        return "HMSLocalVideoTrack{trackId=" + e() + ", isEnabled=" + g() + ", settings=" + this.o + ", capturer=" + this.k + '}';
    }

    public final HMSVideoTrackSettings u() {
        return this.o;
    }

    public final live.hms.video.signal.a v() {
        return this.l;
    }

    @Override // live.hms.video.media.tracks.i
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public live.hms.video.d.a.a d() {
        return this.j;
    }

    public final RtpTransceiver x() {
        return this.m;
    }

    public void y(boolean z) {
        if (h() == z) {
            return;
        }
        m(z);
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new a(z, null), 3, null);
    }

    public final void z(l<? super live.hms.video.media.tracks.d, q> lVar) {
        this.n = lVar;
    }
}
