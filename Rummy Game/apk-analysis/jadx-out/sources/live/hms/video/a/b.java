package live.hms.video.a;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import kotlin.u.d.l;
import kotlinx.coroutines.w;
import kotlinx.coroutines.y;
import live.hms.video.connection.models.HMSConnectionRole;
import live.hms.video.error.ErrorFactory;
import live.hms.video.utils.HMSLogger;
import org.webrtc.IceCandidate;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SessionDescription;
import org.webrtc.n1;

/* JADX INFO: compiled from: HMSConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    private final HMSConnectionRole a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final live.hms.video.signal.a f6063b;
    private final ArrayList<IceCandidate> c;

    /* JADX INFO: compiled from: HMSConnection.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSConnectionRole.values().length];
            iArr[HMSConnectionRole.PUBLISH.ordinal()] = 1;
            iArr[HMSConnectionRole.SUBSCRIBE.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: live.hms.video.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSConnection.kt */
    public static final class C0351b extends live.hms.video.a.e.b {
        C0351b(w<SessionDescription> wVar, b bVar, HMSConnectionRole hMSConnectionRole) {
            super(hMSConnectionRole);
        }
    }

    /* JADX INFO: compiled from: HMSConnection.kt */
    public static final class c extends live.hms.video.a.e.b {
        c(b bVar, w<SessionDescription> wVar, HMSConnectionRole hMSConnectionRole) {
            super(hMSConnectionRole);
        }
    }

    /* JADX INFO: compiled from: HMSConnection.kt */
    public static final class d extends live.hms.video.a.e.b {
        d(w<Boolean> wVar, b bVar, HMSConnectionRole hMSConnectionRole) {
            super(hMSConnectionRole);
        }
    }

    /* JADX INFO: compiled from: HMSConnection.kt */
    public static final class e extends live.hms.video.a.e.b {
        e(w<Boolean> wVar, b bVar, HMSConnectionRole hMSConnectionRole) {
            super(hMSConnectionRole);
        }
    }

    public b(HMSConnectionRole hMSConnectionRole, live.hms.video.signal.a aVar) {
        l.e(hMSConnectionRole, "role");
        l.e(aVar, "signal");
        this.a = hMSConnectionRole;
        this.f6063b = aVar;
        int i = a.a[hMSConnectionRole.ordinal()];
        if (i == 1) {
            ErrorFactory.Action action = ErrorFactory.Action.PUBLISH;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ErrorFactory.Action action2 = ErrorFactory.Action.SUBSCRIBE;
        }
        this.c = new ArrayList<>();
    }

    static /* synthetic */ Object d(b bVar, kotlin.t.d dVar) {
        bVar.i().c();
        return q.a;
    }

    public final boolean a(IceCandidate iceCandidate) {
        l.e(iceCandidate, "candidate");
        return i().a(iceCandidate);
    }

    public final RtpTransceiver b(MediaStreamTrack mediaStreamTrack, RtpTransceiver.RtpTransceiverInit rtpTransceiverInit) {
        l.e(mediaStreamTrack, "track");
        l.e(rtpTransceiverInit, "init");
        RtpTransceiver rtpTransceiverB = i().b(mediaStreamTrack, rtpTransceiverInit);
        l.d(rtpTransceiverB, "nativeConnection.addTransceiver(track, init)");
        return rtpTransceiverB;
    }

    public Object c(kotlin.t.d<? super q> dVar) {
        return d(this, dVar);
    }

    public final Object e(MediaConstraints mediaConstraints, kotlin.t.d<? super SessionDescription> dVar) {
        HMSLogger.a.n("HMSConnection", "[role=" + k() + "] createAnswer: constraints=" + mediaConstraints);
        w wVarB = y.b(null, 1, null);
        i().d(new C0351b(wVarB, this, k()), mediaConstraints);
        return wVarB.s(dVar);
    }

    public final Object f(MediaConstraints mediaConstraints, kotlin.t.d<? super SessionDescription> dVar) {
        HMSLogger.a.n("HMSConnection", "[role=" + k() + "] createOffer: constraints=" + mediaConstraints);
        w wVarB = y.b(null, 1, null);
        i().g(new c(this, wVarB, k()), mediaConstraints);
        return wVarB.s(dVar);
    }

    public final ArrayList<IceCandidate> g() {
        return this.c;
    }

    public final PeerConnection.IceConnectionState h() {
        PeerConnection.IceConnectionState iceConnectionStateK = i().k();
        l.d(iceConnectionStateK, "nativeConnection.iceConnectionState()");
        return iceConnectionStateK;
    }

    public abstract PeerConnection i();

    public final SessionDescription j() {
        return i().h();
    }

    public final HMSConnectionRole k() {
        return this.a;
    }

    public final List<RtpSender> l() {
        List<RtpSender> listI = i().i();
        l.d(listI, "nativeConnection.senders");
        return listI;
    }

    public final live.hms.video.signal.a m() {
        return this.f6063b;
    }

    public final Object n(kotlin.t.d<? super n1> dVar) {
        final w wVarB = y.b(null, 1, null);
        i().j(new RTCStatsCollectorCallback() { // from class: live.hms.video.a.a
        });
        return wVarB.s(dVar);
    }

    public final boolean o(RtpSender rtpSender) {
        l.e(rtpSender, "sender");
        return i().l(rtpSender);
    }

    public final Object p(SessionDescription sessionDescription, kotlin.t.d<? super q> dVar) {
        HMSLogger.a.n("HMSConnection", "[role=" + k() + "] setLocalDescription with type=" + sessionDescription.a + " [size=" + sessionDescription.f6834b.length() + "] description=" + ((Object) sessionDescription.f6834b));
        w wVarB = y.b(null, 1, null);
        i().m(new d(wVarB, this, k()), sessionDescription);
        Object objS = wVarB.s(dVar);
        return objS == kotlin.coroutines.intrinsics.c.d() ? objS : q.a;
    }

    public final Object q(SessionDescription sessionDescription, kotlin.t.d<? super q> dVar) {
        HMSLogger.a.n("HMSConnection", "[role=" + k() + "] setRemoteDescription with type=" + sessionDescription.a + " [size=" + sessionDescription.f6834b.length() + "] description=" + ((Object) sessionDescription.f6834b));
        w wVarB = y.b(null, 1, null);
        i().n(new e(wVarB, this, k()), sessionDescription);
        Object objS = wVarB.s(dVar);
        return objS == kotlin.coroutines.intrinsics.c.d() ? objS : q.a;
    }
}
