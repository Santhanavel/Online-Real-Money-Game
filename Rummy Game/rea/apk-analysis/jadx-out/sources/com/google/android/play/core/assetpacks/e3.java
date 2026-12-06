package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class e3 implements com.google.android.play.core.internal.f1<j3> {
    private final com.google.android.play.core.internal.f1<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<p> f4300b;
    private final com.google.android.play.core.internal.f1<s1> c;

    public e3(com.google.android.play.core.internal.f1<Context> f1Var, com.google.android.play.core.internal.f1<p> f1Var2, com.google.android.play.core.internal.f1<s1> f1Var3) {
        this.a = f1Var;
        this.f4300b = f1Var2;
        this.c = f1Var3;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ j3 a() {
        j3 j3Var = (j3) (a3.b(((f3) this.a).a()) == null ? com.google.android.play.core.internal.e1.c(this.f4300b).a() : com.google.android.play.core.internal.e1.c(this.c).a());
        com.google.android.play.core.internal.q0.j(j3Var);
        return j3Var;
    }
}
