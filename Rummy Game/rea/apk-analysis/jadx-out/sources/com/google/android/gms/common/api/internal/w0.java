package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class w0 extends p1 {
    private final WeakReference<x0> a;

    w0(x0 x0Var) {
        this.a = new WeakReference<>(x0Var);
    }

    @Override // com.google.android.gms.common.api.internal.p1
    public final void a() {
        x0 x0Var = this.a.get();
        if (x0Var == null) {
            return;
        }
        x0.w(x0Var);
    }
}
