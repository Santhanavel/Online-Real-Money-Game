package com.google.firebase.perf.metrics.f;

import com.google.firebase.perf.util.Constants$CounterNames;
import com.google.firebase.perf.v1.j;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: FirebasePerfTraceValidator.java */
/* JADX INFO: loaded from: classes2.dex */
final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f4850b = com.google.firebase.perf.g.a.e();
    private final j a;

    d(j jVar) {
        this.a = jVar;
    }

    private boolean g(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                e.d(entry.getKey(), entry.getValue());
            } catch (IllegalArgumentException e2) {
                f4850b.j(e2.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    private boolean h(j jVar) {
        return i(jVar, 0);
    }

    private boolean i(j jVar, int i) {
        if (jVar == null) {
            return false;
        }
        if (i > 1) {
            f4850b.j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry<String, Long> entry : jVar.h0().entrySet()) {
            if (!l(entry.getKey())) {
                f4850b.j("invalid CounterId:" + entry.getKey());
                return false;
            }
            if (!m(entry.getValue())) {
                f4850b.j("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator<j> it = jVar.r0().iterator();
        while (it.hasNext()) {
            if (!i(it.next(), i + 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean j(j jVar) {
        if (jVar.g0() > 0) {
            return true;
        }
        Iterator<j> it = jVar.r0().iterator();
        while (it.hasNext()) {
            if (it.next().g0() > 0) {
                return true;
            }
        }
        return false;
    }

    private boolean k(j jVar) {
        return jVar.p0().startsWith("_st_");
    }

    private boolean l(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f4850b.j("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f4850b.j("counterId exceeded max length 100");
        return false;
    }

    private boolean m(Long l) {
        return l != null;
    }

    private boolean n(j jVar) {
        Long l = jVar.h0().get(Constants$CounterNames.FRAMES_TOTAL.toString());
        return l != null && l.compareTo((Long) 0L) > 0;
    }

    private boolean o(j jVar, int i) {
        if (jVar == null) {
            f4850b.j("TraceMetric is null");
            return false;
        }
        if (i > 1) {
            f4850b.j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!q(jVar.p0())) {
            f4850b.j("invalid TraceId:" + jVar.p0());
            return false;
        }
        if (!p(jVar)) {
            f4850b.j("invalid TraceDuration:" + jVar.l0());
            return false;
        }
        if (!jVar.s0()) {
            f4850b.j("clientStartTimeUs is null.");
            return false;
        }
        if (!k(jVar) || n(jVar)) {
            Iterator<j> it = jVar.r0().iterator();
            while (it.hasNext()) {
                if (!o(it.next(), i + 1)) {
                    return false;
                }
            }
            return g(jVar.i0());
        }
        f4850b.j("non-positive totalFrames in screen trace " + jVar.p0());
        return false;
    }

    private boolean p(j jVar) {
        return jVar != null && jVar.l0() > 0;
    }

    private boolean q(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    @Override // com.google.firebase.perf.metrics.f.e
    public boolean c() {
        if (!o(this.a, 0)) {
            f4850b.j("Invalid Trace:" + this.a.p0());
            return false;
        }
        if (!j(this.a) || h(this.a)) {
            return true;
        }
        f4850b.j("Invalid Counters for Trace:" + this.a.p0());
        return false;
    }
}
