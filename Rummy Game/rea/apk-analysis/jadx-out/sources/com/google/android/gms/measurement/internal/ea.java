package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ea extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ fa f3882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ea(fa faVar, m6 m6Var) {
        super(m6Var);
        this.f3882e = faVar;
    }

    @Override // com.google.android.gms.measurement.internal.p
    public final void c() {
        this.f3882e.m();
        this.f3882e.a.b().v().a("Starting upload from DelayedRunnable");
        this.f3882e.f3901b.B();
    }
}
