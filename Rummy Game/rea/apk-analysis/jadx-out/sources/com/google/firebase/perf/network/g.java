package com.google.firebase.perf.network;

import com.google.firebase.perf.h.k;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.x;

/* JADX INFO: compiled from: InstrumentOkHttpEnqueueCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements okhttp3.g {
    private final okhttp3.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.d f4858b;
    private final com.google.firebase.perf.util.f c;
    private final long d;

    public g(okhttp3.g gVar, k kVar, com.google.firebase.perf.util.f fVar, long j) {
        this.a = gVar;
        this.f4858b = com.google.firebase.perf.metrics.d.c(kVar);
        this.d = j;
        this.c = fVar;
    }

    @Override // okhttp3.g
    public void c(okhttp3.f fVar, f0 f0Var) throws IOException {
        FirebasePerfOkHttpClient.a(f0Var, this.f4858b, this.d, this.c.b());
        this.a.c(fVar, f0Var);
    }

    @Override // okhttp3.g
    public void d(okhttp3.f fVar, IOException iOException) {
        d0 d0VarH = fVar.H();
        if (d0VarH != null) {
            x xVarL = d0VarH.l();
            if (xVarL != null) {
                this.f4858b.t(xVarL.s().toString());
            }
            if (d0VarH.h() != null) {
                this.f4858b.j(d0VarH.h());
            }
        }
        this.f4858b.n(this.d);
        this.f4858b.r(this.c.b());
        h.d(this.f4858b);
        this.a.d(fVar, iOException);
    }
}
