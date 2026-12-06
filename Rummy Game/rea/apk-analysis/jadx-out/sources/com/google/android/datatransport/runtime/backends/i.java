package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements com.google.android.datatransport.runtime.dagger.internal.b<h> {
    private final Provider<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<com.google.android.datatransport.runtime.a0.a> f3319b;
    private final Provider<com.google.android.datatransport.runtime.a0.a> c;

    public i(Provider<Context> provider, Provider<com.google.android.datatransport.runtime.a0.a> provider2, Provider<com.google.android.datatransport.runtime.a0.a> provider3) {
        this.a = provider;
        this.f3319b = provider2;
        this.c = provider3;
    }

    public static i a(Provider<Context> provider, Provider<com.google.android.datatransport.runtime.a0.a> provider2, Provider<com.google.android.datatransport.runtime.a0.a> provider3) {
        return new i(provider, provider2, provider3);
    }

    public static h c(Context context, com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2) {
        return new h(context, aVar, aVar2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c(this.a.get(), this.f3319b.get(), this.c.get());
    }
}
