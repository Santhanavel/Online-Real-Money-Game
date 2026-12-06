package com.google.android.datatransport.runtime.z;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import javax.inject.Provider;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements com.google.android.datatransport.runtime.dagger.internal.b<SchedulerConfig> {
    private final Provider<com.google.android.datatransport.runtime.a0.a> a;

    public g(Provider<com.google.android.datatransport.runtime.a0.a> provider) {
        this.a = provider;
    }

    public static SchedulerConfig a(com.google.android.datatransport.runtime.a0.a aVar) {
        SchedulerConfig schedulerConfigA = f.a(aVar);
        com.google.android.datatransport.runtime.dagger.internal.d.c(schedulerConfigA, "Cannot return null from a non-@Nullable @Provides method");
        return schedulerConfigA;
    }

    public static g b(Provider<com.google.android.datatransport.runtime.a0.a> provider) {
        return new g(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return a(this.a.get());
    }
}
