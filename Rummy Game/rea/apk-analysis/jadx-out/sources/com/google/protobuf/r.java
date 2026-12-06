package com.google.protobuf;

/* JADX INFO: compiled from: ExtensionSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
final class r {
    private static final p<?> a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p<?> f4961b = c();

    static p<?> a() {
        p<?> pVar = f4961b;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p<?> b() {
        return a;
    }

    private static p<?> c() {
        try {
            return (p) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
