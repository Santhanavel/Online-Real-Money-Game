package com.google.android.play.core.assetpacks;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class f3 implements com.google.android.play.core.internal.f1<Context> {
    private final a3 a;

    public f3(a3 a3Var) {
        this.a = a3Var;
    }

    public static Context c(a3 a3Var) {
        Context contextA = a3Var.a();
        com.google.android.play.core.internal.q0.j(contextA);
        return contextA;
    }

    @Override // com.google.android.play.core.internal.f1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        return c(this.a);
    }
}
