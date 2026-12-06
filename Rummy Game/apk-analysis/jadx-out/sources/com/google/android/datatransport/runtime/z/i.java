package com.google.android.datatransport.runtime.z;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.z.j.j0;
import javax.inject.Provider;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements com.google.android.datatransport.runtime.dagger.internal.b<x> {
    private final Provider<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<j0> f3382b;
    private final Provider<SchedulerConfig> c;
    private final Provider<com.google.android.datatransport.runtime.a0.a> d;

    public i(Provider<Context> provider, Provider<j0> provider2, Provider<SchedulerConfig> provider3, Provider<com.google.android.datatransport.runtime.a0.a> provider4) {
        this.a = provider;
        this.f3382b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static i a(Provider<Context> provider, Provider<j0> provider2, Provider<SchedulerConfig> provider3, Provider<com.google.android.datatransport.runtime.a0.a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, j0 j0Var, SchedulerConfig schedulerConfig, com.google.android.datatransport.runtime.a0.a aVar) {
        x xVarA = h.a(context, j0Var, schedulerConfig, aVar);
        com.google.android.datatransport.runtime.dagger.internal.d.c(xVarA, "Cannot return null from a non-@Nullable @Provides method");
        return xVarA;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c(this.a.get(), this.f3382b.get(), this.c.get(), this.d.get());
    }
}
