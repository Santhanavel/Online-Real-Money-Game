package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.z.j.i0;
import com.google.android.datatransport.runtime.z.j.j0;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements com.google.android.datatransport.runtime.dagger.internal.b<t> {
    private final Provider<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<com.google.android.datatransport.runtime.backends.e> f3368b;
    private final Provider<j0> c;
    private final Provider<x> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<Executor> f3369e;
    private final Provider<com.google.android.datatransport.runtime.synchronization.a> f;
    private final Provider<com.google.android.datatransport.runtime.a0.a> g;
    private final Provider<com.google.android.datatransport.runtime.a0.a> h;
    private final Provider<i0> i;

    public u(Provider<Context> provider, Provider<com.google.android.datatransport.runtime.backends.e> provider2, Provider<j0> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<com.google.android.datatransport.runtime.synchronization.a> provider6, Provider<com.google.android.datatransport.runtime.a0.a> provider7, Provider<com.google.android.datatransport.runtime.a0.a> provider8, Provider<i0> provider9) {
        this.a = provider;
        this.f3368b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.f3369e = provider5;
        this.f = provider6;
        this.g = provider7;
        this.h = provider8;
        this.i = provider9;
    }

    public static u a(Provider<Context> provider, Provider<com.google.android.datatransport.runtime.backends.e> provider2, Provider<j0> provider3, Provider<x> provider4, Provider<Executor> provider5, Provider<com.google.android.datatransport.runtime.synchronization.a> provider6, Provider<com.google.android.datatransport.runtime.a0.a> provider7, Provider<com.google.android.datatransport.runtime.a0.a> provider8, Provider<i0> provider9) {
        return new u(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static t c(Context context, com.google.android.datatransport.runtime.backends.e eVar, j0 j0Var, x xVar, Executor executor, com.google.android.datatransport.runtime.synchronization.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, com.google.android.datatransport.runtime.a0.a aVar3, i0 i0Var) {
        return new t(context, eVar, j0Var, xVar, executor, aVar, aVar2, aVar3, i0Var);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c(this.a.get(), this.f3368b.get(), this.c.get(), this.d.get(), this.f3369e.get(), this.f.get(), this.g.get(), this.h.get(), this.i.get());
    }
}
