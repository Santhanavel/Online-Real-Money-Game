package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class i1 implements com.google.android.gms.common.internal.c.e {
    final /* synthetic */ j1 a;

    i1(j1 j1Var) {
        this.a = j1Var;
    }

    @Override // com.google.android.gms.common.internal.c.e
    public final void a() {
        this.a.m.p.post(new h1(this));
    }
}
