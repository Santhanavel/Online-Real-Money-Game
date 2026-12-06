package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class a6 implements Runnable {
    final /* synthetic */ hb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j6 f3843b;

    a6(j6 j6Var, hb hbVar) {
        this.f3843b = j6Var;
        this.a = hbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3843b.a.e();
        ua uaVar = this.f3843b.a;
        hb hbVar = this.a;
        uaVar.a().h();
        uaVar.g();
        com.google.android.gms.common.internal.r.g(hbVar.a);
        i iVarB = i.b(hbVar.v);
        i iVarT = uaVar.T(hbVar.a);
        uaVar.b().v().c("Setting consent, package, consent", hbVar.a, iVarB);
        uaVar.z(hbVar.a, iVarB);
        if (iVarB.k(iVarT)) {
            uaVar.u(hbVar);
        }
    }
}
