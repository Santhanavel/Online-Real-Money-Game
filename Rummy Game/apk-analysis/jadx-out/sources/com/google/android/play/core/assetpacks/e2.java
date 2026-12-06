package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements com.google.android.play.core.internal.f1<d2> {
    private final com.google.android.play.core.internal.f1<a0> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<j3> f4298b;
    private final com.google.android.play.core.internal.f1<k1> c;
    private final com.google.android.play.core.internal.f1<Executor> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<w0> f4299e;
    private final com.google.android.play.core.internal.f1<com.google.android.play.core.common.b> f;

    public e2(com.google.android.play.core.internal.f1<a0> f1Var, com.google.android.play.core.internal.f1<j3> f1Var2, com.google.android.play.core.internal.f1<k1> f1Var3, com.google.android.play.core.internal.f1<Executor> f1Var4, com.google.android.play.core.internal.f1<w0> f1Var5, com.google.android.play.core.internal.f1<com.google.android.play.core.common.b> f1Var6) {
        this.a = f1Var;
        this.f4298b = f1Var2;
        this.c = f1Var3;
        this.d = f1Var4;
        this.f4299e = f1Var5;
        this.f = f1Var6;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ d2 a() {
        return new d2(this.a.a(), com.google.android.play.core.internal.e1.c(this.f4298b), this.c.a(), com.google.android.play.core.internal.e1.c(this.d), this.f4299e.a(), this.f.a());
    }
}
