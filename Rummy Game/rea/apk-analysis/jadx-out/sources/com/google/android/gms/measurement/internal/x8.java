package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x8 extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m9 f4040e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x8(m9 m9Var, m6 m6Var) {
        super(m6Var);
        this.f4040e = m9Var;
    }

    @Override // com.google.android.gms.measurement.internal.p
    public final void c() {
        this.f4040e.a.b().w().a("Tasks have been queued for a long time");
    }
}
