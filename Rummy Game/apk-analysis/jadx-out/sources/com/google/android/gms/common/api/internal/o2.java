package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class o2 implements Runnable {
    final /* synthetic */ com.google.android.gms.common.api.i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ r2 f3516b;

    o2(r2 r2Var, com.google.android.gms.common.api.i iVar) {
        this.f3516b = r2Var;
        this.a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.api.d dVar;
        try {
            try {
                BasePendingResult.p.set(Boolean.TRUE);
                com.google.android.gms.common.api.l lVar = this.f3516b.a;
                com.google.android.gms.common.internal.r.k(lVar);
                com.google.android.gms.common.api.e eVarB = lVar.b(this.a);
                r2 r2Var = this.f3516b;
                r2Var.g.sendMessage(r2Var.g.obtainMessage(0, eVarB));
                BasePendingResult.p.set(Boolean.FALSE);
                r2 r2Var2 = this.f3516b;
                r2.j(this.a);
                dVar = (com.google.android.gms.common.api.d) this.f3516b.f.get();
                if (dVar == null) {
                    return;
                }
            } catch (RuntimeException e2) {
                r2 r2Var3 = this.f3516b;
                r2Var3.g.sendMessage(r2Var3.g.obtainMessage(1, e2));
                BasePendingResult.p.set(Boolean.FALSE);
                r2 r2Var4 = this.f3516b;
                r2.j(this.a);
                dVar = (com.google.android.gms.common.api.d) this.f3516b.f.get();
                if (dVar == null) {
                    return;
                }
            }
            dVar.r(this.f3516b);
        } catch (Throwable th) {
            BasePendingResult.p.set(Boolean.FALSE);
            r2 r2Var5 = this.f3516b;
            r2.j(this.a);
            com.google.android.gms.common.api.d dVar2 = (com.google.android.gms.common.api.d) this.f3516b.f.get();
            if (dVar2 != null) {
                dVar2.r(this.f3516b);
            }
            throw th;
        }
    }
}
