package com.google.android.datatransport.runtime.z.j;

/* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 implements com.google.android.datatransport.runtime.dagger.internal.b<k0> {

    /* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
    private static final class a {
        private static final p0 a = new p0();
    }

    public static p0 a() {
        return a.a;
    }

    public static k0 c() {
        k0 k0VarD = l0.d();
        com.google.android.datatransport.runtime.dagger.internal.d.c(k0VarD, "Cannot return null from a non-@Nullable @Provides method");
        return k0VarD;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k0 get() {
        return c();
    }
}
