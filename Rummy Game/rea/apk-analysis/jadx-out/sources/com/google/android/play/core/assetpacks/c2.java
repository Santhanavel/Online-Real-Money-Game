package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class c2 implements Runnable {
    private final a0 a;

    private c2(a0 a0Var) {
        this.a = a0Var;
    }

    static Runnable a(a0 a0Var) {
        return new c2(a0Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.F();
    }
}
