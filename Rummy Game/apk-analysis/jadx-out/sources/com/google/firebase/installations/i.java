package com.google.firebase.installations;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: classes2.dex */
class i implements m {
    private final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.f<k> f4721b;

    public i(n nVar, com.google.android.gms.tasks.f<k> fVar) {
        this.a = nVar;
        this.f4721b = fVar;
    }

    @Override // com.google.firebase.installations.m
    public boolean a(Exception exc) {
        this.f4721b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.m
    public boolean b(com.google.firebase.installations.local.c cVar) {
        if (!cVar.k() || this.a.f(cVar)) {
            return false;
        }
        com.google.android.gms.tasks.f<k> fVar = this.f4721b;
        k.a aVarA = k.a();
        aVarA.b(cVar.b());
        aVarA.d(cVar.c());
        aVarA.c(cVar.h());
        fVar.c(aVarA.a());
        return true;
    }
}
