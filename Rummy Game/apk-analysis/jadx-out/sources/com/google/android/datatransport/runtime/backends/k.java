package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements com.google.android.datatransport.runtime.dagger.internal.b<j> {
    private final Provider<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider<h> f3322b;

    public k(Provider<Context> provider, Provider<h> provider2) {
        this.a = provider;
        this.f3322b = provider2;
    }

    public static k a(Provider<Context> provider, Provider<h> provider2) {
        return new k(provider, provider2);
    }

    public static j c(Context context, Object obj) {
        return new j(context, (h) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.a.get(), this.f3322b.get());
    }
}
