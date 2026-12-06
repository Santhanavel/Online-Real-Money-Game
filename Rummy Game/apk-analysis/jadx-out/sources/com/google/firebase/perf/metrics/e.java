package com.google.firebase.perf.metrics;

import com.google.firebase.perf.v1.i;
import com.google.firebase.perf.v1.j;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TraceMetricBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
class e {
    private final Trace a;

    e(Trace trace) {
        this.a = trace;
    }

    j a() {
        j.b bVarX0 = j.x0();
        bVarX0.Q(this.a.e());
        bVarX0.O(this.a.g().d());
        bVarX0.P(this.a.g().c(this.a.d()));
        for (b bVar : this.a.c().values()) {
            bVarX0.N(bVar.b(), bVar.a());
        }
        List<Trace> listH = this.a.h();
        if (!listH.isEmpty()) {
            Iterator<Trace> it = listH.iterator();
            while (it.hasNext()) {
                bVarX0.J(new e(it.next()).a());
            }
        }
        bVarX0.M(this.a.getAttributes());
        i[] iVarArrB = com.google.firebase.perf.session.b.b(this.a.f());
        if (iVarArrB != null) {
            bVarX0.D(Arrays.asList(iVarArrB));
        }
        return bVarX0.F();
    }
}
