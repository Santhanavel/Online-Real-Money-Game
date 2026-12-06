package live.hms.video.f;

import com.google.gson.JsonObject;
import live.hms.video.error.HMSException;
import live.hms.video.transport.models.TransportState;

/* JADX INFO: compiled from: ITransportObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {

    /* JADX INFO: compiled from: ITransportObserver.kt */
    public static final class a {
        public static /* synthetic */ void a(c cVar, TransportState transportState, HMSException hMSException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStateChange");
            }
            if ((i & 2) != 0) {
                hMSException = null;
            }
            cVar.e(transportState, hMSException);
        }
    }

    void a(JsonObject jsonObject);

    void b();

    void c(live.hms.video.media.tracks.d dVar);

    void d(HMSException hMSException);

    void e(TransportState transportState, HMSException hMSException);
}
