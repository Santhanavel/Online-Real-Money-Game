package com.google.android.datatransport.runtime.a0;

/* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.google.android.datatransport.runtime.dagger.internal.b<com.google.android.datatransport.runtime.a0.a> {

    /* JADX INFO: compiled from: TimeModule_EventClockFactory.java */
    private static final class a {
        private static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    public static com.google.android.datatransport.runtime.a0.a b() {
        com.google.android.datatransport.runtime.a0.a aVarA = b.a();
        com.google.android.datatransport.runtime.dagger.internal.d.c(aVarA, "Cannot return null from a non-@Nullable @Provides method");
        return aVarA;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.google.android.datatransport.runtime.a0.a get() {
        return b();
    }
}
