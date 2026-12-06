package live.hms.video.f;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.google.logging.type.LogSeverity;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z2;
import live.hms.video.connection.models.HMSConnectionRole;
import live.hms.video.connection.models.HMSSessionDescription;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSAction;
import live.hms.video.error.HMSException;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.models.EVENT_TYPE;
import live.hms.video.sdk.models.enums.HMSAnalyticsEventLevel;
import live.hms.video.sdk.models.enums.RetrySchedulerState;
import live.hms.video.transport.models.TransportFailureCategory;
import live.hms.video.transport.models.TransportState;
import live.hms.video.utils.HMSLogger;
import org.webrtc.AudioTrack;
import org.webrtc.IceCandidate;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.RtpTransceiver;
import org.webrtc.SessionDescription;
import org.webrtc.VideoTrack;
import org.webrtc.n1;

/* JADX INFO: compiled from: HMSTransport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements live.hms.video.f.b {
    private final live.hms.video.f.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final live.hms.video.a.h.c f6275b;
    private live.hms.video.transport.models.a c;
    private live.hms.video.sdk.models.w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6276e;
    private live.hms.video.a.f.a f;
    private live.hms.video.a.h.a g;
    private TransportState h;
    private final live.hms.video.b.c i;
    private ArrayList<live.hms.video.media.tracks.i> j;
    private live.hms.video.media.tracks.i k;
    private live.hms.video.signal.c.b l;
    private MediaStream m;
    private live.hms.video.d.a.a n;
    private final HashMap<String, live.hms.video.transport.models.c> o;
    private final live.hms.video.f.d p;
    private final kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> q;
    private final kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> r;
    private final u s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final live.hms.video.signal.a f6277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o f6278u;
    private final w v;

    /* JADX INFO: renamed from: live.hms.video.f.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSTransport.kt */
    public /* synthetic */ class C0374a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSTrackType.values().length];
            iArr[HMSTrackType.AUDIO.ordinal()] = 1;
            iArr[HMSTrackType.VIDEO.ordinal()] = 2;
            a = iArr;
            int[] iArr2 = new int[HMSConnectionRole.values().length];
            iArr2[HMSConnectionRole.PUBLISH.ordinal()] = 1;
            iArr2[HMSConnectionRole.SUBSCRIBE.ordinal()] = 2;
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {946}, m = "unpublishScreenshare")
    static final class a0 extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6279b;
        int d;

        a0(kotlin.t.d<? super a0> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6279b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.m(this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {612, 625}, m = "connect")
    static final class b extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6280b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f6281e;
        int g;

        b(kotlin.t.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6281e = obj;
            this.g |= RecyclerView.UNDEFINED_DURATION;
            return a.this.z(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$connect$task$1", f = "HMSTransport.kt", l = {618}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6282b;
        int c;
        final /* synthetic */ kotlin.u.d.x<live.hms.video.signal.c.b> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f6283e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.u.d.x<live.hms.video.signal.c.b> xVar, a aVar, String str, String str2, String str3, kotlin.t.d<? super c> dVar) {
            super(1, dVar);
            this.d = xVar;
            this.f6283e = aVar;
            this.f = str;
            this.g = str2;
            this.h = str3;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super Boolean> dVar) {
            return ((c) create(dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(kotlin.t.d<?> dVar) {
            return new c(this.d, this.f6283e, this.f, this.g, this.h, dVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Exception {
            kotlin.u.d.x<live.hms.video.signal.c.b> xVar;
            T t2;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.c;
            if (i == 0) {
                kotlin.m.b(obj);
                kotlin.u.d.x<live.hms.video.signal.c.b> xVar2 = this.d;
                a aVar = this.f6283e;
                String str = this.f;
                String str2 = this.g;
                String str3 = this.h;
                this.f6282b = xVar2;
                this.c = 1;
                Object objV = aVar.V(str, str2, str3, this);
                if (objV == objD) {
                    return objD;
                }
                xVar = xVar2;
                t2 = objV;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xVar = (kotlin.u.d.x) this.f6282b;
                kotlin.m.b(obj);
                t2 = obj;
            }
            xVar.a = t2;
            return kotlin.t.j.a.b.a(true);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    /* synthetic */ class d extends kotlin.u.d.j implements kotlin.u.c.a<kotlin.q> {
        d(live.hms.video.f.c cVar) {
            super(0, cVar, live.hms.video.f.c.class, "onStopScreenshare", "onStopScreenshare()V", 0);
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ kotlin.q c() {
            m();
            return kotlin.q.a;
        }

        public final void m() {
            ((live.hms.video.f.c) this.f5852b).b();
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {566, 576}, m = "internalConnect")
    static final class e extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6284b;
        Object c;
        /* synthetic */ Object d;
        int f;

        e(kotlin.t.d<? super e> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= RecyclerView.UNDEFINED_DURATION;
            return a.this.V(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {425, 426, 428, 435}, m = "internalJoin")
    static final class f extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6286b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6287e;
        Object f;
        Object g;
        boolean h;
        /* synthetic */ Object i;
        int k;

        f(kotlin.t.d<? super f> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.i = obj;
            this.k |= RecyclerView.UNDEFINED_DURATION;
            return a.this.W(null, null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {704, 717, 736}, m = "join")
    static final class g extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6288b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6289e;
        Object f;
        boolean g;
        /* synthetic */ Object h;
        int j;

        g(kotlin.t.d<? super g> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.h = obj;
            this.j |= RecyclerView.UNDEFINED_DURATION;
            return a.this.w(null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$join$task$1", f = "HMSTransport.kt", l = {730}, m = "invokeSuspend")
    static final class h extends kotlin.t.j.a.k implements kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6290b;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f6291e;
        final /* synthetic */ live.hms.video.connection.models.a f;
        final /* synthetic */ boolean g;
        final /* synthetic */ MediaConstraints h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, String str2, live.hms.video.connection.models.a aVar, boolean z, MediaConstraints mediaConstraints, kotlin.t.d<? super h> dVar) {
            super(1, dVar);
            this.d = str;
            this.f6291e = str2;
            this.f = aVar;
            this.g = z;
            this.h = mediaConstraints;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super Boolean> dVar) {
            return ((h) create(dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(kotlin.t.d<?> dVar) {
            return a.this.new h(this.d, this.f6291e, this.f, this.g, this.h, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6290b;
            if (i == 0) {
                kotlin.m.b(obj);
                a aVar = a.this;
                String str = this.d;
                String str2 = this.f6291e;
                live.hms.video.connection.models.a aVar2 = this.f;
                boolean z = this.g;
                MediaConstraints mediaConstraints = this.h;
                this.f6290b = 1;
                if (aVar.W(str, str2, aVar2, z, mediaConstraints, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.t.j.a.b.a(true);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {LogSeverity.EMERGENCY_VALUE, 801}, m = "leave")
    static final class i extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6292b;
        int d;

        i(kotlin.t.d<? super i> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6292b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.g(this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {376, 377, 384, 385}, m = "performPublishRenegotiation")
    static final class j extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6293b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6294e;
        /* synthetic */ Object f;
        int h;

        j(kotlin.t.d<? super j> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= RecyclerView.UNDEFINED_DURATION;
            return a.this.X(null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {478}, m = "publish")
    static final class k extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6295b;
        Object c;
        /* synthetic */ Object d;
        int f;

        k(kotlin.t.d<? super k> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= RecyclerView.UNDEFINED_DURATION;
            return a.this.Y(null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    /* synthetic */ class l extends kotlin.u.d.j implements kotlin.u.c.l<live.hms.video.media.tracks.d, kotlin.q> {
        l(live.hms.video.f.c cVar) {
            super(1, cVar, live.hms.video.f.c.class, "onTrackMuteChange", "onTrackMuteChange(Llive/hms/video/media/tracks/HMSLocalTrack;)V", 0);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(live.hms.video.media.tracks.d dVar) {
            m(dVar);
            return kotlin.q.a;
        }

        public final void m(live.hms.video.media.tracks.d dVar) {
            kotlin.u.d.l.e(dVar, "p0");
            ((live.hms.video.f.c) this.f5852b).c(dVar);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    /* synthetic */ class m extends kotlin.u.d.j implements kotlin.u.c.l<live.hms.video.media.tracks.d, kotlin.q> {
        m(live.hms.video.f.c cVar) {
            super(1, cVar, live.hms.video.f.c.class, "onTrackMuteChange", "onTrackMuteChange(Llive/hms/video/media/tracks/HMSLocalTrack;)V", 0);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(live.hms.video.media.tracks.d dVar) {
            m(dVar);
            return kotlin.q.a;
        }

        public final void m(live.hms.video.media.tracks.d dVar) {
            kotlin.u.d.l.e(dVar, "p0");
            ((live.hms.video.f.c) this.f5852b).c(dVar);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {925}, m = "publish")
    static final class n extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6297b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6298e;
        int f;
        /* synthetic */ Object g;
        int i;

        n(kotlin.t.d<? super n> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.i |= RecyclerView.UNDEFINED_DURATION;
            return a.this.A(null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    public static final class o implements live.hms.video.a.f.b {
        o(a aVar) {
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$retryPublishIceFailedTask$1", f = "HMSTransport.kt", l = {142, 143}, m = "invokeSuspend")
    static final class p extends kotlin.t.j.a.k implements kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6299b;
        int c;

        p(kotlin.t.d<? super p> dVar) {
            super(1, dVar);
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super Boolean> dVar) {
            return ((p) create(dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(kotlin.t.d<?> dVar) {
            return a.this.new p(dVar);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x006e A[RETURN] */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.w wVarB;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.c;
            if (i == 0) {
                kotlin.m.b(obj);
                live.hms.video.a.f.a aVar = a.this.f;
                if (aVar == null) {
                    kotlin.u.d.l.q("publishConnection");
                    throw null;
                }
                if (aVar.h() != PeerConnection.IceConnectionState.CONNECTED) {
                    wVarB = kotlinx.coroutines.y.b(null, 1, null);
                    a.this.o.put("publish-renegotiation-callback", new live.hms.video.transport.models.c(wVarB, HMSAction.RestartIce, null, 4, null));
                    a aVar2 = a.this;
                    MediaConstraints mediaConstraintsB = live.hms.video.c.g.a.b();
                    this.f6299b = wVarB;
                    this.c = 1;
                    if (aVar2.X(mediaConstraintsB, this) == objD) {
                        return objD;
                    }
                    this.f6299b = null;
                    this.c = 2;
                    if (wVarB.s(this) == objD) {
                        return objD;
                    }
                }
            } else if (i == 1) {
                wVarB = (kotlinx.coroutines.w) this.f6299b;
                kotlin.m.b(obj);
                this.f6299b = null;
                this.c = 2;
                if (wVarB.s(this) == objD) {
                    return objD;
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.t.j.a.b.a(true);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    static final class q extends kotlin.u.d.m implements kotlin.u.c.p<TransportState, HMSException, kotlin.q> {
        q() {
            super(2);
        }

        public final void a(TransportState transportState, HMSException hMSException) {
            kotlin.u.d.l.e(transportState, "state");
            a.this.a0(transportState);
            a.this.a.e(transportState, hMSException);
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ kotlin.q l(TransportState transportState, HMSException hMSException) {
            a(transportState, hMSException);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$retrySignalDisconnectTask$1", f = "HMSTransport.kt", l = {158, 160, 172}, m = "invokeSuspend")
    static final class r extends kotlin.t.j.a.k implements kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6300b;
        int c;

        r(kotlin.t.d<? super r> dVar) {
            super(1, dVar);
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super Boolean> dVar) {
            return ((r) create(dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(kotlin.t.d<?> dVar) {
            return a.this.new r(dVar);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x007c  */
        /* JADX WARN: Code duplicated, block: B:33:0x0084  */
        /* JADX WARN: Code duplicated, block: B:35:0x008c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:36:0x008e  */
        /* JADX WARN: Code duplicated, block: B:38:0x009c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Exception {
            int i;
            live.hms.video.a.f.a aVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = this.c;
            try {
                if (i2 == 0) {
                    kotlin.m.b(obj);
                    if (a.this.f6277t.isConnected()) {
                        i = 1;
                    } else {
                        live.hms.video.signal.a aVar2 = a.this.f6277t;
                        this.f6300b = 1;
                        this.c = 1;
                        if (aVar2.n(this) == objD) {
                            return objD;
                        }
                        i = 1;
                    }
                    if (a.this.f != null) {
                        aVar = a.this.f;
                        if (aVar == null) {
                            kotlin.u.d.l.q("publishConnection");
                            throw null;
                        }
                        if (aVar.h() != PeerConnection.IceConnectionState.CLOSED) {
                            if (i != 0) {
                                kotlin.u.c.l lVar = a.this.q;
                                this.c = 3;
                                obj = lVar.invoke(this);
                                if (obj == objD) {
                                    return objD;
                                }
                                if (((Boolean) obj).booleanValue()) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                            } else {
                                i = 0;
                            }
                        }
                    }
                    return kotlin.t.j.a.b.a(i != 0);
                }
                if (i2 == 1) {
                    i = this.f6300b;
                    kotlin.m.b(obj);
                } else {
                    if (i2 == 2) {
                        i = this.f6300b;
                        kotlin.m.b(obj);
                        if (a.this.f != null) {
                            aVar = a.this.f;
                            if (aVar == null) {
                                kotlin.u.d.l.q("publishConnection");
                                throw null;
                            }
                            if (aVar.h() != PeerConnection.IceConnectionState.CLOSED) {
                                if (i != 0) {
                                    kotlin.u.c.l lVar2 = a.this.q;
                                    this.c = 3;
                                    obj = lVar2.invoke(this);
                                    if (obj == objD) {
                                        return objD;
                                    }
                                } else {
                                    i = 0;
                                }
                            }
                        }
                        return kotlin.t.j.a.b.a(i != 0);
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    i = 1;
                } else {
                    i = 0;
                }
                return kotlin.t.j.a.b.a(i != 0);
                live.hms.video.transport.models.a aVar3 = a.this.c;
                kotlin.u.d.l.c(aVar3);
                a aVar4 = a.this;
                String strC = aVar3.c();
                String strA = aVar3.a();
                String strB = aVar3.b();
                this.f6300b = i;
                this.c = 2;
                obj = aVar4.V(strC, strA, strB, this);
                if (obj == objD) {
                    return objD;
                }
            } catch (HMSException unused) {
                i = 0;
            }
            if (a.this.f != null) {
                aVar = a.this.f;
                if (aVar == null) {
                    kotlin.u.d.l.q("publishConnection");
                    throw null;
                }
                if (aVar.h() != PeerConnection.IceConnectionState.CLOSED) {
                    if (i != 0) {
                        kotlin.u.c.l lVar3 = a.this.q;
                        this.c = 3;
                        obj = lVar3.invoke(this);
                        if (obj == objD) {
                            return objD;
                        }
                        if (((Boolean) obj).booleanValue()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                }
            }
            return kotlin.t.j.a.b.a(i != 0);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$retrySubscribeIceFailedTask$1", f = "HMSTransport.kt", l = {LogSeverity.INFO_VALUE}, m = "invokeSuspend")
    static final class s extends kotlin.t.j.a.k implements kotlin.u.c.l<kotlin.t.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6301b;
        int c;

        /* JADX INFO: renamed from: live.hms.video.f.a$s$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSTransport.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$retrySubscribeIceFailedTask$1$1", f = "HMSTransport.kt", l = {LogSeverity.INFO_VALUE}, m = "invokeSuspend")
        static final class C0375a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super Boolean>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6302b;
            final /* synthetic */ kotlinx.coroutines.w<Boolean> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0375a(kotlinx.coroutines.w<Boolean> wVar, kotlin.t.d<? super C0375a> dVar) {
                super(2, dVar);
                this.c = wVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(o0 o0Var, kotlin.t.d<? super Boolean> dVar) {
                return ((C0375a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new C0375a(this.c, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6302b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    kotlinx.coroutines.w<Boolean> wVar = this.c;
                    this.f6302b = 1;
                    obj = wVar.s(this);
                    if (obj == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return obj;
            }
        }

        s(kotlin.t.d<? super s> dVar) {
            super(1, dVar);
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlin.t.d<? super Boolean> dVar) {
            return ((s) create(dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(kotlin.t.d<?> dVar) {
            return a.this.new s(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = this.c;
            try {
                if (i2 == 0) {
                    kotlin.m.b(obj);
                    HMSLogger hMSLogger = HMSLogger.a;
                    live.hms.video.a.h.a aVar = a.this.g;
                    if (aVar == null) {
                        kotlin.u.d.l.q("subscribeConnection");
                        throw null;
                    }
                    hMSLogger.n("HMSTransport", kotlin.u.d.l.l("retrySubscribeIceFailedTask: Subscribe IceState=", aVar.h()));
                    live.hms.video.a.h.a aVar2 = a.this.g;
                    if (aVar2 == null) {
                        kotlin.u.d.l.q("subscribeConnection");
                        throw null;
                    }
                    if (aVar2.h() != PeerConnection.IceConnectionState.CONNECTED) {
                        kotlinx.coroutines.w wVarB = kotlinx.coroutines.y.b(null, 1, null);
                        a.this.o.put("subscribe-renegotiation-callback", new live.hms.video.transport.models.c(wVarB, HMSAction.RestartIce, null, 4, null));
                        C0375a c0375a = new C0375a(wVarB, null);
                        this.f6301b = 1;
                        this.c = 1;
                        if (z2.c(60000L, c0375a, this) == objD) {
                            return objD;
                        }
                    }
                    i = 1;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.f6301b;
                    kotlin.m.b(obj);
                }
            } catch (TimeoutCancellationException unused) {
                a.this.o.remove("subscribe-renegotiation-callback");
                i = 0;
            }
            return kotlin.t.j.a.b.a(i != 0);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {655}, m = "scheduleRetry")
    static final class t extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6303b;
        int d;

        t(kotlin.t.d<? super t> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6303b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.Z(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    public static final class u implements live.hms.video.signal.b {

        /* JADX INFO: renamed from: live.hms.video.f.a$u$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSTransport.kt */
        public /* synthetic */ class C0376a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[HMSConnectionRole.values().length];
                iArr[HMSConnectionRole.PUBLISH.ordinal()] = 1;
                iArr[HMSConnectionRole.SUBSCRIBE.ordinal()] = 2;
                a = iArr;
            }
        }

        /* JADX INFO: compiled from: HMSTransport.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$signalObserver$1$onFailure$1", f = "HMSTransport.kt", l = {305}, m = "invokeSuspend")
        static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6304b;
            final /* synthetic */ a c;
            final /* synthetic */ HMSException d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar, HMSException hMSException, kotlin.t.d<? super b> dVar) {
                super(2, dVar);
                this.c = aVar;
                this.d = hMSException;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new b(this.c, this.d, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6304b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.d dVar = this.c.p;
                    TransportFailureCategory transportFailureCategory = TransportFailureCategory.SignalDisconnect;
                    HMSException hMSException = this.d;
                    kotlin.u.c.l lVar = this.c.r;
                    this.f6304b = 1;
                    if (dVar.f(transportFailureCategory, hMSException, true, lVar, (16 & 16) != 0 ? 60000L : 0L, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return kotlin.q.a;
            }
        }

        /* JADX INFO: compiled from: HMSTransport.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$signalObserver$1", f = "HMSTransport.kt", l = {225, 231, 232}, m = "onOffer")
        static final class c extends kotlin.t.j.a.d {
            Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6305b;
            Object c;
            Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f6306e;
            int g;

            c(kotlin.t.d<? super c> dVar) {
                super(dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.f6306e = obj;
                this.g |= RecyclerView.UNDEFINED_DURATION;
                return u.this.e(null, this);
            }
        }

        /* JADX INFO: compiled from: HMSTransport.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$signalObserver$1$onServerError$1", f = "HMSTransport.kt", l = {296}, m = "invokeSuspend")
        static final class d extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6307b;
            final /* synthetic */ a c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(a aVar, kotlin.t.d<? super d> dVar) {
                super(2, dVar);
                this.c = aVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((d) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new d(this.c, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6307b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    a aVar = this.c;
                    this.f6307b = 1;
                    if (aVar.g(this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return kotlin.q.a;
            }
        }

        u() {
        }

        @Override // live.hms.video.signal.b
        public void a(JsonObject jsonObject) {
            kotlin.u.d.l.e(jsonObject, "message");
            if (!a.this.f6276e && a.this.U() != TransportState.Disconnected && a.this.U() != TransportState.Failed) {
                a.this.a.a(jsonObject);
                return;
            }
            HMSLogger.a.o("HMSTransport", "Ignoring " + jsonObject + " as leave in progress");
        }

        @Override // live.hms.video.signal.b
        public void b(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            if (hMSException.b() == 41001) {
                kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new d(a.this, null), 3, null);
            }
            a.this.a.e(TransportState.Failed, hMSException);
        }

        @Override // live.hms.video.signal.b
        public void c(live.hms.video.connection.models.c cVar) {
            live.hms.video.a.b bVar;
            kotlin.u.d.l.e(cVar, "trickle");
            int i = C0376a.a[cVar.b().ordinal()];
            if (i == 1) {
                bVar = a.this.f;
                if (bVar == null) {
                    kotlin.u.d.l.q("publishConnection");
                    throw null;
                }
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar = a.this.g;
                if (bVar == null) {
                    kotlin.u.d.l.q("subscribeConnection");
                    throw null;
                }
            }
            if (bVar.j() != null) {
                HMSLogger.a("HMSTransport", "[role=" + bVar.k() + "] Adding ice-candidate=" + cVar.a());
                bVar.a(cVar.a().a());
                return;
            }
            HMSLogger.a("HMSTransport", "[role=" + bVar.k() + "] Queuing ice-candidate=" + cVar.a());
            bVar.g().add(cVar.a().a());
        }

        @Override // live.hms.video.signal.b
        public void d(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "exception");
            a.this.v().g(a.this.f6277t);
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new b(a.this, hMSException, null), 3, null);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x0117 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x0118  */
        /* JADX WARN: Code duplicated, block: B:58:0x0148  */
        /* JADX WARN: Code duplicated, block: B:60:0x0152  */
        /* JADX WARN: Code duplicated, block: B:62:0x015e  */
        /* JADX WARN: Code duplicated, block: B:65:0x0171  */
        /* JADX WARN: Code duplicated, block: B:68:0x018f  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        @Override // live.hms.video.signal.b
        public Object e(HMSSessionDescription hMSSessionDescription, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            c cVar;
            Exception exc;
            u uVar;
            live.hms.video.a.h.a aVar;
            u uVar2;
            live.hms.video.a.h.a aVar2;
            live.hms.video.a.h.a aVar3;
            u uVar3;
            SessionDescription sessionDescription;
            SessionDescription sessionDescription2;
            HMSException hMSExceptionN;
            live.hms.video.transport.models.c cVar2;
            kotlinx.coroutines.w<Boolean> wVarA;
            String message;
            if (dVar instanceof c) {
                cVar = (c) dVar;
                int i = cVar.g;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    cVar.g = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    cVar = new c(dVar);
                }
            } else {
                cVar = new c(dVar);
            }
            Object objE = cVar.f6306e;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = cVar.g;
            if (i2 == 0) {
                kotlin.m.b(objE);
                HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation START ⏰");
                try {
                    aVar = a.this.g;
                    if (aVar == null) {
                        kotlin.u.d.l.q("subscribeConnection");
                        throw null;
                    }
                    SessionDescription sessionDescriptionB = hMSSessionDescription.b();
                    cVar.a = this;
                    cVar.f6305b = aVar;
                    cVar.c = aVar;
                    cVar.g = 1;
                    if (aVar.q(sessionDescriptionB, cVar) == objD) {
                        return objD;
                    }
                    uVar2 = this;
                    aVar2 = aVar;
                } catch (Exception e2) {
                    exc = e2;
                    uVar = this;
                    HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation FAILED ❌");
                    a.this.a0(TransportState.Failed);
                    if (exc instanceof HMSException) {
                        hMSExceptionN = (HMSException) exc;
                    } else {
                        ErrorFactory.a aVar4 = ErrorFactory.a.a;
                        ErrorFactory.Action action = ErrorFactory.Action.SUBSCRIBE;
                        message = exc.getMessage();
                        if (message == null) {
                            message = "Renegotiation with offer received from server failed";
                        }
                        hMSExceptionN = ErrorFactory.a.n(aVar4, action, message, exc, null, 8, null);
                    }
                    cVar2 = (live.hms.video.transport.models.c) a.this.o.remove("subscribe-renegotiation-callback");
                    if (cVar2 == null) {
                        live.hms.video.b.c cVarV = a.this.v();
                        cVarV.f(live.hms.video.b.b.a.o(hMSExceptionN));
                        cVarV.d();
                        a.this.a.d(hMSExceptionN);
                    }
                    if (cVar2 != null) {
                        kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                    }
                }
            } else if (i2 == 1) {
                aVar = (live.hms.video.a.h.a) cVar.c;
                aVar2 = (live.hms.video.a.h.a) cVar.f6305b;
                uVar2 = (u) cVar.a;
                try {
                    kotlin.m.b(objE);
                } catch (Exception e3) {
                    exc = e3;
                    uVar = uVar2;
                    HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation FAILED ❌");
                    a.this.a0(TransportState.Failed);
                    if (exc instanceof HMSException) {
                        ErrorFactory.a aVar5 = ErrorFactory.a.a;
                        ErrorFactory.Action action2 = ErrorFactory.Action.SUBSCRIBE;
                        message = exc.getMessage();
                        if (message == null) {
                            message = "Renegotiation with offer received from server failed";
                        }
                        hMSExceptionN = ErrorFactory.a.n(aVar5, action2, message, exc, null, 8, null);
                    } else {
                        hMSExceptionN = (HMSException) exc;
                    }
                    cVar2 = (live.hms.video.transport.models.c) a.this.o.remove("subscribe-renegotiation-callback");
                    if (cVar2 == null) {
                        live.hms.video.b.c cVarV2 = a.this.v();
                        cVarV2.f(live.hms.video.b.b.a.o(hMSExceptionN));
                        cVarV2.d();
                        a.this.a.d(hMSExceptionN);
                    }
                    if (cVar2 != null && (wVarA = cVar2.a()) != null) {
                        kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                    }
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sessionDescription2 = (SessionDescription) cVar.d;
                    aVar = (live.hms.video.a.h.a) cVar.c;
                    uVar = (u) cVar.a;
                    try {
                        kotlin.m.b(objE);
                        aVar.m().m(HMSSessionDescription.c.a(sessionDescription2));
                        HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation DONE ✅");
                    } catch (Exception e4) {
                        exc = e4;
                        HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation FAILED ❌");
                        a.this.a0(TransportState.Failed);
                        if (exc instanceof HMSException) {
                            ErrorFactory.a aVar6 = ErrorFactory.a.a;
                            ErrorFactory.Action action3 = ErrorFactory.Action.SUBSCRIBE;
                            message = exc.getMessage();
                            if (message == null) {
                                message = "Renegotiation with offer received from server failed";
                            }
                            hMSExceptionN = ErrorFactory.a.n(aVar6, action3, message, exc, null, 8, null);
                        } else {
                            hMSExceptionN = (HMSException) exc;
                        }
                        cVar2 = (live.hms.video.transport.models.c) a.this.o.remove("subscribe-renegotiation-callback");
                        if (cVar2 == null) {
                            live.hms.video.b.c cVarV3 = a.this.v();
                            cVarV3.f(live.hms.video.b.b.a.o(hMSExceptionN));
                            cVarV3.d();
                            a.this.a.d(hMSExceptionN);
                        }
                        if (cVar2 != null) {
                            kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                        }
                    }
                    return kotlin.q.a;
                }
                aVar = (live.hms.video.a.h.a) cVar.c;
                aVar3 = (live.hms.video.a.h.a) cVar.f6305b;
                uVar3 = (u) cVar.a;
                try {
                    kotlin.m.b(objE);
                    sessionDescription = (SessionDescription) objE;
                    cVar.a = uVar3;
                    cVar.f6305b = aVar3;
                    cVar.c = aVar;
                    cVar.d = sessionDescription;
                    cVar.g = 3;
                    if (aVar.p(sessionDescription, cVar) == objD) {
                        return objD;
                    }
                    sessionDescription2 = sessionDescription;
                    uVar = uVar3;
                    aVar.m().m(HMSSessionDescription.c.a(sessionDescription2));
                    HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation DONE ✅");
                    return kotlin.q.a;
                } catch (Exception e5) {
                    exc = e5;
                    uVar = uVar3;
                    HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation FAILED ❌");
                    a.this.a0(TransportState.Failed);
                    if (exc instanceof HMSException) {
                        ErrorFactory.a aVar7 = ErrorFactory.a.a;
                        ErrorFactory.Action action4 = ErrorFactory.Action.SUBSCRIBE;
                        message = exc.getMessage();
                        if (message == null) {
                            message = "Renegotiation with offer received from server failed";
                        }
                        hMSExceptionN = ErrorFactory.a.n(aVar7, action4, message, exc, null, 8, null);
                    } else {
                        hMSExceptionN = (HMSException) exc;
                    }
                    cVar2 = (live.hms.video.transport.models.c) a.this.o.remove("subscribe-renegotiation-callback");
                    if (cVar2 == null) {
                        live.hms.video.b.c cVarV4 = a.this.v();
                        cVarV4.f(live.hms.video.b.b.a.o(hMSExceptionN));
                        cVarV4.d();
                        a.this.a.d(hMSExceptionN);
                    }
                    if (cVar2 != null) {
                        kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                    }
                }
            }
            HMSLogger.a("HMSTransport", "[SUBSCRIBE] Adding " + aVar.g().size() + " ice-candidates [" + aVar.g() + ']');
            Iterator<T> it = aVar.g().iterator();
            while (it.hasNext()) {
                aVar.a((IceCandidate) it.next());
            }
            aVar.g().clear();
            MediaConstraints mediaConstraintsE = live.hms.video.c.g.a.e();
            cVar.a = uVar2;
            cVar.f6305b = aVar2;
            cVar.c = aVar;
            cVar.g = 2;
            objE = aVar.e(mediaConstraintsE, cVar);
            if (objE == objD) {
                return objD;
            }
            aVar3 = aVar2;
            uVar3 = uVar2;
            sessionDescription = (SessionDescription) objE;
            cVar.a = uVar3;
            cVar.f6305b = aVar3;
            cVar.c = aVar;
            cVar.d = sessionDescription;
            cVar.g = 3;
            if (aVar.p(sessionDescription, cVar) == objD) {
                return objD;
            }
            sessionDescription2 = sessionDescription;
            uVar = uVar3;
            aVar.m().m(HMSSessionDescription.c.a(sessionDescription2));
            HMSLogger.a("HMSTransport", "[role=SUBSCRIBE] onOffer renegotiation DONE ✅");
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport$state$1", f = "HMSTransport.kt", l = {106}, m = "invokeSuspend")
    static final class v extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6308b;

        v(kotlin.t.d<? super v> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((v) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return a.this.new v(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6308b;
            if (i == 0) {
                kotlin.m.b(obj);
                a aVar = a.this;
                this.f6308b = 1;
                if (aVar.c0(this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    public static final class w implements live.hms.video.a.h.b {
        w(a aVar) {
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {776, 780, 784}, m = "tearDownTransport")
    static final class x extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6309b;
        int d;

        x(kotlin.t.d<? super x> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6309b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.c0(this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {534}, m = "unpublish")
    static final class y extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6310b;
        int d;

        y(kotlin.t.d<? super y> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6310b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.d0(null, this);
        }
    }

    /* JADX INFO: compiled from: HMSTransport.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.transport.HMSTransport", f = "HMSTransport.kt", l = {939}, m = "unpublish")
    static final class z extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6311b;
        int c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f6312e;
        int g;

        z(kotlin.t.d<? super z> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6312e = obj;
            this.g |= RecyclerView.UNDEFINED_DURATION;
            return a.this.y(null, this);
        }
    }

    public a(Context context, live.hms.video.f.c cVar, HMSAnalyticsEventLevel hMSAnalyticsEventLevel, live.hms.video.media.settings.e eVar, live.hms.video.a.h.c cVar2) {
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        kotlin.u.d.l.e(cVar, "observer");
        kotlin.u.d.l.e(hMSAnalyticsEventLevel, "analyticsEventLevel");
        kotlin.u.d.l.e(eVar, "hmsTrackSettings");
        kotlin.u.d.l.e(cVar2, "trackFactory");
        this.a = cVar;
        this.f6275b = cVar2;
        this.h = TransportState.Disconnected;
        this.i = new live.hms.video.b.c(context, hMSAnalyticsEventLevel);
        this.j = new ArrayList<>();
        this.o = new HashMap<>();
        this.p = new live.hms.video.f.d(v(), new q());
        this.q = new p(null);
        this.r = new r(null);
        new s(null);
        live.hms.video.c.d.a.e(context, eVar, v());
        this.s = new u();
        this.f6277t = new live.hms.video.signal.d.b(this.s);
        this.f6278u = new o(this);
        this.v = new w(this);
    }

    private final void T(HMSException hMSException) throws HMSException {
        a0(TransportState.Failed);
        throw hMSException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[Catch: HMSException -> 0x0134, TryCatch #0 {HMSException -> 0x0134, blocks: (B:46:0x00e2, B:50:0x00ec, B:54:0x00f6, B:53:0x00f1, B:49:0x00e7, B:59:0x011c, B:63:0x0126, B:62:0x0121, B:34:0x008e, B:38:0x0098, B:41:0x00a3, B:37:0x0093, B:66:0x0129, B:70:0x0133, B:69:0x012e, B:25:0x0064, B:28:0x0069), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1 A[Catch: HMSException -> 0x0134, TryCatch #0 {HMSException -> 0x0134, blocks: (B:46:0x00e2, B:50:0x00ec, B:54:0x00f6, B:53:0x00f1, B:49:0x00e7, B:59:0x011c, B:63:0x0126, B:62:0x0121, B:34:0x008e, B:38:0x0098, B:41:0x00a3, B:37:0x0093, B:66:0x0129, B:70:0x0133, B:69:0x012e, B:25:0x0064, B:28:0x0069), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121 A[Catch: HMSException -> 0x0134, TryCatch #0 {HMSException -> 0x0134, blocks: (B:46:0x00e2, B:50:0x00ec, B:54:0x00f6, B:53:0x00f1, B:49:0x00e7, B:59:0x011c, B:63:0x0126, B:62:0x0121, B:34:0x008e, B:38:0x0098, B:41:0x00a3, B:37:0x0093, B:66:0x0129, B:70:0x0133, B:69:0x012e, B:25:0x0064, B:28:0x0069), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e A[Catch: HMSException -> 0x0134, TryCatch #0 {HMSException -> 0x0134, blocks: (B:46:0x00e2, B:50:0x00ec, B:54:0x00f6, B:53:0x00f1, B:49:0x00e7, B:59:0x011c, B:63:0x0126, B:62:0x0121, B:34:0x008e, B:38:0x0098, B:41:0x00a3, B:37:0x0093, B:66:0x0129, B:70:0x0133, B:69:0x012e, B:25:0x0064, B:28:0x0069), top: B:74:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object V(String str, String str2, String str3, kotlin.t.d<? super live.hms.video.signal.c.b> dVar) throws Exception {
        e eVar;
        a aVar;
        String str4;
        String str5;
        Object objB;
        live.hms.video.sdk.models.w wVar;
        live.hms.video.signal.c.b bVar;
        String strF;
        a aVar2;
        live.hms.video.sdk.models.w wVar2;
        live.hms.video.sdk.models.w wVar3;
        live.hms.video.sdk.models.w wVar4;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i2 = eVar.f;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                eVar.f = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object obj = eVar.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = eVar.f;
        try {
            try {
                if (i3 == 0) {
                    kotlin.m.b(obj);
                    HMSLogger.a("HMSTransport", "connect: started ⏰");
                    live.hms.video.sdk.models.w wVar5 = this.d;
                    if (wVar5 != null) {
                        wVar5.m(EVENT_TYPE.INIT_CALL);
                    }
                    try {
                        live.hms.video.signal.c.c cVar = live.hms.video.signal.c.c.a;
                        eVar.a = this;
                        str4 = str;
                        eVar.f6284b = str4;
                        str5 = str3;
                        eVar.c = str5;
                        eVar.f = 1;
                        objB = live.hms.video.signal.c.c.b(cVar, str, null, str2, eVar, 2, null);
                        if (objB == objD) {
                            return objD;
                        }
                        aVar = this;
                    } catch (Exception e2) {
                        e = e2;
                        aVar = this;
                        wVar = aVar.d;
                        if (wVar == null) {
                            wVar.f(EVENT_TYPE.INIT_CALL);
                        }
                        throw e;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar = (live.hms.video.signal.c.b) eVar.f6284b;
                        aVar2 = (a) eVar.a;
                        try {
                            kotlin.m.b(obj);
                            wVar3 = aVar2.d;
                            if (wVar3 == null) {
                                wVar3.f(EVENT_TYPE.WEB_SOCKET_CONNECT_TIME);
                            }
                            wVar4 = aVar2.d;
                            if (wVar4 == null) {
                                wVar4.m(EVENT_TYPE.POLICY_CHANGE);
                            }
                            aVar2.v().c(aVar2.f6277t);
                            aVar2.v().d();
                            HMSLogger.a("HMSTransport", "connect: successful ✅");
                            aVar2.a0(TransportState.Connected);
                            live.hms.video.f.c.a.a(aVar2.a, aVar2.U(), null, 2, null);
                            return bVar;
                        } catch (Exception e3) {
                            e = e3;
                            wVar2 = aVar2.d;
                            if (wVar2 == null) {
                                wVar2.f(EVENT_TYPE.WEB_SOCKET_CONNECT_TIME);
                            }
                            throw e;
                        }
                    }
                    String str6 = (String) eVar.c;
                    String str7 = (String) eVar.f6284b;
                    aVar = (a) eVar.a;
                    try {
                        kotlin.m.b(obj);
                        str5 = str6;
                        objB = obj;
                        str4 = str7;
                    } catch (Exception e4) {
                        e = e4;
                        wVar = aVar.d;
                        if (wVar == null) {
                            wVar.f(EVENT_TYPE.INIT_CALL);
                        }
                        throw e;
                    }
                }
                live.hms.video.signal.a aVar3 = aVar.f6277t;
                String str8 = bVar.a() + "?peer=" + str5 + "&token=" + str4 + "&user_agent=" + strF;
                eVar.a = aVar;
                eVar.f6284b = bVar;
                eVar.c = null;
                eVar.f = 2;
                if (aVar3.r(str8, eVar) == objD) {
                    return objD;
                }
                aVar2 = aVar;
                wVar3 = aVar2.d;
                if (wVar3 == null) {
                    wVar3.f(EVENT_TYPE.WEB_SOCKET_CONNECT_TIME);
                }
                wVar4 = aVar2.d;
                if (wVar4 == null) {
                    wVar4.m(EVENT_TYPE.POLICY_CHANGE);
                }
                aVar2.v().c(aVar2.f6277t);
                aVar2.v().d();
                HMSLogger.a("HMSTransport", "connect: successful ✅");
                aVar2.a0(TransportState.Connected);
                live.hms.video.f.c.a.a(aVar2.a, aVar2.U(), null, 2, null);
                return bVar;
            } catch (Exception e5) {
                e = e5;
                aVar2 = aVar;
                wVar2 = aVar2.d;
                if (wVar2 == null) {
                    wVar2.f(EVENT_TYPE.WEB_SOCKET_CONNECT_TIME);
                }
                throw e;
            }
            bVar = (live.hms.video.signal.c.b) objB;
            live.hms.video.sdk.models.w wVar6 = aVar.d;
            if (wVar6 != null) {
                wVar6.f(EVENT_TYPE.INIT_CALL);
            }
            strF = live.hms.video.utils.l.a.f();
            live.hms.video.sdk.models.w wVar7 = aVar.d;
            if (wVar7 != null) {
                wVar7.m(EVENT_TYPE.WEB_SOCKET_CONNECT_TIME);
            }
        } catch (HMSException e6) {
            HMSLogger.a("HMSTransport", "internalConnect:: failed ❌ [error=" + e6 + ']');
            throw e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x015d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x015e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c3 A[Catch: HMSException -> 0x0052, LOOP:0: B:61:0x01bd->B:63:0x01c3, LOOP_END, TryCatch #0 {HMSException -> 0x0052, blocks: (B:15:0x004d, B:60:0x01b5, B:61:0x01bd, B:63:0x01c3, B:64:0x01cd), top: B:77:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object W(String str, String str2, live.hms.video.connection.models.a aVar, boolean z2, MediaConstraints mediaConstraints, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        f fVar;
        a aVar2;
        Date date;
        live.hms.video.a.f.a aVar3;
        String str3;
        a aVar4;
        boolean z3;
        live.hms.video.a.f.a aVar5;
        String str4;
        SessionDescription sessionDescription;
        live.hms.video.a.f.a aVar6;
        Date date2;
        SessionDescription sessionDescription2;
        live.hms.video.a.f.a aVar7;
        SessionDescription sessionDescriptionB;
        String str5;
        Iterator<T> it;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i2 = fVar.k;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                fVar.k = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object obj = fVar.i;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = fVar.k;
        boolean z4 = true;
        try {
            if (i3 == 0) {
                kotlin.m.b(obj);
                HMSLogger.a.e("HMSTransport", "Joining with name=" + str + " & config=" + aVar);
                Date date3 = new Date();
                this.f = new live.hms.video.a.f.a(this.f6277t, aVar, this.f6278u);
                this.g = new live.hms.video.a.h.a(this.f6277t, aVar, this.v, this.f6275b);
                try {
                    aVar3 = this.f;
                    if (aVar3 == null) {
                        kotlin.u.d.l.q("publishConnection");
                        throw null;
                    }
                    HMSLogger.a("HMSTransport", "join: Starting offer negotiation with server");
                    fVar.a = this;
                    fVar.f6286b = str;
                    fVar.c = str2;
                    fVar.d = date3;
                    fVar.f6287e = aVar3;
                    fVar.f = aVar3;
                    fVar.h = z2;
                    fVar.k = 1;
                    Object objF = aVar3.f(mediaConstraints, fVar);
                    if (objF == objD) {
                        return objD;
                    }
                    str3 = str;
                    aVar4 = this;
                    z3 = z2;
                    aVar5 = aVar3;
                    str4 = str2;
                    date = date3;
                    obj = objF;
                    sessionDescription = (SessionDescription) obj;
                    fVar.a = aVar4;
                    fVar.f6286b = str3;
                    fVar.c = str4;
                    fVar.d = date;
                    fVar.f6287e = aVar5;
                    fVar.f = aVar3;
                    fVar.g = sessionDescription;
                    fVar.h = z3;
                    fVar.k = 2;
                    if (aVar3.p(sessionDescription, fVar) == objD) {
                        return objD;
                    }
                    aVar6 = aVar5;
                    date2 = date;
                    sessionDescription2 = sessionDescription;
                } catch (HMSException e2) {
                    e = e2;
                    aVar2 = this;
                    date = date3;
                }
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        z3 = fVar.h;
                        sessionDescription2 = (SessionDescription) fVar.g;
                        aVar3 = (live.hms.video.a.f.a) fVar.f;
                        aVar6 = (live.hms.video.a.f.a) fVar.f6287e;
                        Date date4 = (Date) fVar.d;
                        String str6 = (String) fVar.c;
                        String str7 = (String) fVar.f6286b;
                        a aVar8 = (a) fVar.a;
                        try {
                            kotlin.m.b(obj);
                            date2 = date4;
                            str4 = str6;
                            str3 = str7;
                            aVar4 = aVar8;
                        } catch (HMSException e3) {
                            e = e3;
                            aVar2 = aVar8;
                            date = date4;
                        }
                    } else if (i3 == 3) {
                        aVar7 = (live.hms.video.a.f.a) fVar.f6287e;
                        live.hms.video.a.f.a aVar9 = (live.hms.video.a.f.a) fVar.d;
                        Date date5 = (Date) fVar.c;
                        String str8 = (String) fVar.f6286b;
                        a aVar10 = (a) fVar.a;
                        try {
                            kotlin.m.b(obj);
                            str3 = str8;
                            aVar4 = aVar10;
                            aVar6 = aVar9;
                            date = date5;
                            sessionDescriptionB = ((HMSSessionDescription) obj).b();
                            fVar.a = aVar4;
                            fVar.f6286b = str3;
                            fVar.c = date;
                            fVar.d = aVar6;
                            fVar.f6287e = aVar7;
                            fVar.k = 4;
                            if (aVar7.q(sessionDescriptionB, fVar) == objD) {
                                return objD;
                            }
                            str5 = str3;
                            aVar2 = aVar4;
                            it = aVar7.g().iterator();
                            while (it.hasNext()) {
                                aVar7.a((IceCandidate) it.next());
                            }
                            HMSLogger.a("HMSTransport", "join: Offer negotiation with server successful");
                            HMSLogger.a.e("HMSTransport", "Join successful [name=" + str5 + ']');
                            return kotlin.q.a;
                        } catch (HMSException e4) {
                            e = e4;
                            date = date5;
                            aVar2 = aVar10;
                        }
                    } else {
                        if (i3 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar7 = (live.hms.video.a.f.a) fVar.f6287e;
                        date = (Date) fVar.c;
                        str5 = (String) fVar.f6286b;
                        aVar2 = (a) fVar.a;
                        try {
                            kotlin.m.b(obj);
                            it = aVar7.g().iterator();
                            while (it.hasNext()) {
                                aVar7.a((IceCandidate) it.next());
                            }
                            HMSLogger.a("HMSTransport", "join: Offer negotiation with server successful");
                            HMSLogger.a.e("HMSTransport", "Join successful [name=" + str5 + ']');
                            return kotlin.q.a;
                        } catch (HMSException e5) {
                            e = e5;
                        }
                    }
                    live.hms.video.b.c cVarV = aVar2.v();
                    cVarV.f(live.hms.video.b.b.a.g(date, new Date(), e));
                    cVarV.d();
                    throw e;
                }
                z3 = fVar.h;
                live.hms.video.a.f.a aVar11 = (live.hms.video.a.f.a) fVar.f;
                live.hms.video.a.f.a aVar12 = (live.hms.video.a.f.a) fVar.f6287e;
                Date date6 = (Date) fVar.d;
                str4 = (String) fVar.c;
                str3 = (String) fVar.f6286b;
                aVar4 = (a) fVar.a;
                try {
                    kotlin.m.b(obj);
                    aVar3 = aVar11;
                    date = date6;
                    aVar5 = aVar12;
                    try {
                        sessionDescription = (SessionDescription) obj;
                        fVar.a = aVar4;
                        fVar.f6286b = str3;
                        fVar.c = str4;
                        fVar.d = date;
                        fVar.f6287e = aVar5;
                        fVar.f = aVar3;
                        fVar.g = sessionDescription;
                        fVar.h = z3;
                        fVar.k = 2;
                        if (aVar3.p(sessionDescription, fVar) == objD) {
                            return objD;
                        }
                        aVar6 = aVar5;
                        date2 = date;
                        sessionDescription2 = sessionDescription;
                    } catch (HMSException e6) {
                        e = e6;
                        aVar2 = aVar4;
                        live.hms.video.b.c cVarV2 = aVar2.v();
                        cVarV2.f(live.hms.video.b.b.a.g(date, new Date(), e));
                        cVarV2.d();
                        throw e;
                    }
                } catch (HMSException e7) {
                    e = e7;
                    date = date6;
                    aVar2 = aVar4;
                    live.hms.video.b.c cVarV3 = aVar2.v();
                    cVarV3.f(live.hms.video.b.b.a.g(date, new Date(), e));
                    cVarV3.d();
                    throw e;
                }
            }
            live.hms.video.signal.a aVarM = aVar3.m();
            if (!z3) {
                z4 = false;
            }
            HMSSessionDescription hMSSessionDescriptionA = HMSSessionDescription.c.a(sessionDescription2);
            fVar.a = aVar4;
            fVar.f6286b = str3;
            fVar.c = date2;
            fVar.d = aVar6;
            fVar.f6287e = aVar3;
            fVar.f = null;
            fVar.g = null;
            fVar.k = 3;
            Object objQ = aVarM.q(str3, str4, z4, hMSSessionDescriptionA, fVar);
            if (objQ == objD) {
                return objD;
            }
            date = date2;
            obj = objQ;
            aVar7 = aVar3;
            sessionDescriptionB = ((HMSSessionDescription) obj).b();
            fVar.a = aVar4;
            fVar.f6286b = str3;
            fVar.c = date;
            fVar.d = aVar6;
            fVar.f6287e = aVar7;
            fVar.k = 4;
            if (aVar7.q(sessionDescriptionB, fVar) == objD) {
                return objD;
            }
            str5 = str3;
            aVar2 = aVar4;
            it = aVar7.g().iterator();
            while (it.hasNext()) {
                aVar7.a((IceCandidate) it.next());
            }
            HMSLogger.a("HMSTransport", "join: Offer negotiation with server successful");
            HMSLogger.a.e("HMSTransport", "Join successful [name=" + str5 + ']');
            return kotlin.q.a;
        } catch (HMSException e8) {
            e = e8;
            date = date2;
            aVar2 = aVar4;
            live.hms.video.b.c cVarV4 = aVar2.v();
            cVarV4.f(live.hms.video.b.b.a.g(date, new Date(), e));
            cVarV4.d();
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105 A[Catch: Exception -> 0x0171, LOOP:0: B:48:0x00ff->B:50:0x0105, LOOP_END, TryCatch #3 {Exception -> 0x0171, blocks: (B:55:0x0139, B:47:0x00f4, B:48:0x00ff, B:50:0x0105, B:51:0x011b, B:43:0x00dd, B:37:0x00bd, B:39:0x00c1, B:67:0x016b), top: B:91:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:77:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x019b  */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00a0: MOVE (r2 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:33:0x009f */
    public final Object X(MediaConstraints mediaConstraints, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        j jVar;
        Exception exc;
        live.hms.video.transport.models.c cVar;
        live.hms.video.transport.models.c cVar2;
        a aVar;
        live.hms.video.a.f.a aVar2;
        live.hms.video.transport.models.c cVarRemove;
        live.hms.video.a.f.a aVar3;
        live.hms.video.a.f.a aVar4;
        live.hms.video.a.f.a aVar5;
        SessionDescription sessionDescription;
        live.hms.video.a.f.a aVar6;
        HMSException hMSExceptionN;
        kotlinx.coroutines.w<Boolean> wVarA;
        String message;
        kotlinx.coroutines.w<Boolean> wVarA2;
        ArrayList arrayList;
        if (dVar instanceof j) {
            jVar = (j) dVar;
            int i2 = jVar.h;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                jVar.h = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                jVar = new j(dVar);
            }
        } else {
            jVar = new j(dVar);
        }
        Object objP = jVar.f;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = jVar.h;
        if (i3 != 0) {
            try {
                if (i3 == 1) {
                    live.hms.video.a.f.a aVar7 = (live.hms.video.a.f.a) jVar.d;
                    live.hms.video.a.f.a aVar8 = (live.hms.video.a.f.a) jVar.c;
                    live.hms.video.transport.models.c cVar3 = (live.hms.video.transport.models.c) jVar.f6293b;
                    aVar = (a) jVar.a;
                    kotlin.m.b(objP);
                    aVar2 = aVar7;
                    cVarRemove = cVar3;
                    aVar3 = aVar8;
                    sessionDescription = (SessionDescription) objP;
                    jVar.a = aVar;
                    jVar.f6293b = cVarRemove;
                    jVar.c = aVar3;
                    jVar.d = aVar2;
                    jVar.f6294e = sessionDescription;
                    jVar.h = 2;
                    if (aVar2.p(sessionDescription, jVar) == objD) {
                        return objD;
                    }
                    aVar4 = aVar2;
                    aVar5 = aVar3;
                    arrayList = new ArrayList();
                    for (live.hms.video.media.tracks.i iVar : aVar.j) {
                        live.hms.video.sdk.models.k.z.a aVar9 = live.hms.video.sdk.models.k.z.h;
                        kotlin.u.d.l.d(iVar, "track");
                        arrayList.add(aVar9.a(iVar));
                    }
                    live.hms.video.signal.a aVarM = aVar4.m();
                    HMSSessionDescription hMSSessionDescriptionA = HMSSessionDescription.c.a(sessionDescription);
                    jVar.a = cVarRemove;
                    jVar.f6293b = aVar5;
                    jVar.c = aVar4;
                    jVar.d = null;
                    jVar.f6294e = null;
                    jVar.h = 3;
                    objP = aVarM.p(hMSSessionDescriptionA, arrayList, jVar);
                    if (objP == objD) {
                        return objD;
                    }
                    aVar6 = aVar5;
                } else if (i3 == 2) {
                    SessionDescription sessionDescription2 = (SessionDescription) jVar.f6294e;
                    aVar4 = (live.hms.video.a.f.a) jVar.d;
                    aVar5 = (live.hms.video.a.f.a) jVar.c;
                    live.hms.video.transport.models.c cVar4 = (live.hms.video.transport.models.c) jVar.f6293b;
                    aVar = (a) jVar.a;
                    kotlin.m.b(objP);
                    sessionDescription = sessionDescription2;
                    cVarRemove = cVar4;
                    arrayList = new ArrayList();
                    while (r13.hasNext()) {
                        live.hms.video.sdk.models.k.z.a aVar10 = live.hms.video.sdk.models.k.z.h;
                        kotlin.u.d.l.d(iVar, "track");
                        arrayList.add(aVar10.a(iVar));
                    }
                    live.hms.video.signal.a aVarM2 = aVar4.m();
                    HMSSessionDescription hMSSessionDescriptionA2 = HMSSessionDescription.c.a(sessionDescription);
                    jVar.a = cVarRemove;
                    jVar.f6293b = aVar5;
                    jVar.c = aVar4;
                    jVar.d = null;
                    jVar.f6294e = null;
                    jVar.h = 3;
                    objP = aVarM2.p(hMSSessionDescriptionA2, arrayList, jVar);
                    if (objP == objD) {
                        return objD;
                    }
                    aVar6 = aVar5;
                } else {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        cVar2 = (live.hms.video.transport.models.c) jVar.a;
                        try {
                            kotlin.m.b(objP);
                            HMSLogger.a("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded DONE ✅");
                            if (cVar2 != null && (wVarA2 = cVar2.a()) != null) {
                                kotlin.t.j.a.b.a(wVarA2.E(kotlin.t.j.a.b.a(true)));
                            }
                        } catch (Exception e2) {
                            exc = e2;
                            HMSLogger.a.c("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded FAILED ❌", exc);
                            if (exc instanceof HMSException) {
                                hMSExceptionN = (HMSException) exc;
                            } else {
                                ErrorFactory.a aVar11 = ErrorFactory.a.a;
                                ErrorFactory.Action action = ErrorFactory.Action.PUBLISH;
                                message = exc.getMessage();
                                if (message == null) {
                                    message = "Renegotiation of local offer with server failed";
                                }
                                hMSExceptionN = ErrorFactory.a.n(aVar11, action, message, exc, null, 8, null);
                            }
                            if (cVar2 != null) {
                                kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                            }
                        }
                        return kotlin.q.a;
                    }
                    live.hms.video.a.f.a aVar12 = (live.hms.video.a.f.a) jVar.c;
                    aVar6 = (live.hms.video.a.f.a) jVar.f6293b;
                    live.hms.video.transport.models.c cVar5 = (live.hms.video.transport.models.c) jVar.a;
                    try {
                        kotlin.m.b(objP);
                        aVar4 = aVar12;
                        cVarRemove = cVar5;
                    } catch (Exception e3) {
                        exc = e3;
                        cVar2 = cVar5;
                        HMSLogger.a.c("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded FAILED ❌", exc);
                        if (exc instanceof HMSException) {
                            ErrorFactory.a aVar13 = ErrorFactory.a.a;
                            ErrorFactory.Action action2 = ErrorFactory.Action.PUBLISH;
                            message = exc.getMessage();
                            if (message == null) {
                                message = "Renegotiation of local offer with server failed";
                            }
                            hMSExceptionN = ErrorFactory.a.n(aVar13, action2, message, exc, null, 8, null);
                        } else {
                            hMSExceptionN = (HMSException) exc;
                        }
                        if (cVar2 != null && (wVarA = cVar2.a()) != null) {
                            kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                        }
                    }
                }
            } catch (Exception e4) {
                exc = e4;
                cVar2 = cVar;
            }
        } else {
            kotlin.m.b(objP);
            HMSLogger.a("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded START ⏰");
            cVarRemove = this.o.remove("publish-renegotiation-callback");
            if (cVarRemove == null) {
                HMSLogger.b("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded called without any callback");
            }
            try {
                live.hms.video.a.f.a aVar14 = this.f;
                if (aVar14 == null) {
                    kotlin.u.d.l.q("publishConnection");
                    throw null;
                }
                HMSLogger.a("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded: initiating renegotiation");
                jVar.a = this;
                jVar.f6293b = cVarRemove;
                jVar.c = aVar14;
                jVar.d = aVar14;
                jVar.h = 1;
                Object objF = aVar14.f(mediaConstraints, jVar);
                if (objF == objD) {
                    return objD;
                }
                aVar3 = aVar14;
                aVar = this;
                objP = objF;
                aVar2 = aVar3;
                sessionDescription = (SessionDescription) objP;
                jVar.a = aVar;
                jVar.f6293b = cVarRemove;
                jVar.c = aVar3;
                jVar.d = aVar2;
                jVar.f6294e = sessionDescription;
                jVar.h = 2;
                if (aVar2.p(sessionDescription, jVar) == objD) {
                    return objD;
                }
                aVar4 = aVar2;
                aVar5 = aVar3;
                arrayList = new ArrayList();
                while (r13.hasNext()) {
                    live.hms.video.sdk.models.k.z.a aVar15 = live.hms.video.sdk.models.k.z.h;
                    kotlin.u.d.l.d(iVar, "track");
                    arrayList.add(aVar15.a(iVar));
                }
                live.hms.video.signal.a aVarM3 = aVar4.m();
                HMSSessionDescription hMSSessionDescriptionA3 = HMSSessionDescription.c.a(sessionDescription);
                jVar.a = cVarRemove;
                jVar.f6293b = aVar5;
                jVar.c = aVar4;
                jVar.d = null;
                jVar.f6294e = null;
                jVar.h = 3;
                objP = aVarM3.p(hMSSessionDescriptionA3, arrayList, jVar);
                if (objP == objD) {
                    return objD;
                }
                aVar6 = aVar5;
            } catch (Exception e5) {
                exc = e5;
                cVar2 = cVarRemove;
                HMSLogger.a.c("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded FAILED ❌", exc);
                if (exc instanceof HMSException) {
                    ErrorFactory.a aVar16 = ErrorFactory.a.a;
                    ErrorFactory.Action action3 = ErrorFactory.Action.PUBLISH;
                    message = exc.getMessage();
                    if (message == null) {
                        message = "Renegotiation of local offer with server failed";
                    }
                    hMSExceptionN = ErrorFactory.a.n(aVar16, action3, message, exc, null, 8, null);
                } else {
                    hMSExceptionN = (HMSException) exc;
                }
                if (cVar2 != null) {
                    kotlin.t.j.a.b.a(wVarA.D(hMSExceptionN));
                }
            }
        }
        SessionDescription sessionDescriptionB = ((HMSSessionDescription) objP).b();
        jVar.a = cVarRemove;
        jVar.f6293b = aVar6;
        jVar.c = null;
        jVar.h = 4;
        if (aVar4.q(sessionDescriptionB, jVar) == objD) {
            return objD;
        }
        cVar2 = cVarRemove;
        HMSLogger.a("HMSTransport", "[role=PUBLISH] onRenegotiationNeeded DONE ✅");
        if (cVar2 != null) {
            kotlin.t.j.a.b.a(wVarA2.E(kotlin.t.j.a.b.a(true)));
        }
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object Y(live.hms.video.media.tracks.i iVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        k kVar;
        live.hms.video.d.a.a aVarD;
        RtpTransceiver rtpTransceiverD;
        a aVar;
        live.hms.video.media.tracks.i iVar2 = iVar;
        if (dVar instanceof k) {
            kVar = (k) dVar;
            int i2 = kVar.f;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                kVar.f = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                kVar = new k(dVar);
            }
        } else {
            kVar = new k(dVar);
        }
        Object obj = kVar.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = kVar.f;
        if (i3 == 0) {
            kotlin.m.b(obj);
            HMSLogger.a("HMSTransport", "publish: track=" + iVar2 + " STARTING");
            kotlinx.coroutines.w wVarB = kotlinx.coroutines.y.b(null, 1, null);
            this.o.put("publish-renegotiation-callback", new live.hms.video.transport.models.c(wVarB, HMSAction.Publish, null, 4, null));
            int i4 = C0374a.a[iVar.f().ordinal()];
            if (i4 == 1) {
                aVarD = ((live.hms.video.media.tracks.c) iVar2).d();
            } else {
                if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                aVarD = ((live.hms.video.media.tracks.e) iVar2).d();
            }
            live.hms.video.a.f.a aVar2 = this.f;
            if (aVar2 == null) {
                kotlin.u.d.l.q("publishConnection");
                throw null;
            }
            rtpTransceiverD = aVarD.d(aVar2, iVar2);
            kVar.a = this;
            kVar.f6295b = iVar2;
            kVar.c = rtpTransceiverD;
            kVar.f = 1;
            if (wVarB.s(kVar) == objD) {
                return objD;
            }
            aVar = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RtpTransceiver rtpTransceiver = (RtpTransceiver) kVar.c;
            live.hms.video.media.tracks.i iVar3 = (live.hms.video.media.tracks.i) kVar.f6295b;
            aVar = (a) kVar.a;
            kotlin.m.b(obj);
            rtpTransceiverD = rtpTransceiver;
            iVar2 = iVar3;
        }
        int i5 = C0374a.a[iVar2.f().ordinal()];
        if (i5 == 1) {
            live.hms.video.media.tracks.c cVar = (live.hms.video.media.tracks.c) iVar2;
            cVar.x(aVar.f6277t);
            cVar.y(rtpTransceiverD);
            cVar.v(new m(aVar.a));
        } else if (i5 == 2) {
            live.hms.video.media.tracks.e eVar = (live.hms.video.media.tracks.e) iVar2;
            eVar.B(aVar.f6277t);
            eVar.C(rtpTransceiverD);
            eVar.z(new l(aVar.a));
        }
        HMSLogger.a("HMSTransport", "publish: trackId=" + iVar2.e() + " DONE");
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(HMSException hMSException, TransportFailureCategory transportFailureCategory, kotlin.u.c.l<? super kotlin.t.d<? super Boolean>, ? extends Object> lVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        t tVar;
        if (dVar instanceof t) {
            tVar = (t) dVar;
            int i2 = tVar.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                tVar.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                tVar = new t(dVar);
            }
        } else {
            tVar = new t(dVar);
        }
        t tVar2 = tVar;
        Object obj = tVar2.f6303b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = tVar2.d;
        try {
            if (i3 == 0) {
                kotlin.m.b(obj);
                long j2 = transportFailureCategory == TransportFailureCategory.JoinAPIFailed ? 500L : 60000L;
                live.hms.video.f.d dVar2 = this.p;
                tVar2.a = transportFailureCategory;
                tVar2.d = 1;
                if (dVar2.f(transportFailureCategory, hMSException, false, lVar, j2, tVar2) == objD) {
                    return objD;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                transportFailureCategory = (TransportFailureCategory) tVar2.a;
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        } catch (HMSException e2) {
            HMSLogger.b("HMSTransport", "Failed while retrying " + transportFailureCategory + " :: " + e2.c());
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(TransportState transportState) {
        HMSLogger.a("HMSTransport", "Transport state change: " + U() + " -> " + transportState);
        if (transportState == TransportState.Failed && U() != TransportState.Failed) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new v(null), 3, null);
        }
        this.h = transportState;
    }

    private final boolean b0(HMSException hMSException) {
        return kotlin.collections.j.n(new Integer[]{2003, 1003}, Integer.valueOf(hMSException.b())) || kotlin.text.p.B(String.valueOf(hMSException.b()), "5", false, 2, null) || kotlin.text.p.B(String.valueOf(hMSException.b()), "429", false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x00c8 A[Catch: all -> 0x0059, Exception -> 0x005d, TryCatch #6 {Exception -> 0x005d, all -> 0x0059, blocks: (B:23:0x004c, B:62:0x00dd, B:26:0x0055, B:53:0x00c4, B:55:0x00c8, B:57:0x00cc, B:60:0x00d7), top: B:80:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cc A[Catch: all -> 0x0059, Exception -> 0x005d, TryCatch #6 {Exception -> 0x005d, all -> 0x0059, blocks: (B:23:0x004c, B:62:0x00dd, B:26:0x0055, B:53:0x00c4, B:55:0x00c8, B:57:0x00cc, B:60:0x00d7), top: B:80:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7 A[Catch: all -> 0x0059, Exception -> 0x005d, TRY_LEAVE, TryCatch #6 {Exception -> 0x005d, all -> 0x0059, blocks: (B:23:0x004c, B:62:0x00dd, B:26:0x0055, B:53:0x00c4, B:55:0x00c8, B:57:0x00cc, B:60:0x00d7), top: B:80:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [live.hms.video.f.a] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [live.hms.video.f.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [live.hms.video.f.a] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    public final Object c0(kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        x xVar;
        ?? r0;
        ?? r1;
        a aVar;
        live.hms.video.a.h.a aVar2;
        live.hms.video.signal.a aVar3;
        if (dVar instanceof x) {
            xVar = (x) dVar;
            int i2 = xVar.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                xVar.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                xVar = new x(dVar);
            }
        } else {
            xVar = new x(dVar);
        }
        Object obj = xVar.f6309b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        ?? r2 = xVar.d;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    aVar = (a) xVar.a;
                    kotlin.m.b(obj);
                    if (aVar.g != null) {
                        aVar2 = aVar.g;
                        if (aVar2 != null) {
                            kotlin.u.d.l.q("subscribeConnection");
                            throw null;
                        }
                        xVar.a = aVar;
                        xVar.d = 2;
                        if (aVar2.c(xVar) == objD) {
                            return objD;
                        }
                    }
                    aVar.f6275b.close();
                    aVar3 = aVar.f6277t;
                    xVar.a = aVar;
                    xVar.d = 3;
                    if (aVar3.n(xVar) == objD) {
                        return objD;
                    }
                    r1 = aVar;
                } else if (r2 == 2) {
                    aVar = (a) xVar.a;
                    kotlin.m.b(obj);
                    aVar.f6275b.close();
                    aVar3 = aVar.f6277t;
                    xVar.a = aVar;
                    xVar.d = 3;
                    if (aVar3.n(xVar) == objD) {
                        return objD;
                    }
                    r1 = aVar;
                } else {
                    if (r2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r0 = (a) xVar.a;
                    try {
                        try {
                            kotlin.m.b(obj);
                            r1 = r0;
                        } catch (Exception e2) {
                            e = e2;
                            HMSLogger.a.c("HMSTransport", "tearDownTransport: FAILED ❌", e);
                            r1 = r0;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r0.a0(TransportState.Disconnected);
                        live.hms.video.f.c.a.a(r0.a, r0.U(), null, 2, null);
                        HMSLogger.a("HMSTransport", "tearDownTransport: DONE ✅");
                        r0.f6276e = false;
                        r0.n = null;
                        r0.m = null;
                        throw th;
                    }
                }
                r1.a0(TransportState.Disconnected);
                live.hms.video.f.c.a.a(r1.a, r1.U(), null, 2, null);
                HMSLogger.a("HMSTransport", "tearDownTransport: DONE ✅");
                r1.f6276e = false;
                r1.n = null;
                r1.m = null;
            } else {
                kotlin.m.b(obj);
                if (U() != TransportState.Disconnected) {
                    HMSLogger.a("HMSTransport", "tearDownTransport: START ⏰");
                    this.f6276e = true;
                    this.p.d();
                    for (live.hms.video.media.tracks.i iVar : this.j) {
                        if ((iVar instanceof live.hms.video.media.tracks.e) && !iVar.h()) {
                            ((live.hms.video.media.tracks.e) iVar).D();
                        }
                    }
                    this.c = null;
                    v().g(this.f6277t);
                    this.j.clear();
                    try {
                        if (this.f != null) {
                            live.hms.video.a.f.a aVar4 = this.f;
                            if (aVar4 == null) {
                                kotlin.u.d.l.q("publishConnection");
                                throw null;
                            }
                            xVar.a = this;
                            xVar.d = 1;
                            if (aVar4.c(xVar) == objD) {
                                return objD;
                            }
                        }
                        aVar = this;
                        if (aVar.g != null) {
                            aVar2 = aVar.g;
                            if (aVar2 != null) {
                                kotlin.u.d.l.q("subscribeConnection");
                                throw null;
                            }
                            xVar.a = aVar;
                            xVar.d = 2;
                            if (aVar2.c(xVar) == objD) {
                                return objD;
                            }
                        }
                        aVar.f6275b.close();
                        aVar3 = aVar.f6277t;
                        xVar.a = aVar;
                        xVar.d = 3;
                        if (aVar3.n(xVar) == objD) {
                            return objD;
                        }
                        r1 = aVar;
                        r1.a0(TransportState.Disconnected);
                        live.hms.video.f.c.a.a(r1.a, r1.U(), null, 2, null);
                        HMSLogger.a("HMSTransport", "tearDownTransport: DONE ✅");
                        r1.f6276e = false;
                        r1.n = null;
                        r1.m = null;
                    } catch (Exception e3) {
                        e = e3;
                        r0 = this;
                        HMSLogger.a.c("HMSTransport", "tearDownTransport: FAILED ❌", e);
                        r1 = r0;
                    } catch (Throwable th2) {
                        th = th2;
                        r0 = this;
                        r0.a0(TransportState.Disconnected);
                        live.hms.video.f.c.a.a(r0.a, r0.U(), null, 2, null);
                        HMSLogger.a("HMSTransport", "tearDownTransport: DONE ✅");
                        r0.f6276e = false;
                        r0.n = null;
                        r0.m = null;
                        throw th;
                    }
                }
            }
        } catch (Exception e4) {
            e = e4;
            r0 = r2;
        } catch (Throwable th3) {
            th = th3;
            r0 = r2;
        }
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d0(live.hms.video.media.tracks.i iVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        y yVar;
        live.hms.video.d.a.a aVarD;
        if (dVar instanceof y) {
            yVar = (y) dVar;
            int i2 = yVar.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                yVar.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                yVar = new y(dVar);
            }
        } else {
            yVar = new y(dVar);
        }
        Object obj = yVar.f6310b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = yVar.d;
        if (i3 == 0) {
            kotlin.m.b(obj);
            HMSLogger.a("HMSTransport", "unpublish: track=" + iVar + " STARTING");
            kotlinx.coroutines.w wVarB = kotlinx.coroutines.y.b(null, 1, null);
            this.o.put("publish-renegotiation-callback", new live.hms.video.transport.models.c(wVarB, HMSAction.Unpublish, null, 4, null));
            int i4 = C0374a.a[iVar.f().ordinal()];
            if (i4 == 1) {
                aVarD = ((live.hms.video.media.tracks.c) iVar).d();
            } else {
                if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                aVarD = ((live.hms.video.media.tracks.e) iVar).d();
            }
            int i5 = C0374a.a[iVar.f().ordinal()];
            if (i5 == 1) {
                live.hms.video.media.tracks.c cVar = (live.hms.video.media.tracks.c) iVar;
                cVar.x(null);
                cVar.y(null);
                cVar.v(null);
            } else if (i5 == 2) {
                live.hms.video.media.tracks.e eVar = (live.hms.video.media.tracks.e) iVar;
                eVar.B(null);
                eVar.C(null);
                eVar.D();
                eVar.z(null);
            }
            live.hms.video.a.f.a aVar = this.f;
            if (aVar == null) {
                kotlin.u.d.l.q("publishConnection");
                throw null;
            }
            aVarD.e(aVar, iVar);
            yVar.a = iVar;
            yVar.d = 1;
            if (wVarB.s(yVar) == objD) {
                return objD;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iVar = (live.hms.video.media.tracks.i) yVar.a;
            kotlin.m.b(obj);
        }
        HMSLogger.a("HMSTransport", "unpublish: trackId=" + iVar.e() + " DONE");
        return kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:19:0x0062->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008a -> B:27:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // live.hms.video.f.b
    public java.lang.Object A(live.hms.video.media.tracks.i[] r9, kotlin.t.d<? super java.util.List<? extends live.hms.video.media.tracks.i>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof live.hms.video.f.a.n
            if (r0 == 0) goto L13
            r0 = r10
            live.hms.video.f.a$n r0 = (live.hms.video.f.a.n) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            live.hms.video.f.a$n r0 = new live.hms.video.f.a$n
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.g
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.i
            r3 = 1
            if (r2 == 0) goto L47
            if (r2 != r3) goto L3f
            int r9 = r0.f
            int r2 = r0.f6298e
            java.lang.Object r4 = r0.d
            live.hms.video.media.tracks.i r4 = (live.hms.video.media.tracks.i) r4
            java.lang.Object r5 = r0.c
            live.hms.video.media.tracks.i[] r5 = (live.hms.video.media.tracks.i[]) r5
            java.lang.Object r6 = r0.f6297b
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r0.a
            live.hms.video.f.a r7 = (live.hms.video.f.a) r7
            kotlin.m.b(r10)     // Catch: live.hms.video.error.HMSException -> L3d
            goto L8b
        L3d:
            r9 = move-exception
            goto L90
        L3f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L47:
            kotlin.m.b(r10)
            live.hms.video.utils.HMSLogger r10 = live.hms.video.utils.HMSLogger.a
            java.lang.String r2 = "publish :: "
            java.lang.String r2 = kotlin.u.d.l.l(r2, r9)
            java.lang.String r4 = "HMSTransport"
            r10.n(r4, r2)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r2 = 0
            int r4 = r9.length
            r7 = r8
            r6 = r10
            r10 = r9
            r9 = r4
        L62:
            if (r2 >= r9) goto La1
            r4 = r10[r2]
            int r2 = r2 + 1
            java.util.ArrayList<live.hms.video.media.tracks.i> r5 = r7.j
            boolean r5 = r5.contains(r4)
            if (r5 != 0) goto L62
            java.util.ArrayList<live.hms.video.media.tracks.i> r5 = r7.j
            r5.add(r4)
            r0.a = r7     // Catch: live.hms.video.error.HMSException -> L3d
            r0.f6297b = r6     // Catch: live.hms.video.error.HMSException -> L3d
            r0.c = r10     // Catch: live.hms.video.error.HMSException -> L3d
            r0.d = r4     // Catch: live.hms.video.error.HMSException -> L3d
            r0.f6298e = r2     // Catch: live.hms.video.error.HMSException -> L3d
            r0.f = r9     // Catch: live.hms.video.error.HMSException -> L3d
            r0.i = r3     // Catch: live.hms.video.error.HMSException -> L3d
            java.lang.Object r5 = r7.Y(r4, r0)     // Catch: live.hms.video.error.HMSException -> L3d
            if (r5 != r1) goto L8a
            return r1
        L8a:
            r5 = r10
        L8b:
            r6.add(r4)     // Catch: live.hms.video.error.HMSException -> L3d
            r10 = r5
            goto L62
        L90:
            live.hms.video.b.c r10 = r7.v()
            live.hms.video.b.b r0 = live.hms.video.b.b.a
            live.hms.video.b.a r0 = r0.l(r9)
            r10.f(r0)
            r10.d()
            throw r9
        La1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: live.hms.video.f.a.A(live.hms.video.media.tracks.i[], kotlin.t.d):java.lang.Object");
    }

    public TransportState U() {
        return this.h;
    }

    @Override // live.hms.video.f.b
    public Object a(live.hms.video.sdk.models.c cVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objA = this.f6277t.a(cVar, dVar);
        return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object b(live.hms.video.media.tracks.i iVar, String str, boolean z2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objB = this.f6277t.b(iVar, str, z2, dVar);
        return objB == kotlin.coroutines.intrinsics.c.d() ? objB : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object c(String str, kotlin.t.d<? super kotlin.q> dVar) {
        Object objC = this.f6277t.c(str, dVar);
        return objC == kotlin.coroutines.intrinsics.c.d() ? objC : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object d(kotlin.t.d<? super kotlin.q> dVar) {
        Object objD = this.f6277t.d(dVar);
        return objD == kotlin.coroutines.intrinsics.c.d() ? objD : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object e(boolean z2, HMSTrackType hMSTrackType, String str, List<String> list, String str2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objE = this.f6277t.e(z2, hMSTrackType, str, list, str2, dVar);
        return objE == kotlin.coroutines.intrinsics.c.d() ? objE : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object f(String str, boolean z2, kotlin.t.d<? super Boolean> dVar) {
        return this.f6277t.f(str, z2, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.f.b
    public Object g(kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        i iVar;
        a aVar;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i2 = iVar.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                iVar.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                iVar = new i(dVar);
            }
        } else {
            iVar = new i(dVar);
        }
        Object obj = iVar.f6292b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = iVar.d;
        if (i3 != 0) {
            if (i3 == 1) {
                aVar = (a) iVar.a;
                kotlin.m.b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
        kotlin.m.b(obj);
        if (U() == TransportState.Disconnected) {
            HMSLogger.b("HMSTransport", "Ignoring leave() call, transport is already in disconnected state");
            return kotlin.q.a;
        }
        live.hms.video.signal.a aVar2 = this.f6277t;
        iVar.a = this;
        iVar.d = 1;
        if (aVar2.g(iVar) == objD) {
            return objD;
        }
        aVar = this;
        iVar.a = null;
        iVar.d = 2;
        if (aVar.c0(iVar) == objD) {
            return objD;
        }
        return kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object h(live.hms.video.sdk.models.m mVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objH = this.f6277t.h(mVar, dVar);
        return objH == kotlin.coroutines.intrinsics.c.d() ? objH : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object i(live.hms.video.sdk.models.c cVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objI = this.f6277t.i(cVar, dVar);
        return objI == kotlin.coroutines.intrinsics.c.d() ? objI : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object j(String str, kotlin.t.d<? super kotlin.q> dVar) {
        Object objJ = this.f6277t.j(str, dVar);
        return objJ == kotlin.coroutines.intrinsics.c.d() ? objJ : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object k(String str, String str2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objK = this.f6277t.k(str, str2, dVar);
        return objK == kotlin.coroutines.intrinsics.c.d() ? objK : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object l(live.hms.video.signal.d.c.a aVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objL = this.f6277t.l(aVar, dVar);
        return objL == kotlin.coroutines.intrinsics.c.d() ? objL : kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.f.b
    public Object m(kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        a0 a0Var;
        a aVar;
        if (dVar instanceof a0) {
            a0Var = (a0) dVar;
            int i2 = a0Var.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                a0Var.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                a0Var = new a0(dVar);
            }
        } else {
            a0Var = new a0(dVar);
        }
        Object obj = a0Var.f6279b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = a0Var.d;
        kotlin.q qVar = null;
        if (i3 == 0) {
            kotlin.m.b(obj);
            live.hms.video.media.tracks.i iVar = this.k;
            if (iVar != null) {
                this.j.remove(iVar);
                a0Var.a = this;
                a0Var.d = 1;
                if (d0(iVar, a0Var) == objD) {
                    return objD;
                }
                aVar = this;
            }
            if (qVar == null) {
                HMSLogger.b("HMSTransport", "No screenshare track present to unpublish");
            }
            return kotlin.q.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aVar = (a) a0Var.a;
        kotlin.m.b(obj);
        aVar.k = null;
        qVar = kotlin.q.a;
        if (qVar == null) {
            HMSLogger.b("HMSTransport", "No screenshare track present to unpublish");
        }
        return kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object n(kotlin.t.d<? super n1> dVar) {
        live.hms.video.a.h.a aVar = this.g;
        if (aVar != null) {
            return aVar.n(dVar);
        }
        kotlin.u.d.l.q("subscribeConnection");
        throw null;
    }

    @Override // live.hms.video.f.b
    public boolean o() {
        return this.f6277t.isConnected();
    }

    @Override // live.hms.video.f.b
    public void p(String str, String str2, String str3) {
        v().h(str, str3, str2);
    }

    @Override // live.hms.video.f.b
    public Object q(Context context, live.hms.video.media.settings.e eVar, HMSTrackType hMSTrackType, kotlin.t.d<? super live.hms.video.media.tracks.i> dVar) throws HMSException {
        live.hms.video.utils.k kVar = new live.hms.video.utils.k();
        if (this.m == null || this.n == null) {
            this.m = live.hms.video.c.d.a.b().h(live.hms.video.utils.o.a.d());
            MediaStream mediaStream = this.m;
            kotlin.u.d.l.c(mediaStream);
            this.n = new live.hms.video.d.a.a(mediaStream);
        }
        if (hMSTrackType == HMSTrackType.AUDIO) {
            live.hms.video.media.settings.b bVarA = eVar.a();
            if (bVarA != null) {
                kVar.a(context, "android.permission.RECORD_AUDIO");
                AudioTrack audioTrackB = live.hms.video.d.a.d.a.b(eVar.a());
                MediaStream mediaStream2 = this.m;
                kotlin.u.d.l.c(mediaStream2);
                mediaStream2.a(audioTrackB);
                live.hms.video.d.a.a aVar = this.n;
                kotlin.u.d.l.c(aVar);
                return new live.hms.video.media.tracks.c(aVar, audioTrackB, bVarA, "regular");
            }
        } else if (hMSTrackType == HMSTrackType.VIDEO) {
            HMSVideoTrackSettings hMSVideoTrackSettingsB = eVar.b();
            if (hMSVideoTrackSettingsB != null) {
                kVar.a(context, "android.permission.CAMERA");
                VideoTrack videoTrackE = live.hms.video.d.a.d.e(live.hms.video.d.a.d.a, false, 1, null);
                MediaStream mediaStream3 = this.m;
                kotlin.u.d.l.c(mediaStream3);
                mediaStream3.b(videoTrackE);
                live.hms.video.media.tracks.j jVarC = live.hms.video.d.a.d.a.c(context, hMSVideoTrackSettingsB, v());
                live.hms.video.d.a.a aVar2 = this.n;
                kotlin.u.d.l.c(aVar2);
                return new live.hms.video.media.tracks.e(aVar2, videoTrackE, hMSVideoTrackSettingsB, jVarC, "regular");
            }
            HMSLogger.b("HMSTransport", "getLocalTrackByType :: Video Settings of HMSTrackSettings is null");
        }
        return null;
    }

    @Override // live.hms.video.f.b
    public Object r(live.hms.video.media.tracks.i iVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        HMSLogger.a("HMSTransport", "publish: screenshare track=" + iVar + " STARTING");
        if (this.j.contains(iVar)) {
            return kotlin.q.a;
        }
        this.k = iVar;
        this.j.add(iVar);
        Object objY = Y(iVar, dVar);
        return objY == kotlin.coroutines.intrinsics.c.d() ? objY : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object s(kotlin.t.d<? super n1> dVar) {
        live.hms.video.a.f.a aVar = this.f;
        if (aVar != null) {
            return aVar.n(dVar);
        }
        kotlin.u.d.l.q("publishConnection");
        throw null;
    }

    @Override // live.hms.video.f.b
    public Object t(Context context, live.hms.video.media.settings.e eVar, Intent intent, Notification notification, kotlin.t.d<? super live.hms.video.media.tracks.i> dVar) {
        HMSVideoTrackSettings hMSVideoTrackSettingsB = eVar.b();
        if (hMSVideoTrackSettingsB == null) {
            HMSLogger.b("HMSTransport", "getScreenShareTrack :: Video Settings of HMSTrackSettings is null");
            return null;
        }
        VideoTrack videoTrackD = live.hms.video.d.a.d.a.d(true);
        MediaStream mediaStreamH = live.hms.video.c.d.a.b().h(live.hms.video.utils.o.a.d());
        kotlin.u.d.l.d(mediaStreamH, "nativeStream");
        return new live.hms.video.media.tracks.e(new live.hms.video.d.a.a(mediaStreamH), videoTrackD, hMSVideoTrackSettingsB, live.hms.video.d.a.d.a.f(context, intent, hMSVideoTrackSettingsB, notification, new d(this.a)), PaymentConstants.Event.SCREEN);
    }

    @Override // live.hms.video.f.b
    public Object u(String str, String str2, boolean z2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objO = this.f6277t.o(str, z2, str2, dVar);
        return objO == kotlin.coroutines.intrinsics.c.d() ? objO : kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public live.hms.video.b.c v() {
        return this.i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0172  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:60:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0208  */
    /* JADX WARN: Code duplicated, block: B:78:0x020d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // live.hms.video.f.b
    public Object w(String str, String str2, String str3, String str4, boolean z2, String str5, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        g gVar;
        Object obj;
        String str6;
        String str7;
        a aVar;
        int i2;
        boolean z3;
        String str8;
        String str9;
        boolean z4;
        Object obj2;
        a aVar2;
        a aVar3;
        MediaConstraints mediaConstraintsD;
        live.hms.video.connection.models.a.C0363a c0363a;
        live.hms.video.signal.c.b bVar;
        live.hms.video.connection.models.a aVarA;
        MediaConstraints mediaConstraints;
        String str10;
        HMSException hMSException;
        a aVar4;
        boolean z5;
        String str11;
        h hVar;
        a aVar5;
        TransportFailureCategory transportFailureCategory;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i3 = gVar.j;
            if ((i3 & RecyclerView.UNDEFINED_DURATION) != 0) {
                gVar.j = i3 - RecyclerView.UNDEFINED_DURATION;
            } else {
                gVar = new g(dVar);
            }
        } else {
            gVar = new g(dVar);
        }
        g gVar2 = gVar;
        Object obj3 = gVar2.h;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i4 = gVar2.j;
        if (i4 == 0) {
            kotlin.m.b(obj3);
            if (U() == TransportState.Failed) {
                a0(TransportState.Disconnected);
            }
            this.p.i(RetrySchedulerState.JOINED);
            if (!kotlin.collections.j.n(new TransportState[]{TransportState.Disconnected, TransportState.Reconnecting, TransportState.Connected}, U())) {
                throw ErrorFactory.e.b(ErrorFactory.e.a, ErrorFactory.Action.JOIN, kotlin.u.d.l.l("Cannot join a meeting in ", U()), null, null, 12, null);
            }
            if (U() == TransportState.Disconnected) {
                a0(TransportState.Connecting);
                obj = null;
                live.hms.video.f.c.a.a(this.a, U(), null, 2, null);
            } else {
                obj = null;
            }
            new live.hms.video.transport.models.b(str, str2, str3, str4, str5, z2);
            HMSLogger.a("HMSTransport", "join: started ⏰");
            if (!this.f6277t.isConnected() || this.l == null) {
                try {
                    gVar2.a = this;
                    gVar2.f6288b = str;
                    gVar2.c = str3;
                    gVar2.d = str4;
                    gVar2.f6289e = this;
                    gVar2.f = this;
                    gVar2.g = z2;
                    gVar2.j = 1;
                    i2 = 2;
                    z3 = true;
                    str6 = "HMSTransport";
                    try {
                        Object objA = live.hms.video.f.b.a.a(this, str, str5, str2, null, null, gVar2, 8, null);
                        if (objA == objD) {
                            return objD;
                        }
                        str8 = str3;
                        str9 = str4;
                        z4 = z2;
                        obj2 = objA;
                        aVar2 = this;
                        aVar3 = aVar2;
                        str7 = str;
                        aVar2.l = (live.hms.video.signal.c.b) obj2;
                    } catch (HMSException e2) {
                        e = e2;
                        str7 = str;
                        aVar = this;
                        HMSLogger.a.c(str6, "join: failed ❌ [token=" + str7 + ']', e);
                        live.hms.video.b.c cVarV = aVar.v();
                        cVarV.f(live.hms.video.b.b.a.c(e, RetrySchedulerState.JOINED));
                        cVarV.d();
                        aVar.a0(TransportState.Failed);
                        throw e;
                    }
                } catch (HMSException e3) {
                    e = e3;
                    str6 = "HMSTransport";
                }
            } else {
                str7 = str;
                str8 = str3;
                str9 = str4;
                z4 = z2;
                str6 = "HMSTransport";
                aVar3 = this;
                z3 = true;
                i2 = 2;
            }
            mediaConstraintsD = live.hms.video.c.g.a.d();
            c0363a = live.hms.video.connection.models.a.a;
            bVar = aVar3.l;
            if (bVar != null) {
                kotlin.u.d.l.q("initConfig");
                throw null;
            }
            aVarA = c0363a.a(bVar);
            if (!z4) {
                z3 = false;
            }
            gVar2.a = aVar3;
            gVar2.f6288b = str7;
            gVar2.c = str8;
            gVar2.d = str9;
            gVar2.f6289e = mediaConstraintsD;
            gVar2.f = aVarA;
            gVar2.g = z4;
            gVar2.j = i2;
            if (aVar3.W(str8, str9, aVarA, z3, mediaConstraintsD, gVar2) == objD) {
                return objD;
            }
        } else if (i4 == 1) {
            boolean z6 = gVar2.g;
            a aVar6 = (a) gVar2.f;
            str9 = (String) gVar2.d;
            str8 = (String) gVar2.c;
            String str12 = (String) gVar2.f6288b;
            aVar = (a) gVar2.a;
            try {
                kotlin.m.b(obj3);
                aVar2 = aVar6;
                aVar3 = aVar;
                i2 = 2;
                obj2 = obj3;
                z4 = z6;
                str7 = str12;
                z3 = true;
                str6 = "HMSTransport";
                try {
                    aVar2.l = (live.hms.video.signal.c.b) obj2;
                    mediaConstraintsD = live.hms.video.c.g.a.d();
                    c0363a = live.hms.video.connection.models.a.a;
                    bVar = aVar3.l;
                    if (bVar != null) {
                        kotlin.u.d.l.q("initConfig");
                        throw null;
                    }
                    aVarA = c0363a.a(bVar);
                    if (!z4) {
                        z3 = false;
                    }
                    try {
                        gVar2.a = aVar3;
                        gVar2.f6288b = str7;
                        gVar2.c = str8;
                        gVar2.d = str9;
                        gVar2.f6289e = mediaConstraintsD;
                        gVar2.f = aVarA;
                        gVar2.g = z4;
                        gVar2.j = i2;
                        if (aVar3.W(str8, str9, aVarA, z3, mediaConstraintsD, gVar2) == objD) {
                            return objD;
                        }
                    } catch (HMSException e4) {
                        mediaConstraints = mediaConstraintsD;
                        str10 = str9;
                        String str13 = str7;
                        hMSException = e4;
                        aVar4 = aVar3;
                        z5 = z4;
                        str11 = str13;
                        HMSLogger.a.c(str6, "join: failed ❌ [token=" + str11 + ']', hMSException);
                        if (aVar4.b0(hMSException)) {
                            aVar4.T(hMSException);
                            throw null;
                        }
                        hVar = aVar4.new h(str8, str10, aVarA, z5, mediaConstraints, null);
                        transportFailureCategory = TransportFailureCategory.JoinAPIFailed;
                        gVar2.a = aVar4;
                        gVar2.f6288b = hMSException;
                        gVar2.c = null;
                        gVar2.d = null;
                        gVar2.f6289e = null;
                        gVar2.f = null;
                        gVar2.j = 3;
                        if (aVar4.Z(hMSException, transportFailureCategory, hVar, gVar2) == objD) {
                            return objD;
                        }
                        aVar5 = aVar4;
                        aVar3 = aVar5;
                    }
                } catch (HMSException e5) {
                    e = e5;
                    aVar = aVar3;
                    HMSLogger.a.c(str6, "join: failed ❌ [token=" + str7 + ']', e);
                    live.hms.video.b.c cVarV2 = aVar.v();
                    cVarV2.f(live.hms.video.b.b.a.c(e, RetrySchedulerState.JOINED));
                    cVarV2.d();
                    aVar.a0(TransportState.Failed);
                    throw e;
                }
            } catch (HMSException e6) {
                e = e6;
                str7 = str12;
                str6 = "HMSTransport";
                HMSLogger.a.c(str6, "join: failed ❌ [token=" + str7 + ']', e);
                live.hms.video.b.c cVarV3 = aVar.v();
                cVarV3.f(live.hms.video.b.b.a.c(e, RetrySchedulerState.JOINED));
                cVarV3.d();
                aVar.a0(TransportState.Failed);
                throw e;
            }
        } else if (i4 == 2) {
            boolean z7 = gVar2.g;
            live.hms.video.connection.models.a aVar7 = (live.hms.video.connection.models.a) gVar2.f;
            MediaConstraints mediaConstraints2 = (MediaConstraints) gVar2.f6289e;
            String str14 = (String) gVar2.d;
            String str15 = (String) gVar2.c;
            String str16 = (String) gVar2.f6288b;
            a aVar8 = (a) gVar2.a;
            try {
                kotlin.m.b(obj3);
                aVar3 = aVar8;
                i2 = 2;
                str6 = "HMSTransport";
            } catch (HMSException e7) {
                aVarA = aVar7;
                str10 = str14;
                str8 = str15;
                str11 = str16;
                i2 = 2;
                z5 = z7;
                hMSException = e7;
                aVar4 = aVar8;
                str6 = "HMSTransport";
                mediaConstraints = mediaConstraints2;
                HMSLogger.a.c(str6, "join: failed ❌ [token=" + str11 + ']', hMSException);
                if (aVar4.b0(hMSException)) {
                    aVar4.T(hMSException);
                    throw null;
                }
                hVar = aVar4.new h(str8, str10, aVarA, z5, mediaConstraints, null);
                try {
                    transportFailureCategory = TransportFailureCategory.JoinAPIFailed;
                    gVar2.a = aVar4;
                    gVar2.f6288b = hMSException;
                    gVar2.c = null;
                    gVar2.d = null;
                    gVar2.f6289e = null;
                    gVar2.f = null;
                    gVar2.j = 3;
                    if (aVar4.Z(hMSException, transportFailureCategory, hVar, gVar2) == objD) {
                        return objD;
                    }
                    aVar5 = aVar4;
                    aVar3 = aVar5;
                } catch (HMSException unused) {
                    aVar5 = aVar4;
                    aVar5.T(hMSException);
                    throw null;
                }
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hMSException = (HMSException) gVar2.f6288b;
            aVar5 = (a) gVar2.a;
            try {
                kotlin.m.b(obj3);
                str6 = "HMSTransport";
                i2 = 2;
                aVar3 = aVar5;
            } catch (HMSException unused2) {
                aVar5.T(hMSException);
                throw null;
            }
        }
        HMSLogger.a(str6, "join: successful ✅");
        aVar3.a0(TransportState.Joined);
        live.hms.video.f.c.a.a(aVar3.a, aVar3.U(), null, i2, null);
        return kotlin.q.a;
    }

    @Override // live.hms.video.f.b
    public Object x(String str, String str2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objS = this.f6277t.s(str, str2, dVar);
        return objS == kotlin.coroutines.intrinsics.c.d() ? objS : kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.f.b
    public Object y(live.hms.video.media.tracks.i[] iVarArr, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        z zVar;
        a aVar;
        live.hms.video.media.tracks.i[] iVarArr2;
        int length;
        Object obj;
        int i2;
        if (dVar instanceof z) {
            zVar = (z) dVar;
            int i3 = zVar.g;
            if ((i3 & RecyclerView.UNDEFINED_DURATION) != 0) {
                zVar.g = i3 - RecyclerView.UNDEFINED_DURATION;
            } else {
                zVar = new z(dVar);
            }
        } else {
            zVar = new z(dVar);
        }
        Object obj2 = zVar.f6312e;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i4 = zVar.g;
        if (i4 == 0) {
            kotlin.m.b(obj2);
            aVar = this;
            iVarArr2 = iVarArr;
            length = iVarArr.length;
            obj = objD;
            i2 = 0;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = zVar.d;
            int i5 = zVar.c;
            live.hms.video.media.tracks.i[] iVarArr3 = (live.hms.video.media.tracks.i[]) zVar.f6311b;
            aVar = (a) zVar.a;
            kotlin.m.b(obj2);
            iVarArr2 = iVarArr3;
            i2 = i5;
            obj = objD;
        }
        while (i2 < length) {
            live.hms.video.media.tracks.i iVar = iVarArr2[i2];
            i2++;
            aVar.j.remove(iVar);
            zVar.a = aVar;
            zVar.f6311b = iVarArr2;
            zVar.c = i2;
            zVar.d = length;
            zVar.g = 1;
            if (aVar.d0(iVar, zVar) == obj) {
                return obj;
            }
        }
        return kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b3 A[Catch: HMSException -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {HMSException -> 0x003f, blocks: (B:13:0x003a, B:38:0x00b3), top: B:52:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // live.hms.video.f.b
    public Object z(String str, String str2, String str3, RetrySchedulerState retrySchedulerState, live.hms.video.sdk.models.w wVar, kotlin.t.d<? super live.hms.video.signal.c.b> dVar) throws Exception {
        b bVar;
        String str4;
        String str5;
        String str6;
        a aVar;
        a aVar2;
        kotlin.u.d.x xVar;
        TransportFailureCategory transportFailureCategory;
        c cVar;
        live.hms.video.signal.c.b bVar2;
        String str7 = str;
        String str8 = str2;
        String str9 = str3;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i2 = bVar.g;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                bVar.g = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objV = bVar.f6281e;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = bVar.g;
        try {
            try {
                if (i3 == 0) {
                    kotlin.m.b(objV);
                    this.d = wVar;
                    try {
                        this.c = new live.hms.video.transport.models.a(str7, str9, str8);
                        this.p.i(retrySchedulerState);
                        bVar.a = this;
                        bVar.f6280b = str7;
                        bVar.c = str8;
                        bVar.d = str9;
                        bVar.g = 1;
                        objV = V(str7, str8, str9, bVar);
                        if (objV == objD) {
                            return objD;
                        }
                        aVar2 = this;
                    } catch (HMSException e2) {
                        e = e2;
                        str4 = str7;
                        str5 = str8;
                        str6 = str9;
                        aVar = this;
                        xVar = new kotlin.u.d.x();
                        transportFailureCategory = TransportFailureCategory.ConnectFailed;
                        cVar = new c(xVar, aVar, str4, str5, str6, null);
                        if (!aVar.b0(e)) {
                            throw e;
                        }
                        bVar.a = aVar;
                        bVar.f6280b = xVar;
                        bVar.c = null;
                        bVar.d = null;
                        bVar.g = 2;
                        if (aVar.Z(e, transportFailureCategory, cVar, bVar) == objD) {
                            return objD;
                        }
                        T t2 = xVar.a;
                        kotlin.u.d.l.c(t2);
                        bVar2 = (live.hms.video.signal.c.b) t2;
                        aVar2 = aVar;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        xVar = (kotlin.u.d.x) bVar.f6280b;
                        aVar = (a) bVar.a;
                        kotlin.m.b(objV);
                        T t3 = xVar.a;
                        kotlin.u.d.l.c(t3);
                        bVar2 = (live.hms.video.signal.c.b) t3;
                        aVar2 = aVar;
                        aVar2.l = bVar2;
                        return bVar2;
                    }
                    String str10 = (String) bVar.d;
                    str8 = (String) bVar.c;
                    String str11 = (String) bVar.f6280b;
                    aVar2 = (a) bVar.a;
                    try {
                        kotlin.m.b(objV);
                        str9 = str10;
                        str7 = str11;
                    } catch (HMSException e3) {
                        e = e3;
                        str6 = str10;
                        str5 = str8;
                        str4 = str11;
                        aVar = aVar2;
                        xVar = new kotlin.u.d.x();
                        transportFailureCategory = TransportFailureCategory.ConnectFailed;
                        cVar = new c(xVar, aVar, str4, str5, str6, null);
                        if (!aVar.b0(e)) {
                            throw e;
                        }
                        bVar.a = aVar;
                        bVar.f6280b = xVar;
                        bVar.c = null;
                        bVar.d = null;
                        bVar.g = 2;
                        if (aVar.Z(e, transportFailureCategory, cVar, bVar) == objD) {
                            return objD;
                        }
                        T t4 = xVar.a;
                        kotlin.u.d.l.c(t4);
                        bVar2 = (live.hms.video.signal.c.b) t4;
                        aVar2 = aVar;
                        aVar2.l = bVar2;
                        return bVar2;
                    }
                }
                bVar2 = (live.hms.video.signal.c.b) objV;
            } catch (HMSException e4) {
                e = e4;
                str4 = str7;
                str5 = str8;
                str6 = str9;
                aVar = aVar2;
                xVar = new kotlin.u.d.x();
                transportFailureCategory = TransportFailureCategory.ConnectFailed;
                cVar = new c(xVar, aVar, str4, str5, str6, null);
                if (!aVar.b0(e)) {
                    throw e;
                }
                bVar.a = aVar;
                bVar.f6280b = xVar;
                bVar.c = null;
                bVar.d = null;
                bVar.g = 2;
                if (aVar.Z(e, transportFailureCategory, cVar, bVar) == objD) {
                    return objD;
                }
                T t5 = xVar.a;
                kotlin.u.d.l.c(t5);
                bVar2 = (live.hms.video.signal.c.b) t5;
                aVar2 = aVar;
            }
            aVar2.l = bVar2;
            return bVar2;
        } catch (HMSException e5) {
            throw e5;
        }
    }
}
