package com.google.android.datatransport.runtime.a0;

/* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.google.android.datatransport.runtime.dagger.internal.b<com.google.android.datatransport.runtime.a0.a> {

    /* JADX INFO: compiled from: TimeModule_UptimeClockFactory.java */
    private static final class a {
        private static final d a = new d();
    }

    public static d a() {
        return a.a;
    }

    public static com.google.android.datatransport.runtime.a0.a c() {
        com.google.android.datatransport.runtime.a0.a aVarB = b.b();
        com.google.android.datatransport.runtime.dagger.internal.d.c(aVarB, "Cannot return null from a non-@Nullable @Provides method");
        return aVarB;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.android.datatransport.runtime.a0.a get() {
        return c();
    }
}
