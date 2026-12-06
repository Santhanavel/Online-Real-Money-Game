package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h0 extends i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Callable<String> f3561e;

    /* synthetic */ h0(Callable callable, g0 g0Var) {
        super(false, null, null);
        this.f3561e = callable;
    }

    @Override // com.google.android.gms.common.i0
    final String a() {
        try {
            return this.f3561e.call();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
