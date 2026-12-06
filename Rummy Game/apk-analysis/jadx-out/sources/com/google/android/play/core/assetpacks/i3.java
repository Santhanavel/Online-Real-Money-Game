package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public final class i3 implements com.google.android.play.core.internal.f1<Executor> {
    public static Executor b() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(y2.a);
        com.google.android.play.core.internal.q0.j(executorServiceNewSingleThreadExecutor);
        return executorServiceNewSingleThreadExecutor;
    }

    @Override // com.google.android.play.core.internal.f1
    public final /* bridge */ /* synthetic */ Executor a() {
        return b();
    }
}
