package live.hms.video.e;

import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;

/* JADX INFO: compiled from: SpeedTest.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: compiled from: SpeedTest.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SpeedTest", f = "SpeedTest.kt", l = {87}, m = "getDownloadSpeedInKilobytesPerSecond")
    static final class a extends kotlin.t.j.a.d {
        /* synthetic */ Object a;
        int c;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return q.this.a(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [live.hms.video.signal.c.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object, kotlin.k] */
    private final Object c(live.hms.video.signal.c.d dVar, kotlin.t.d<? super kotlin.k<Long, Long>> dVar2) throws Throwable {
        ?? r14;
        Long lD;
        Long lD2;
        long j;
        Long l;
        long jCurrentTimeMillis;
        d0.a aVar = new d0.a();
        aVar.l(dVar.c());
        aVar.d();
        Long lD3 = null;
        long jU0 = 0;
        try {
            try {
                f0 f0VarExecute = FirebasePerfOkHttpClient.execute(live.hms.video.c.h.a.a().a(aVar.b()));
                try {
                    if (!f0VarExecute.y()) {
                        throw new IOException("Unexpected code");
                    }
                    g0 g0VarA = f0VarExecute.a();
                    f2.h hVarM = g0VarA == null ? null : g0VarA.m();
                    if (hVarM == null) {
                        lD2 = null;
                        lD = null;
                    } else {
                        f2.f fVar = new f2.f();
                        lD = kotlin.t.j.a.b.d(System.currentTimeMillis());
                        do {
                            try {
                                if (hVarM.I()) {
                                    break;
                                }
                                jU0 += hVarM.u0(fVar, 8192L);
                                jCurrentTimeMillis = System.currentTimeMillis();
                                kotlin.u.d.l.c(lD);
                            } catch (Throwable th) {
                                th = th;
                                j = jU0;
                                l = null;
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    try {
                                        kotlin.io.a.a(f0VarExecute, th);
                                        throw th2;
                                    } catch (IOException unused) {
                                        jU0 = j;
                                        lD2 = kotlin.t.j.a.b.d(System.currentTimeMillis());
                                        if (lD != null) {
                                            lD3 = kotlin.t.j.a.b.d(lD2.longValue() - lD.longValue());
                                        }
                                        dVar = new kotlin.k(lD3, kotlin.t.j.a.b.d(jU0));
                                        return dVar;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        dVar = l;
                                        lD3 = lD;
                                        r14 = dVar;
                                        if (lD3 != null && r14 != 0) {
                                            kotlin.t.j.a.b.d(r14.longValue() - lD3.longValue());
                                        }
                                        throw th;
                                    }
                                }
                            }
                        } while (jCurrentTimeMillis - lD.longValue() <= dVar.b());
                        lD2 = kotlin.t.j.a.b.d(System.currentTimeMillis());
                    }
                    try {
                        kotlin.q qVar = kotlin.q.a;
                        try {
                            kotlin.io.a.a(f0VarExecute, null);
                            if (lD != null && lD2 != null) {
                                lD3 = kotlin.t.j.a.b.d(lD2.longValue() - lD.longValue());
                            }
                        } catch (IOException unused2) {
                            lD2 = kotlin.t.j.a.b.d(System.currentTimeMillis());
                            if (lD != null && lD2 != null) {
                            }
                            dVar = new kotlin.k(lD3, kotlin.t.j.a.b.d(jU0));
                            return dVar;
                        }
                        dVar = new kotlin.k(lD3, kotlin.t.j.a.b.d(jU0));
                        return dVar;
                    } catch (Throwable th4) {
                        long j2 = jU0;
                        l = lD2;
                        th = th4;
                        j = j2;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    lD = null;
                    j = 0;
                    l = null;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException unused3) {
            lD = null;
        } catch (Throwable th7) {
            th = th7;
            r14 = 0;
            if (lD3 != null) {
                kotlin.t.j.a.b.d(r14.longValue() - lD3.longValue());
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(live.hms.video.signal.c.d dVar, kotlin.t.d<? super Double> dVar2) throws Throwable {
        a aVar;
        if (dVar2 instanceof a) {
            aVar = (a) dVar2;
            int i = aVar.c;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.c = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(dVar2);
            }
        } else {
            aVar = new a(dVar2);
        }
        Object objC = aVar.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar.c;
        if (i2 == 0) {
            kotlin.m.b(objC);
            aVar.c = 1;
            objC = c(dVar, aVar);
            if (objC == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(objC);
        }
        kotlin.k kVar = (kotlin.k) objC;
        Long l = (Long) kVar.a();
        long jLongValue = ((Number) kVar.b()).longValue();
        if (l != null) {
            return kotlin.t.j.a.b.b((jLongValue / 1024.0d) / ((l.longValue() == 0 ? 1L : l.longValue()) / 1000.0d));
        }
        return null;
    }

    public final int b(Double d, SortedMap<Integer, live.hms.video.signal.c.e> sortedMap) {
        Object next;
        Integer num;
        live.hms.video.signal.c.e eVar;
        kotlin.u.d.l.e(sortedMap, "scoreMap");
        if (d == null) {
            return -1;
        }
        Set<Map.Entry<Integer, live.hms.video.signal.c.e>> setEntrySet = sortedMap.entrySet();
        kotlin.u.d.l.d(setEntrySet, "scoreMap.entries");
        Iterator<T> it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            kotlin.u.d.l.d(entry, "(_, range)");
            eVar = (live.hms.video.signal.c.e) entry.getValue();
        } while (!(d.doubleValue() >= ((double) eVar.b()) && (d.doubleValue() < ((double) eVar.a()) || eVar.a() == 0)));
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null || (num = (Integer) entry2.getKey()) == null) {
            return 0;
        }
        return num.intValue();
    }
}
