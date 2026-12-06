package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements com.google.android.datatransport.runtime.dagger.internal.b<Executor> {

    /* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
    private static final class a {
        private static final l a = new l();
    }

    public static l a() {
        return a.a;
    }

    public static Executor b() {
        Executor executorA = k.a();
        com.google.android.datatransport.runtime.dagger.internal.d.c(executorA, "Cannot return null from a non-@Nullable @Provides method");
        return executorA;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
