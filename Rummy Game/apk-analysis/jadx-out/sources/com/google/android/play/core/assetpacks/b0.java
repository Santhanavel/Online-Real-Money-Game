package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements com.google.android.play.core.internal.f1<a0> {
    private final com.google.android.play.core.internal.f1<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<f2> f4284b;

    public b0(com.google.android.play.core.internal.f1<Context> f1Var, com.google.android.play.core.internal.f1<f2> f1Var2) {
        this.a = f1Var;
        this.f4284b = f1Var2;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ a0 a() {
        return new a0(((f3) this.a).a(), this.f4284b.a());
    }
}
