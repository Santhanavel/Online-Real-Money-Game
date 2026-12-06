package live.hms.video.signal;

import java.util.List;
import kotlin.q;
import kotlin.t.d;
import live.hms.video.b.e;
import live.hms.video.connection.models.HMSSessionDescription;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.media.tracks.i;
import live.hms.video.sdk.models.c;
import live.hms.video.sdk.models.k;
import live.hms.video.sdk.models.m;

/* JADX INFO: compiled from: ISignal.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends e {
    Object a(c cVar, d<? super q> dVar);

    Object b(i iVar, String str, boolean z, d<? super q> dVar);

    Object c(String str, d<? super q> dVar);

    Object d(d<? super q> dVar);

    Object e(boolean z, HMSTrackType hMSTrackType, String str, List<String> list, String str2, d<? super q> dVar);

    Object f(String str, boolean z, d<? super Boolean> dVar);

    Object g(d<? super q> dVar);

    Object h(m mVar, d<? super q> dVar);

    Object i(c cVar, d<? super q> dVar);

    boolean isConnected();

    Object j(String str, d<? super q> dVar);

    Object k(String str, String str2, d<? super q> dVar);

    Object l(live.hms.video.signal.d.c.a aVar, d<? super q> dVar);

    void m(HMSSessionDescription hMSSessionDescription);

    Object n(d<? super q> dVar);

    Object o(String str, boolean z, String str2, d<? super q> dVar);

    Object p(HMSSessionDescription hMSSessionDescription, List<k.z> list, d<? super HMSSessionDescription> dVar);

    Object q(String str, String str2, boolean z, HMSSessionDescription hMSSessionDescription, d<? super HMSSessionDescription> dVar);

    Object r(String str, d<? super q> dVar);

    Object s(String str, String str2, d<? super q> dVar);

    void u(List<k.z> list);
}
