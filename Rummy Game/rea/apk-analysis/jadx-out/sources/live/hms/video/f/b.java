package live.hms.video.f;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import java.util.List;
import kotlin.q;
import live.hms.video.media.settings.e;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.media.tracks.i;
import live.hms.video.sdk.models.enums.RetrySchedulerState;
import live.hms.video.sdk.models.m;
import live.hms.video.sdk.models.w;
import org.webrtc.n1;

/* JADX INFO: compiled from: ITransport.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: ITransport.kt */
    public static final class a {
        public static /* synthetic */ Object a(b bVar, String str, String str2, String str3, RetrySchedulerState retrySchedulerState, w wVar, kotlin.t.d dVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
            }
            if ((i & 2) != 0) {
                str2 = "https://prod-init.100ms.live/init";
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                retrySchedulerState = RetrySchedulerState.PREVIEW;
            }
            return bVar.z(str, str4, str3, retrySchedulerState, wVar, dVar);
        }

        public static /* synthetic */ void b(b bVar, String str, String str2, String str3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAnalyticsParams");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            bVar.p(str, str2, str3);
        }
    }

    Object A(i[] iVarArr, kotlin.t.d<? super List<? extends i>> dVar);

    Object a(live.hms.video.sdk.models.c cVar, kotlin.t.d<? super q> dVar);

    Object b(i iVar, String str, boolean z, kotlin.t.d<? super q> dVar);

    Object c(String str, kotlin.t.d<? super q> dVar);

    Object d(kotlin.t.d<? super q> dVar);

    Object e(boolean z, HMSTrackType hMSTrackType, String str, List<String> list, String str2, kotlin.t.d<? super q> dVar);

    Object f(String str, boolean z, kotlin.t.d<? super Boolean> dVar);

    Object g(kotlin.t.d<? super q> dVar);

    Object h(m mVar, kotlin.t.d<? super q> dVar);

    Object i(live.hms.video.sdk.models.c cVar, kotlin.t.d<? super q> dVar);

    Object j(String str, kotlin.t.d<? super q> dVar);

    Object k(String str, String str2, kotlin.t.d<? super q> dVar);

    Object l(live.hms.video.signal.d.c.a aVar, kotlin.t.d<? super q> dVar);

    Object m(kotlin.t.d<? super q> dVar);

    Object n(kotlin.t.d<? super n1> dVar);

    boolean o();

    void p(String str, String str2, String str3);

    Object q(Context context, e eVar, HMSTrackType hMSTrackType, kotlin.t.d<? super i> dVar);

    Object r(i iVar, kotlin.t.d<? super q> dVar);

    Object s(kotlin.t.d<? super n1> dVar);

    Object t(Context context, e eVar, Intent intent, Notification notification, kotlin.t.d<? super i> dVar);

    Object u(String str, String str2, boolean z, kotlin.t.d<? super q> dVar);

    live.hms.video.b.c v();

    Object w(String str, String str2, String str3, String str4, boolean z, String str5, kotlin.t.d<? super q> dVar);

    Object x(String str, String str2, kotlin.t.d<? super q> dVar);

    Object y(i[] iVarArr, kotlin.t.d<? super q> dVar);

    Object z(String str, String str2, String str3, RetrySchedulerState retrySchedulerState, w wVar, kotlin.t.d<? super live.hms.video.signal.c.b> dVar);
}
