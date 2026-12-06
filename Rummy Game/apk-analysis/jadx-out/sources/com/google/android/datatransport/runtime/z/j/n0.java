package com.google.android.datatransport.runtime.z.j;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 implements com.google.android.datatransport.runtime.dagger.internal.b<String> {
    private final Provider<Context> a;

    public n0(Provider<Context> provider) {
        this.a = provider;
    }

    public static n0 a(Provider<Context> provider) {
        return new n0(provider);
    }

    public static String c(Context context) {
        String strB = l0.b(context);
        com.google.android.datatransport.runtime.dagger.internal.d.c(strB, "Cannot return null from a non-@Nullable @Provides method");
        return strB;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.a.get());
    }
}
