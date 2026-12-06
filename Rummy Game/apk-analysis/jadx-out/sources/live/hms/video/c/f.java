package live.hms.video.c;

import java.util.List;
import kotlin.collections.n;
import kotlin.u.d.l;
import live.hms.video.utils.HMSLogger;
import org.webrtc.PeerConnection;

/* JADX INFO: compiled from: IceCandidateFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final f a;

    static {
        f fVar = new f();
        a = fVar;
        n.d(fVar.a(n.d("stun:stun.stunprotocol.org:3478")));
    }

    private f() {
    }

    public final PeerConnection.b a(List<String> list) {
        l.e(list, "urls");
        HMSLogger.a("IceCandidateFactory", l.l("Building stun server with urls=", list));
        PeerConnection.b bVarA = PeerConnection.b.a(list).a();
        l.d(bVarA, "builder.createIceServer()");
        return bVarA;
    }

    public final PeerConnection.b b(List<String> list, String str, String str2) {
        l.e(list, "urls");
        l.e(str, "username");
        l.e(str2, "password");
        HMSLogger.a("IceCandidateFactory", l.l("Building turn server with urls=", list));
        PeerConnection.b.a aVarA = PeerConnection.b.a(list);
        aVarA.c(str);
        aVarA.b(str2);
        PeerConnection.b bVarA = aVarA.a();
        l.d(bVarA, "builder.createIceServer()");
        return bVarA;
    }
}
