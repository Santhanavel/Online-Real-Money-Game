package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class j3 implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c {
    public final com.google.android.gms.common.api.a<?> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3500b;
    private k3 c;

    public j3(com.google.android.gms.common.api.a<?> aVar, boolean z) {
        this.a = aVar;
        this.f3500b = z;
    }

    private final k3 b() {
        com.google.android.gms.common.internal.r.l(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.c;
    }

    public final void a(k3 k3Var) {
        this.c = k3Var;
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void j(int i) {
        b().j(i);
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void k(com.google.android.gms.common.b bVar) {
        b().x(bVar, this.a, this.f3500b);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void m(Bundle bundle) {
        b().m(bundle);
    }
}
