package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f0 implements h0 {
    private final v4 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3691b;

    public f0(v4 v4Var, String str) {
        this.a = v4Var;
        this.f3691b = str;
    }

    @Override // com.google.android.gms.internal.measurement.h0
    public final v4 a(q qVar) {
        v4 v4VarA = this.a.a();
        v4VarA.f(this.f3691b, qVar);
        return v4VarA;
    }
}
