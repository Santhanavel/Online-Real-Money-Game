package com.google.firebase.crash;

import com.google.android.gms.internal.crash.k;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class g implements Callable<k> {
    private final /* synthetic */ f a;

    g(f fVar) {
        this.a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ k call() throws Exception {
        return this.a.c();
    }
}
