package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v8 extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m9 f4030e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v8(m9 m9Var, m6 m6Var) {
        super(m6Var);
        this.f4030e = m9Var;
    }

    @Override // com.google.android.gms.measurement.internal.p
    public final void c() {
        m9 m9Var = this.f4030e;
        m9Var.h();
        if (m9Var.z()) {
            m9Var.a.b().v().a("Inactivity, disconnecting from the service");
            m9Var.Q();
        }
    }
}
