package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.f1;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements f1<j> {
    private final f1<Context> a;

    public k(f1<Context> f1Var) {
        this.a = f1Var;
    }

    public static k b(f1<Context> f1Var) {
        return new k(f1Var);
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ j a() {
        return new j(this.a.a());
    }
}
