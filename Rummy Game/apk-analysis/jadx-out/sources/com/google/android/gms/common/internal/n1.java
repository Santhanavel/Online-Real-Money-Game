package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends z0 {
    final /* synthetic */ c g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(c cVar, int i, Bundle bundle) {
        super(cVar, i, null);
        this.g = cVar;
    }

    @Override // com.google.android.gms.common.internal.z0
    protected final void f(com.google.android.gms.common.b bVar) {
        if (this.g.x() && c.l0(this.g)) {
            c.h0(this.g, 16);
        } else {
            this.g.o.a(bVar);
            this.g.P(bVar);
        }
    }

    @Override // com.google.android.gms.common.internal.z0
    protected final boolean g() {
        this.g.o.a(com.google.android.gms.common.b.f3550e);
        return true;
    }
}
