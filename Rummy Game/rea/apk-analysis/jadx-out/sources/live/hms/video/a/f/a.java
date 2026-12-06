package live.hms.video.a.f;

import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.AppsFlyerProperties;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.m;
import kotlin.q;
import kotlin.t.j.a.d;
import kotlin.t.j.a.f;
import kotlin.u.d.l;
import live.hms.video.connection.models.HMSConnectionRole;
import live.hms.video.utils.HMSLogger;
import org.webrtc.DataChannel;
import org.webrtc.PeerConnection;

/* JADX INFO: compiled from: HMSPublishConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends live.hms.video.a.b {
    private final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PeerConnection f6123e;
    private final live.hms.video.a.c f;

    /* JADX INFO: renamed from: live.hms.video.a.f.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSPublishConnection.kt */
    public static final class C0360a implements live.hms.video.a.c.b {
        C0360a() {
        }
    }

    /* JADX INFO: compiled from: HMSPublishConnection.kt */
    @f(c = "live.hms.video.connection.publish.HMSPublishConnection", f = "HMSPublishConnection.kt", l = {95}, m = "close")
    static final class b extends d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6124b;
        int d;

        b(kotlin.t.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6124b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return a.this.c(this);
        }
    }

    /* JADX INFO: compiled from: HMSPublishConnection.kt */
    public static final class c extends live.hms.video.a.e.a {
        c(a aVar, live.hms.video.signal.a aVar2, live.hms.video.a.f.b bVar, HMSConnectionRole hMSConnectionRole) {
            super(hMSConnectionRole);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(live.hms.video.signal.a aVar, PeerConnection.RTCConfiguration rTCConfiguration, live.hms.video.a.f.b bVar) {
        super(HMSConnectionRole.PUBLISH, aVar);
        l.e(aVar, "signal");
        l.e(rTCConfiguration, PaymentConstants.Category.CONFIG);
        l.e(bVar, "observer");
        this.d = new c(this, aVar, bVar, k());
        PeerConnection peerConnectionJ = live.hms.video.c.d.a.b().j(rTCConfiguration, this.d);
        l.c(peerConnectionJ);
        l.d(peerConnectionJ, "HMSPeerConnectionFactory.factory\n    .createPeerConnection(config, nativeObserver)!!");
        this.f6123e = peerConnectionJ;
        DataChannel dataChannelE = i().e("ion-sfu", new DataChannel.Init());
        HMSLogger.a.e("HMSPublishConnection", "Created data-channel `ion-sfu`");
        l.d(dataChannelE, AppsFlyerProperties.CHANNEL);
        this.f = new live.hms.video.a.c(dataChannelE, new C0360a(), l.l("role=", k()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // live.hms.video.a.b
    public Object c(kotlin.t.d<? super q> dVar) throws Throwable {
        b bVar;
        a aVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i = bVar.d;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                bVar.d = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f6124b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = bVar.d;
        if (i2 == 0) {
            m.b(obj);
            bVar.a = this;
            bVar.d = 1;
            if (super.c(bVar) == objD) {
                return objD;
            }
            aVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) bVar.a;
            m.b(obj);
        }
        aVar.f.a();
        return q.a;
    }

    @Override // live.hms.video.a.b
    public PeerConnection i() {
        return this.f6123e;
    }
}
