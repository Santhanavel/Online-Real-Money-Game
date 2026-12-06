package com.google.android.gms.location;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
class o extends p1.c.a.c.b.i.e {
    private final com.google.android.gms.tasks.f<Void> a;

    public o(com.google.android.gms.tasks.f<Void> fVar) {
        this.a = fVar;
    }

    @Override // p1.c.a.c.b.i.f
    public final void F1(p1.c.a.c.b.i.b bVar) {
        com.google.android.gms.common.api.internal.u.a(bVar.getStatus(), this.a);
    }
}
