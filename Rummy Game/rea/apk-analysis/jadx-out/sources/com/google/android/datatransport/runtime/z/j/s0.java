package com.google.android.datatransport.runtime.z.j;

import javax.inject.Provider;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements com.google.android.datatransport.runtime.dagger.internal.b<r0> {
    private final Provider<com.google.android.datatransport.runtime.a0.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<com.google.android.datatransport.runtime.a0.a> f3399b;
    private final Provider<k0> c;
    private final Provider<t0> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<String> f3400e;

    public s0(Provider<com.google.android.datatransport.runtime.a0.a> provider, Provider<com.google.android.datatransport.runtime.a0.a> provider2, Provider<k0> provider3, Provider<t0> provider4, Provider<String> provider5) {
        this.a = provider;
        this.f3399b = provider2;
        this.c = provider3;
        this.d = provider4;
        this.f3400e = provider5;
    }

    public static s0 a(Provider<com.google.android.datatransport.runtime.a0.a> provider, Provider<com.google.android.datatransport.runtime.a0.a> provider2, Provider<k0> provider3, Provider<t0> provider4, Provider<String> provider5) {
        return new s0(provider, provider2, provider3, provider4, provider5);
    }

    public static r0 c(com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, Object obj, Object obj2, com.google.android.datatransport.runtime.w.a<String> aVar3) {
        return new r0(aVar, aVar2, (k0) obj, (t0) obj2, aVar3);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r0 get() {
        return c(this.a.get(), this.f3399b.get(), this.c.get(), this.d.get(), com.google.android.datatransport.runtime.dagger.internal.a.a(this.f3400e));
    }
}
