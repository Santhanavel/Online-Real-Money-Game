package com.google.android.gms.common.api.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class z2 implements com.google.android.gms.common.api.d.c {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.d f3548b;
    public final com.google.android.gms.common.api.d.c c;
    final /* synthetic */ a3 d;

    public z2(a3 a3Var, int i, com.google.android.gms.common.api.d dVar, com.google.android.gms.common.api.d.c cVar) {
        this.d = a3Var;
        this.a = i;
        this.f3548b = dVar;
        this.c = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void k(com.google.android.gms.common.b bVar) {
        String strValueOf = String.valueOf(bVar);
        String.valueOf(strValueOf).length();
        Log.d("AutoManageHelper", "beginFailureResolution for ".concat(String.valueOf(strValueOf)));
        this.d.s(bVar, this.a);
    }
}
