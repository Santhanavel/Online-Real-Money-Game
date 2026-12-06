package com.google.android.datatransport.runtime.z.j;

/* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 implements com.google.android.datatransport.runtime.dagger.internal.b<Integer> {

    /* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
    private static final class a {
        private static final o0 a = new o0();
    }

    public static o0 a() {
        return a.a;
    }

    public static int c() {
        return l0.c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
