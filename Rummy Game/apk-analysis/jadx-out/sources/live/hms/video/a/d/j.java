package live.hms.video.a.d;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.o0;

/* JADX INFO: compiled from: SubscribeDegradationAnalyticsGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements live.hms.video.sdk.managers.local.muteonphonecall.c {
    private final live.hms.video.b.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6079b;
    private final ConcurrentHashMap<String, e> c;

    /* JADX INFO: compiled from: SubscribeDegradationAnalyticsGenerator.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.SubscribeDegradationAnalyticsGenerator$flush$1", f = "SubscribeDegradationAnalyticsGenerator.kt", l = {}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6080b;

        a(kotlin.t.d<? super a> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return j.this.new a(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6080b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            Log.d(j.this.f6079b, "Flush");
            j.this.a.flush();
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SubscribeDegradationAnalyticsGenerator.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.SubscribeDegradationAnalyticsGenerator$flushBlocking$2", f = "SubscribeDegradationAnalyticsGenerator.kt", l = {}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super Integer>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6081b;

        b(kotlin.t.d<? super b> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super Integer> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return j.this.new b(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6081b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            Log.d(j.this.f6079b, "Flush blocking");
            j.this.a.flush();
            return kotlin.t.j.a.b.c(Log.d(j.this.f6079b, "Flush blocking complete"));
        }
    }

    public j(live.hms.video.b.f fVar) {
        kotlin.u.d.l.e(fVar, "report");
        this.a = fVar;
        this.f6079b = "AnEvent";
        this.c = new ConcurrentHashMap<>(new HashMap());
    }

    private final Object e(kotlin.t.d<? super Integer> dVar) {
        return kotlinx.coroutines.h.g(d1.a(), new b(null), dVar);
    }

    public static /* synthetic */ Object g(j jVar, long j, kotlin.t.d dVar, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return jVar.f(j, dVar);
    }

    private final void h(long j, String str, boolean z) {
        e eVarRemove = this.c.remove(str);
        if (eVarRemove != null) {
            this.a.a(j, str, eVarRemove.d(), TimeUnit.SECONDS.toMillis(eVarRemove.c()), z);
        }
    }

    public static /* synthetic */ void j(j jVar, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        jVar.i(str, j);
    }

    public final void c(long j, boolean z, String str) {
        kotlin.u.d.l.e(str, "trackId");
        Log.d(this.f6079b, "Size: " + this.c.size() + ", KnownTrack: " + this.c.containsKey(str) + ", isDegraded: " + z);
        if (!this.c.containsKey(str)) {
            if (z) {
                this.c.put(str, new e(j, 1L));
                Log.d(this.f6079b, kotlin.u.d.l.l("Size after adding: ", Integer.valueOf(this.c.size())));
                return;
            }
            return;
        }
        if (!z) {
            Log.d(this.f6079b, kotlin.u.d.l.l("Size after removing: ", Integer.valueOf(this.c.size())));
            h(j, str, false);
            return;
        }
        e eVar = this.c.get(str);
        if (eVar != null) {
            this.c.put(str, e.b(eVar, 0L, eVar.c() + 1, 1, null));
            Log.d(this.f6079b, kotlin.u.d.l.l("Size after updating: ", Integer.valueOf(this.c.size())));
        }
    }

    public final void d() {
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new a(null), 3, null);
    }

    public final Object f(long j, kotlin.t.d<? super kotlin.q> dVar) {
        Log.d(this.f6079b, "Call ended");
        Iterator<Map.Entry<String, e>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            kotlin.u.d.l.d(key, "it.key");
            h(j, key, true);
        }
        this.c.clear();
        Object objE = e(dVar);
        return objE == kotlin.coroutines.intrinsics.c.d() ? objE : kotlin.q.a;
    }

    public final void i(String str, long j) {
        kotlin.u.d.l.e(str, "hmsTrackId");
        Log.d(this.f6079b, kotlin.u.d.l.l("Track removed ", str));
        h(j, str, true);
    }
}
