package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca extends e4 {
    private Handler c;
    protected final ba d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final aa f3865e;
    protected final y9 f;

    ca(q5 q5Var) {
        super(q5Var);
        this.d = new ba(this);
        this.f3865e = new aa(this);
        this.f = new y9(this);
    }

    static /* bridge */ /* synthetic */ void q(ca caVar, long j) {
        caVar.h();
        caVar.s();
        caVar.a.b().v().b("Activity paused, time", Long.valueOf(j));
        caVar.f.a(j);
        if (caVar.a.z().D()) {
            caVar.f3865e.b(j);
        }
    }

    static /* bridge */ /* synthetic */ void r(ca caVar, long j) {
        caVar.h();
        caVar.s();
        caVar.a.b().v().b("Activity resumed, time", Long.valueOf(j));
        if (caVar.a.z().D() || caVar.a.F().q.b()) {
            caVar.f3865e.c(j);
        }
        caVar.f.b();
        ba baVar = caVar.d;
        baVar.a.h();
        if (baVar.a.a.o()) {
            baVar.b(baVar.a.a.c().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.c == null) {
            this.c = new com.google.android.gms.internal.measurement.z0(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.e4
    protected final boolean n() {
        return false;
    }
}
