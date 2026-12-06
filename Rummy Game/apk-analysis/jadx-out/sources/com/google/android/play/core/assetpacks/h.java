package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class h extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f4311b;
    final /* synthetic */ com.google.android.play.core.tasks.p c;
    final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(p pVar, com.google.android.play.core.tasks.p pVar2, int i, com.google.android.play.core.tasks.p pVar3) {
        super(pVar2);
        this.d = pVar;
        this.f4311b = i;
        this.c = pVar3;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.q1) this.d.c.c()).Q(this.d.a, p.i(this.f4311b), p.j(), new k(this.d, this.c, (int[]) null));
        } catch (RemoteException e2) {
            p.f.c(e2, "notifySessionFailed", new Object[0]);
        }
    }
}
