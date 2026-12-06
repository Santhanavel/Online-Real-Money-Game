package com.google.android.play.core.assetpacks;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class f extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f4301b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f4302e;
    final /* synthetic */ com.google.android.play.core.tasks.p f;
    final /* synthetic */ p g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(p pVar, com.google.android.play.core.tasks.p pVar2, int i, String str, String str2, int i2, com.google.android.play.core.tasks.p pVar3) {
        super(pVar2);
        this.g = pVar;
        this.f4301b = i;
        this.c = str;
        this.d = str2;
        this.f4302e = i2;
        this.f = pVar3;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.q1) this.g.c.c()).H1(this.g.a, p.q(this.f4301b, this.c, this.d, this.f4302e), p.j(), new k(this.g, this.f, (char[]) null));
        } catch (RemoteException e2) {
            p.f.c(e2, "notifyChunkTransferred", new Object[0]);
        }
    }
}
