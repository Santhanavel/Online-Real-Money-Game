package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class t1 implements com.google.android.play.core.internal.f1<s1> {
    private final com.google.android.play.core.internal.f1<String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<u> f4359b;
    private final com.google.android.play.core.internal.f1<w0> c;
    private final com.google.android.play.core.internal.f1<Context> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<f2> f4360e;
    private final com.google.android.play.core.internal.f1<Executor> f;

    public t1(com.google.android.play.core.internal.f1<String> f1Var, com.google.android.play.core.internal.f1<u> f1Var2, com.google.android.play.core.internal.f1<w0> f1Var3, com.google.android.play.core.internal.f1<Context> f1Var4, com.google.android.play.core.internal.f1<f2> f1Var5, com.google.android.play.core.internal.f1<Executor> f1Var6) {
        this.a = f1Var;
        this.f4359b = f1Var2;
        this.c = f1Var3;
        this.d = f1Var4;
        this.f4360e = f1Var5;
        this.f = f1Var6;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ s1 a() {
        String strA = this.a.a();
        u uVarA = this.f4359b.a();
        w0 w0VarA = this.c.a();
        Context contextA = ((f3) this.d).a();
        f2 f2VarA = this.f4360e.a();
        return new s1(strA != null ? new File(contextA.getExternalFilesDir(null), strA) : contextA.getExternalFilesDir(null), uVarA, w0VarA, contextA, f2VarA, com.google.android.play.core.internal.e1.c(this.f));
    }
}
