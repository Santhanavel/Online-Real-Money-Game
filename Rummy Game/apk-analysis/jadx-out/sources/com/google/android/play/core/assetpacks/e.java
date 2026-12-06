package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class e extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f4295b;
    final /* synthetic */ com.google.android.play.core.tasks.p c;
    final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(p pVar, com.google.android.play.core.tasks.p pVar2, Map map, com.google.android.play.core.tasks.p pVar3) {
        super(pVar2);
        this.d = pVar;
        this.f4295b = map;
        this.c = pVar3;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.q1) this.d.c.c()).A1(this.d.a, p.m(this.f4295b), new m(this.d, this.c));
        } catch (RemoteException e2) {
            p.f.c(e2, "syncPacks", new Object[0]);
            this.c.d(new RuntimeException(e2));
        }
    }
}
