package com.google.android.play.core.assetpacks;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class t2 implements com.google.android.play.core.tasks.c {
    private final a0 a;

    private t2(a0 a0Var) {
        this.a = a0Var;
    }

    static com.google.android.play.core.tasks.c a(a0 a0Var) {
        return new t2(a0Var);
    }

    @Override // com.google.android.play.core.tasks.c
    public final void onSuccess(Object obj) {
        this.a.a((List) obj);
    }
}
