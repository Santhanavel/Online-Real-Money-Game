package com.google.android.datatransport.runtime.z.j;

/* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 implements com.google.android.datatransport.runtime.dagger.internal.b<String> {

    /* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
    private static final class a {
        private static final m0 a = new m0();
    }

    public static m0 a() {
        return a.a;
    }

    public static String b() {
        String strA = l0.a();
        com.google.android.datatransport.runtime.dagger.internal.d.c(strA, "Cannot return null from a non-@Nullable @Provides method");
        return strA;
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
