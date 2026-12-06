package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class d3 extends p1 {
    final /* synthetic */ Dialog a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e3 f3481b;

    d3(e3 e3Var, Dialog dialog) {
        this.f3481b = e3Var;
        this.a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.p1
    public final void a() {
        this.f3481b.f3483b.o();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
