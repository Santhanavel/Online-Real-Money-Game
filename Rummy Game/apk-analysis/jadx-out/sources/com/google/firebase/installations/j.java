package com.google.firebase.installations;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: classes2.dex */
class j implements m {
    final com.google.android.gms.tasks.f<String> a;

    public j(com.google.android.gms.tasks.f<String> fVar) {
        this.a = fVar;
    }

    @Override // com.google.firebase.installations.m
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.m
    public boolean b(com.google.firebase.installations.local.c cVar) {
        if (!cVar.l() && !cVar.k() && !cVar.i()) {
            return false;
        }
        this.a.e(cVar.d());
        return true;
    }
}
