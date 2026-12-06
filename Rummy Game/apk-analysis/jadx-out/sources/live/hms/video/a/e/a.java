package live.hms.video.a.e;

import kotlin.u.d.l;
import live.hms.video.connection.models.HMSConnectionRole;
import org.webrtc.PeerConnection;

/* JADX INFO: compiled from: HMSPeerConnectionObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a implements PeerConnection.Observer {
    public a(HMSConnectionRole hMSConnectionRole) {
        l.e(hMSConnectionRole, "role");
    }
}
