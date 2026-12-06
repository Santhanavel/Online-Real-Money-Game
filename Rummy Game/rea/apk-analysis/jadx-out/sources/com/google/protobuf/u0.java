package com.google.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes2.dex */
final class u0 {
    private static final s0 a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s0 f4966b = new t0();

    static s0 a() {
        return a;
    }

    static s0 b() {
        return f4966b;
    }

    private static s0 c() {
        try {
            return (s0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
