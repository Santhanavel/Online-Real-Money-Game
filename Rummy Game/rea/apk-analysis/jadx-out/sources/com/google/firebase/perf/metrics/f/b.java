package com.google.firebase.perf.metrics.f;

import com.google.firebase.perf.v1.f;

/* JADX INFO: compiled from: FirebasePerfGaugeMetricValidator.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends e {
    private final f a;

    b(f fVar) {
        this.a = fVar;
    }

    @Override // com.google.firebase.perf.metrics.f.e
    public boolean c() {
        return this.a.d0() && (this.a.Z() > 0 || this.a.Y() > 0 || (this.a.c0() && this.a.b0().V()));
    }
}
