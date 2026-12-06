package live.hms.video.e;

import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;

/* JADX INFO: compiled from: HMSPreviewListener.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface g extends j {
    void a(HMSRoomUpdate hMSRoomUpdate, live.hms.video.sdk.models.q qVar);

    void b(HMSPeerUpdate hMSPeerUpdate, live.hms.video.sdk.models.l lVar);

    void c(live.hms.video.sdk.models.q qVar, live.hms.video.media.tracks.i[] iVarArr);
}
