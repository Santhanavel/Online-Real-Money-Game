package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements com.google.android.play.core.internal.f1<u> {
    private final com.google.android.play.core.internal.f1<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<k1> f4363b;
    private final com.google.android.play.core.internal.f1<t0> c;
    private final com.google.android.play.core.internal.f1<j3> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<w0> f4364e;
    private final com.google.android.play.core.internal.f1<k0> f;
    private final com.google.android.play.core.internal.f1<Executor> g;
    private final com.google.android.play.core.internal.f1<Executor> h;

    public v(com.google.android.play.core.internal.f1<Context> f1Var, com.google.android.play.core.internal.f1<k1> f1Var2, com.google.android.play.core.internal.f1<t0> f1Var3, com.google.android.play.core.internal.f1<j3> f1Var4, com.google.android.play.core.internal.f1<w0> f1Var5, com.google.android.play.core.internal.f1<k0> f1Var6, com.google.android.play.core.internal.f1<Executor> f1Var7, com.google.android.play.core.internal.f1<Executor> f1Var8) {
        this.a = f1Var;
        this.f4363b = f1Var2;
        this.c = f1Var3;
        this.d = f1Var4;
        this.f4364e = f1Var5;
        this.f = f1Var6;
        this.g = f1Var7;
        this.h = f1Var8;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ u a() {
        return new u(((f3) this.a).a(), this.f4363b.a(), this.c.a(), com.google.android.play.core.internal.e1.c(this.d), this.f4364e.a(), this.f.a(), com.google.android.play.core.internal.e1.c(this.g), com.google.android.play.core.internal.e1.c(this.h));
    }
}
