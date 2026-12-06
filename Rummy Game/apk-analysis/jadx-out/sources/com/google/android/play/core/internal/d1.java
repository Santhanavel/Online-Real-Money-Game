package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class d1<T> implements f1<T> {
    private f1<T> a;

    public static <T> void b(f1<T> f1Var, f1<T> f1Var2) {
        q0.i(f1Var2);
        d1 d1Var = (d1) f1Var;
        if (d1Var.a != null) {
            throw new IllegalStateException();
        }
        d1Var.a = f1Var2;
    }

    @Override // com.google.android.play.core.internal.f1
    public final T a() {
        f1<T> f1Var = this.a;
        if (f1Var != null) {
            return f1Var.a();
        }
        throw new IllegalStateException();
    }
}
