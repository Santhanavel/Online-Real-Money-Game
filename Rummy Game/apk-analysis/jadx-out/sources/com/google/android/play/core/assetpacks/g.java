package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class g extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f4306b;
    final /* synthetic */ String c;
    final /* synthetic */ com.google.android.play.core.tasks.p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f4307e;
    final /* synthetic */ p f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(p pVar, com.google.android.play.core.tasks.p pVar2, int i, String str, com.google.android.play.core.tasks.p pVar3, int i2) {
        super(pVar2);
        this.f = pVar;
        this.f4306b = i;
        this.c = str;
        this.d = pVar3;
        this.f4307e = i2;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.q1) this.f.c.c()).s(this.f.a, p.h(this.f4306b, this.c), p.j(), new o(this.f, this.d, this.f4306b, this.c, this.f4307e));
        } catch (RemoteException e2) {
            p.f.c(e2, "notifyModuleCompleted", new Object[0]);
        }
    }
}
