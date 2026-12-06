package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
public final class j2 implements com.google.android.play.core.internal.f1<i2> {
    private final com.google.android.play.core.internal.f1<a0> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.f1<j3> f4322b;

    public j2(com.google.android.play.core.internal.f1<a0> f1Var, com.google.android.play.core.internal.f1<j3> f1Var2) {
        this.a = f1Var;
        this.f4322b = f1Var2;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ i2 a() {
        return new i2(this.a.a(), com.google.android.play.core.internal.e1.c(this.f4322b));
    }
}
