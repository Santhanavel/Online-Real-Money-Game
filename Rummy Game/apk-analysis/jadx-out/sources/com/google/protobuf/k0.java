package com.google.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
final class k0 {
    private static final i0 a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i0 f4951b = new j0();

    static i0 a() {
        return a;
    }

    static i0 b() {
        return f4951b;
    }

    private static i0 c() {
        try {
            return (i0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
