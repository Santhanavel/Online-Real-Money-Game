package live.hms.video.a.h;

import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.m;
import kotlin.q;
import kotlin.t.j.a.d;
import kotlin.t.j.a.f;
import kotlin.u.d.l;
import live.hms.video.connection.models.HMSConnectionRole;
import org.webrtc.PeerConnection;

/* JADX INFO: compiled from: HMSSubscribeConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends live.hms.video.a.b {
    private live.hms.video.a.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f6135e;
    private final PeerConnection f;

    /* JADX INFO: renamed from: live.hms.video.a.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSSubscribeConnection.kt */
    @f(c = "live.hms.video.connection.subscribe.HMSSubscribeConnection", f = "HMSSubscribeConnection.kt", l = {150}, m = "close")
    static final class C0361a extends d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6136b;
        int d;

        C0361a(kotlin.t.d<? super C0361a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6136b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.c(this);
        }
    }

    /* JADX INFO: compiled from: HMSSubscribeConnection.kt */
    public static final class b extends live.hms.video.a.e.a {
        final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(live.hms.video.a.h.b bVar, a aVar, c cVar, live.hms.video.signal.a aVar2, HMSConnectionRole hMSConnectionRole) {
            super(hMSConnectionRole);
            this.a = cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(live.hms.video.signal.a aVar, PeerConnection.RTCConfiguration rTCConfiguration, live.hms.video.a.h.b bVar, c cVar) {
        super(HMSConnectionRole.SUBSCRIBE, aVar);
        l.e(aVar, "signal");
        l.e(rTCConfiguration, PaymentConstants.Category.CONFIG);
        l.e(bVar, "observer");
        l.e(cVar, "remoteTrackFactory");
        new HashMap();
        new ArrayList();
        this.f6135e = new b(bVar, this, cVar, aVar, k());
        PeerConnection peerConnectionJ = live.hms.video.c.d.a.b().j(rTCConfiguration, this.f6135e);
        l.c(peerConnectionJ);
        l.d(peerConnectionJ, "HMSPeerConnectionFactory.factory\n    .createPeerConnection(config, nativeObserver)!!");
        this.f = peerConnectionJ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.a.b
    public Object c(kotlin.t.d<? super q> dVar) throws Throwable {
        C0361a c0361a;
        a aVar;
        if (dVar instanceof C0361a) {
            c0361a = (C0361a) dVar;
            int i = c0361a.d;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                c0361a.d = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                c0361a = new C0361a(dVar);
            }
        } else {
            c0361a = new C0361a(dVar);
        }
        Object obj = c0361a.f6136b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = c0361a.d;
        if (i2 == 0) {
            m.b(obj);
            c0361a.a = this;
            c0361a.d = 1;
            if (super.c(c0361a) == objD) {
                return objD;
            }
            aVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) c0361a.a;
            m.b(obj);
        }
        live.hms.video.a.c cVar = aVar.d;
        if (cVar != null) {
            cVar.a();
        }
        return q.a;
    }

    @Override // live.hms.video.a.b
    public PeerConnection i() {
        return this.f;
    }
}
