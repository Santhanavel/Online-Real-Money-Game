package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class l1 implements com.google.android.play.core.internal.f1<k1> {
    private final com.google.android.play.core.internal.f1<a0> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<j3> f4328b;
    private final com.google.android.play.core.internal.f1<w0> c;
    private final com.google.android.play.core.internal.f1<Executor> d;

    public l1(com.google.android.play.core.internal.f1<a0> f1Var, com.google.android.play.core.internal.f1<j3> f1Var2, com.google.android.play.core.internal.f1<w0> f1Var3, com.google.android.play.core.internal.f1<Executor> f1Var4) {
        this.a = f1Var;
        this.f4328b = f1Var2;
        this.c = f1Var3;
        this.d = f1Var4;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ k1 a() {
        a0 a0VarA = this.a.a();
        return new k1(a0VarA, com.google.android.play.core.internal.e1.c(this.f4328b), this.c.a(), com.google.android.play.core.internal.e1.c(this.d));
    }
}
