package live.hms.video.signal;

import com.google.gson.JsonObject;
import kotlin.q;
import kotlin.t.d;
import live.hms.video.connection.models.HMSSessionDescription;
import live.hms.video.connection.models.c;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: ISignalEventsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void a(JsonObject jsonObject);

    void b(HMSException hMSException);

    void c(c cVar);

    void d(HMSException hMSException);

    Object e(HMSSessionDescription hMSSessionDescription, d<? super q> dVar);
}
