package live.hms.video.sdk.models;

import java.io.Closeable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.d0;
import kotlinx.coroutines.o0;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: PerformanceMeasurement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements Closeable {
    private live.hms.video.b.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, Long> f6448b;
    private long c;
    private boolean d;

    /* JADX INFO: compiled from: PerformanceMeasurement.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.models.PerformanceMeasurement$flushJoin$2", f = "PerformanceMeasurement.kt", l = {}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6449b;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = z;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return w.this.new a(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Long l;
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6449b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            try {
                l = (Long) w.this.f6448b.remove(EVENT_TYPE.JOIN_CALL.getValue());
            } catch (NullPointerException unused) {
                l = null;
            }
            boolean z = w.this.d;
            if (l != null) {
                ConcurrentHashMap concurrentHashMap = w.this.f6448b;
                HashMap<String, Object> map = new HashMap<>();
                d0.n(concurrentHashMap, map);
                map.put("time", String.valueOf(l));
                map.put("is_preview_called", kotlin.t.j.a.b.a(z));
                HMSLogger.a("PerformanceJoinEvents", "Sending event: " + l + ' ' + map);
                live.hms.video.b.c cVar = w.this.a;
                cVar.f(live.hms.video.b.b.a.h(this.d, map));
                cVar.d();
            } else {
                HMSLogger.b("PerformanceJoinEvents", "Throwing away a flush since the measurement was wrong by not having a time at all");
            }
            w.this.f6448b.clear();
            return kotlin.q.a;
        }
    }

    public w(live.hms.video.b.c cVar) {
        kotlin.u.d.l.e(cVar, "analyticsEventsService");
        this.a = cVar;
        this.f6448b = new ConcurrentHashMap<>();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d = false;
        this.f6448b.clear();
    }

    public final w f(EVENT_TYPE event_type) {
        Long l;
        kotlin.u.d.l.e(event_type, "eventType");
        String value = event_type.getValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            l = this.f6448b.get(value);
        } catch (NullPointerException unused) {
            l = null;
        }
        if (l != null) {
            this.f6448b.put(value, Long.valueOf(jCurrentTimeMillis - l.longValue()));
        } else {
            HMSLogger.b("PerformanceJoinEvents", kotlin.u.d.l.l("Error recording ending ", event_type));
        }
        return this;
    }

    public final void g(boolean z) {
        this.f6448b.put("time", Long.valueOf(System.currentTimeMillis() - this.c));
        live.hms.video.b.b bVar = live.hms.video.b.b.a;
        ConcurrentHashMap<String, Long> concurrentHashMap = this.f6448b;
        HashMap<String, Long> map = new HashMap<>();
        d0.n(concurrentHashMap, map);
        live.hms.video.b.a aVarK = bVar.k(z, map);
        live.hms.video.b.c cVar = this.a;
        cVar.f(aVarK);
        cVar.d();
        HMSLogger.a("PerformanceJoinEvents", kotlin.u.d.l.l("Fire preview measurement: ", aVarK));
    }

    public final Object l(boolean z, kotlin.t.d<? super kotlin.q> dVar) {
        Object objG = kotlinx.coroutines.h.g(live.hms.video.utils.j.a.j(), new a(z, null), dVar);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : kotlin.q.a;
    }

    public final void m(EVENT_TYPE event_type) {
        kotlin.u.d.l.e(event_type, "eventType");
        this.f6448b.put(event_type.getValue(), Long.valueOf(System.currentTimeMillis()));
    }

    public final void p() {
        this.c = System.currentTimeMillis();
        this.d = true;
    }
}
