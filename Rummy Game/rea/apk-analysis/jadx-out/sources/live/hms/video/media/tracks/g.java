package live.hms.video.media.tracks;

import kotlin.m;
import kotlin.u.c.p;
import kotlin.u.c.q;
import kotlin.u.d.l;
import kotlinx.coroutines.o0;
import live.hms.video.media.settings.HMSSimulcastLayer;
import live.hms.video.utils.HMSLogger;
import org.webrtc.VideoSink;

/* JADX INFO: compiled from: HMSRemoteVideoTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends k {
    private final live.hms.video.d.a.c j;
    private final q<Boolean, g, kotlin.t.d<? super Boolean>, Object> k;
    private final String l;
    private HMSSimulcastLayer m;
    private boolean n;

    /* JADX INFO: compiled from: HMSRemoteVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSRemoteVideoTrack$addSink$1", f = "HMSRemoteVideoTrack.kt", l = {73}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6342b;
        final /* synthetic */ VideoSink d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(VideoSink videoSink, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = videoSink;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return g.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6342b;
            if (i == 0) {
                m.b(obj);
                HMSLogger.a(g.this.y(), "Calling addsink");
                q qVar = g.this.k;
                Boolean boolA = kotlin.t.j.a.b.a(true);
                g gVar = g.this;
                this.f6342b = 1;
                obj = qVar.e(boolA, gVar, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (g.this.p() || zBooleanValue) {
                HMSLogger.a(g.this.y(), "NOT turning video on");
            } else {
                HMSLogger.a(g.this.y(), "Turning video on");
                g.this.A(HMSSimulcastLayer.HIGH);
            }
            g.super.o(this.d);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSRemoteVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSRemoteVideoTrack$isPlaybackAllowed$1", f = "HMSRemoteVideoTrack.kt", l = {44}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6343b;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.d = z;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return g.this.new b(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6343b;
            if (i == 0) {
                m.b(obj);
                g gVar = g.this;
                boolean z = this.d;
                this.f6343b = 1;
                if (g.super.k(z, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSRemoteVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSRemoteVideoTrack$removeSink$1", f = "HMSRemoteVideoTrack.kt", l = {90}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6344b;
        final /* synthetic */ VideoSink d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(VideoSink videoSink, kotlin.t.d<? super c> dVar) {
            super(2, dVar);
            this.d = videoSink;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return g.this.new c(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6344b;
            if (i == 0) {
                m.b(obj);
                q qVar = g.this.k;
                Boolean boolA = kotlin.t.j.a.b.a(false);
                g gVar = g.this;
                this.f6344b = 1;
                obj = qVar.e(boolA, gVar, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            if (!((Boolean) obj).booleanValue() && g.this.p()) {
                g.this.r(false);
            }
            g.this.A(HMSSimulcastLayer.NONE);
            g.super.q(this.d);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSRemoteVideoTrack.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSRemoteVideoTrack$setLayer$1", f = "HMSRemoteVideoTrack.kt", l = {99}, m = "invokeSuspend")
    static final class d extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6345b;
        final /* synthetic */ HMSSimulcastLayer d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(HMSSimulcastLayer hMSSimulcastLayer, kotlin.t.d<? super d> dVar) {
            super(2, dVar);
            this.d = hMSSimulcastLayer;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((d) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return g.this.new d(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            int i = this.f6345b;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
                return kotlin.q.a;
            }
            m.b(obj);
            live.hms.video.d.a.c cVarD = g.this.d();
            HMSSimulcastLayer hMSSimulcastLayer = this.d;
            this.f6345b = 1;
            cVarD.d(hMSSimulcastLayer, this);
            throw null;
        }
    }

    public final void A(HMSSimulcastLayer hMSSimulcastLayer) {
        l.e(hMSSimulcastLayer, "layer");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new d(hMSSimulcastLayer, null), 3, null);
        this.m = hMSSimulcastLayer;
    }

    public void B(boolean z) {
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new b(z, null), 3, null);
    }

    @Override // live.hms.video.media.tracks.k
    public void o(VideoSink videoSink) {
        l.e(videoSink, "sink");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new a(videoSink, null), 3, null);
    }

    @Override // live.hms.video.media.tracks.k
    public boolean p() {
        return this.n;
    }

    @Override // live.hms.video.media.tracks.k
    public void q(VideoSink videoSink) {
        l.e(videoSink, "sink");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new c(videoSink, null), 3, null);
    }

    @Override // live.hms.video.media.tracks.k
    public void r(boolean z) {
        if (z != this.n) {
            this.n = z;
            if (z) {
                this.m = HMSSimulcastLayer.NONE;
            } else {
                this.m = HMSSimulcastLayer.HIGH;
            }
        }
    }

    @Override // live.hms.video.media.tracks.k, live.hms.video.media.tracks.i
    public String toString() {
        return "HMSRemoteVideoTrack{trackId=" + e() + ", isEnabled=" + g() + '}';
    }

    public final HMSSimulcastLayer w() {
        return this.m;
    }

    @Override // live.hms.video.media.tracks.i
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public live.hms.video.d.a.c d() {
        return this.j;
    }

    public final String y() {
        return this.l;
    }

    public boolean z() {
        return g();
    }
}
