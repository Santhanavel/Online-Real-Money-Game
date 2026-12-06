package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class y extends com.google.android.play.core.internal.t1 {
    private final com.google.android.play.core.internal.g a = new com.google.android.play.core.internal.g("AssetPackExtractionService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4375b;
    private final AssetPackExtractionService c;
    private final a0 d;

    y(Context context, AssetPackExtractionService assetPackExtractionService, a0 a0Var) {
        this.f4375b = context;
        this.c = assetPackExtractionService;
        this.d = a0Var;
    }

    @Override // com.google.android.play.core.internal.u1
    public final void q(com.google.android.play.core.internal.w1 w1Var) throws RemoteException {
        this.a.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!com.google.android.play.core.internal.r0.a(this.f4375b) || !com.google.android.play.core.internal.r0.b(this.f4375b)) {
            w1Var.n1(new Bundle());
        } else {
            this.d.I();
            w1Var.X0(new Bundle());
        }
    }

    @Override // com.google.android.play.core.internal.u1
    public final void r0(Bundle bundle, com.google.android.play.core.internal.w1 w1Var) throws RemoteException {
        this.a.a("updateServiceState AIDL call", new Object[0]);
        if (com.google.android.play.core.internal.r0.a(this.f4375b) && com.google.android.play.core.internal.r0.b(this.f4375b)) {
            w1Var.T0(this.c.a(bundle), new Bundle());
        } else {
            w1Var.n1(new Bundle());
            this.c.b();
        }
    }
}
