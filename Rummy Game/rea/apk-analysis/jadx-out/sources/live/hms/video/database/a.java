package live.hms.video.database;

import java.util.List;
import kotlin.coroutines.intrinsics.c;
import kotlin.q;
import kotlin.t.d;
import kotlin.u.d.l;

/* JADX INFO: compiled from: OfflineAnalyticsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final live.hms.video.database.c.a a;

    public a(live.hms.video.database.c.a aVar) {
        l.e(aVar, "analyticsEventsDao");
        this.a = aVar;
    }

    public final Object a(live.hms.video.database.d.a aVar, d<? super q> dVar) {
        Object objC = this.a.c(aVar, dVar);
        return objC == c.d() ? objC : q.a;
    }

    public final Object b(String str, d<? super q> dVar) {
        Object objB = this.a.b(str, dVar);
        return objB == c.d() ? objB : q.a;
    }

    public final Object c(live.hms.video.database.d.a aVar, d<? super Boolean> dVar) {
        return live.hms.video.b.d.a.b(aVar, dVar);
    }

    public final Object d(d<? super List<live.hms.video.database.d.a>> dVar) {
        return this.a.d(dVar);
    }

    public final Object e(live.hms.video.database.d.a aVar, d<? super q> dVar) {
        Object objA = this.a.a(aVar, dVar);
        return objA == c.d() ? objA : q.a;
    }
}
