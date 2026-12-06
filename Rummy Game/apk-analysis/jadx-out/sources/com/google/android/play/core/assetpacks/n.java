package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class n extends k<Void> {
    final /* synthetic */ p c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n(p pVar, com.google.android.play.core.tasks.p<Void> pVar2) {
        super(pVar, pVar2);
        this.c = pVar;
    }

    @Override // com.google.android.play.core.assetpacks.k, com.google.android.play.core.internal.s1
    public final void j1(Bundle bundle, Bundle bundle2) {
        super.j1(bundle, bundle2);
        if (!this.c.f4341e.compareAndSet(true, false)) {
            p.f.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.c.a();
        }
    }
}
