package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class d3 implements com.google.android.play.core.internal.f1<Object> {
    private final com.google.android.play.core.internal.f1<v2> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<Context> f4294b;

    public d3(com.google.android.play.core.internal.f1<v2> f1Var, com.google.android.play.core.internal.f1<Context> f1Var2) {
        this.a = f1Var;
        this.f4294b = f1Var2;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ Object a() {
        v2 v2VarA = this.a.a();
        Context contextA = ((f3) this.f4294b).a();
        v2 v2Var = v2VarA;
        com.google.android.play.core.internal.q0.g(contextA.getPackageManager(), new ComponentName(contextA.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
        PlayCoreDialogWrapperActivity.a(contextA);
        com.google.android.play.core.internal.q0.j(v2Var);
        return v2Var;
    }
}
