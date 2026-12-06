package com.google.protobuf;

/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes2.dex */
final class d {
    private static boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f4922b = a("libcore.io.Memory");
    private static final boolean c;

    static {
        c = (a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f4922b;
    }

    static boolean c() {
        return a || !(f4922b == null || c);
    }
}
