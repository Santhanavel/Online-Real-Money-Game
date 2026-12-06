package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements com.google.android.play.core.internal.f1<p> {
    private final com.google.android.play.core.internal.f1<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<w0> f4345b;

    public q(com.google.android.play.core.internal.f1<Context> f1Var, com.google.android.play.core.internal.f1<w0> f1Var2) {
        this.a = f1Var;
        this.f4345b = f1Var2;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ p a() {
        return new p(((f3) this.a).a(), this.f4345b.a());
    }
}
