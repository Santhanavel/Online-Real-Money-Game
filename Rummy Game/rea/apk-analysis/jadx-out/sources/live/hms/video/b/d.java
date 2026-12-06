package live.hms.video.b;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import kotlin.u.d.l;
import kotlinx.coroutines.w;
import kotlinx.coroutines.y;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.h;
import okhttp3.a0;
import okhttp3.d0;
import okhttp3.e0;

/* JADX INFO: compiled from: EventsApiClient.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = new d();

    private d() {
    }

    private final d0 a(live.hms.video.database.d.a aVar, String str) {
        String strL = l.l("https://event.100ms.live/v2/client/report?user_agent=", live.hms.video.utils.l.a.b());
        a0 a0VarB = a0.f.b("application/json; charset=utf-8");
        aVar.h(live.hms.video.utils.l.a.a());
        String json = h.a.a().toJson(aVar);
        e0.a aVar2 = e0.a;
        l.d(json, "jsonPayload");
        e0 e0VarA = aVar2.a(json, a0VarB);
        d0.a aVar3 = new d0.a();
        aVar3.l(strL);
        aVar3.a("Authorization", l.l("Bearer ", str));
        aVar3.a("Accept-Type", "application/json");
        aVar3.h(e0VarA);
        d0 d0VarB = aVar3.b();
        HMSLogger.a("EventsApi", l.l("makeInitRequest: request=", d0VarB));
        return d0VarB;
    }

    public final Object b(live.hms.video.database.d.a aVar, kotlin.t.d<? super Boolean> dVar) {
        d0 d0VarA = a(aVar, aVar.g());
        w wVarB = y.b(null, 1, null);
        try {
            if (FirebasePerfOkHttpClient.execute(live.hms.video.c.h.a.a().a(d0VarA)).y()) {
                wVarB.E(kotlin.t.j.a.b.a(true));
            } else {
                wVarB.E(kotlin.t.j.a.b.a(false));
            }
        } catch (Exception unused) {
            wVarB.E(kotlin.t.j.a.b.a(false));
        }
        return wVarB.s(dVar);
    }
}
