package live.hms.video.e;

import live.hms.video.error.HMSException;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;

/* JADX INFO: compiled from: HMSUpdateListener.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface i extends j {

    /* JADX INFO: compiled from: HMSUpdateListener.kt */
    public static final class a {
        public static void a(i iVar, live.hms.video.sdk.models.o oVar) {
            kotlin.u.d.l.e(iVar, "this");
            kotlin.u.d.l.e(oVar, "notification");
        }
    }

    void a(HMSRoomUpdate hMSRoomUpdate, live.hms.video.sdk.models.q qVar);

    void b(HMSPeerUpdate hMSPeerUpdate, live.hms.video.sdk.models.l lVar);

    void d(HMSTrackUpdate hMSTrackUpdate, live.hms.video.media.tracks.i iVar, live.hms.video.sdk.models.l lVar);

    void e(HMSException hMSException);

    void g(live.hms.video.sdk.models.i iVar);

    void h(live.hms.video.sdk.models.q qVar);

    void i(live.hms.video.sdk.models.o oVar);

    void j(live.hms.video.sdk.models.p pVar);

    void k(live.hms.video.sdk.models.a0.a aVar);

    void m();
}
