package com.google.android.datatransport.runtime;

import javax.inject.Provider;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements com.google.android.datatransport.runtime.dagger.internal.b<t> {
    private final Provider<com.google.android.datatransport.runtime.a0.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<com.google.android.datatransport.runtime.a0.a> f3374b;
    private final Provider<com.google.android.datatransport.runtime.z.e> c;
    private final Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.t> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.v> f3375e;

    public v(Provider<com.google.android.datatransport.runtime.a0.a> provider, Provider<com.google.android.datatransport.runtime.a0.a> provider2, Provider<com.google.android.datatransport.runtime.z.e> provider3, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.t> provider4, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.v> provider5) {
        this.a = provider;
        this.f3374b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.f3375e = provider5;
    }

    public static v a(Provider<com.google.android.datatransport.runtime.a0.a> provider, Provider<com.google.android.datatransport.runtime.a0.a> provider2, Provider<com.google.android.datatransport.runtime.z.e> provider3, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.t> provider4, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.v> provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, com.google.android.datatransport.runtime.z.e eVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.t tVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.v vVar) {
        return new t(aVar, aVar2, eVar, tVar, vVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c(this.a.get(), this.f3374b.get(), this.c.get(), this.d.get(), this.f3375e.get());
    }
}
