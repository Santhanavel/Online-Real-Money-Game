package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class d extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f4289b;
    final /* synthetic */ com.google.android.play.core.tasks.p c;
    final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(p pVar, com.google.android.play.core.tasks.p pVar2, List list, com.google.android.play.core.tasks.p pVar3) {
        super(pVar2);
        this.d = pVar;
        this.f4289b = list;
        this.c = pVar3;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.q1) this.d.c.c()).t(this.d.a, p.k(this.f4289b), p.j(), new k(this.d, this.c, (byte[]) null));
        } catch (RemoteException e2) {
            p.f.c(e2, "cancelDownloads(%s)", this.f4289b);
        }
    }
}
