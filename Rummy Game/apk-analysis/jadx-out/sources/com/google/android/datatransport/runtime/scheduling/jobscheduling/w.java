package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.z.j.j0;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements com.google.android.datatransport.runtime.dagger.internal.b<v> {
    private final Provider<Executor> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<j0> f3371b;
    private final Provider<x> c;
    private final Provider<com.google.android.datatransport.runtime.synchronization.a> d;

    public w(Provider<Executor> provider, Provider<j0> provider2, Provider<x> provider3, Provider<com.google.android.datatransport.runtime.synchronization.a> provider4) {
        this.a = provider;
        this.f3371b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static w a(Provider<Executor> provider, Provider<j0> provider2, Provider<x> provider3, Provider<com.google.android.datatransport.runtime.synchronization.a> provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, j0 j0Var, x xVar, com.google.android.datatransport.runtime.synchronization.a aVar) {
        return new v(executor, j0Var, xVar, aVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c(this.a.get(), this.f3371b.get(), this.c.get(), this.d.get());
    }
}
