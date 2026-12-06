package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class j extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.p f4319b;
    final /* synthetic */ p c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(p pVar, com.google.android.play.core.tasks.p pVar2, com.google.android.play.core.tasks.p pVar3) {
        super(pVar2);
        this.c = pVar;
        this.f4319b = pVar3;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.q1) this.c.d.c()).n0(this.c.a, p.j(), new n(this.c, this.f4319b));
        } catch (RemoteException e2) {
            p.f.c(e2, "keepAlive", new Object[0]);
        }
    }
}
