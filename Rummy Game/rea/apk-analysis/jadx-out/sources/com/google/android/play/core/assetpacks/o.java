package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class o extends k<Void> {
    final int c;
    final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f4333e;
    final /* synthetic */ p f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o(p pVar, com.google.android.play.core.tasks.p<Void> pVar2, int i, String str, int i2) {
        super(pVar, pVar2);
        this.f = pVar;
        this.c = i;
        this.d = str;
        this.f4333e = i2;
    }

    @Override // com.google.android.play.core.assetpacks.k, com.google.android.play.core.internal.s1
    public final void x1(Bundle bundle) {
        this.f.c.b();
        p.f.b("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(bundle.getInt("error_code")));
        int i = this.f4333e;
        if (i > 0) {
            this.f.x(this.c, this.d, i - 1);
        }
    }
}
