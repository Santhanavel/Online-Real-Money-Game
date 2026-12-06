package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class z0 extends j1<Boolean> {
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f3608e;
    final /* synthetic */ c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected z0(c cVar, int i, Bundle bundle) {
        super(cVar, Boolean.TRUE);
        this.f = cVar;
        this.d = i;
        this.f3608e = bundle;
    }

    @Override // com.google.android.gms.common.internal.j1
    protected final /* bridge */ /* synthetic */ void a(Boolean bool) {
        if (this.d != 0) {
            this.f.m0(1, null);
            Bundle bundle = this.f3608e;
            f(new com.google.android.gms.common.b(this.d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f.m0(1, null);
            f(new com.google.android.gms.common.b(8, null));
        }
    }

    @Override // com.google.android.gms.common.internal.j1
    protected final void b() {
    }

    protected abstract void f(com.google.android.gms.common.b bVar);

    protected abstract boolean g();
}
