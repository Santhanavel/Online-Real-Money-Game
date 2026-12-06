package com.facebook.soloader.n;

/* JADX INFO: compiled from: NativeLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static b a;

    private a() {
    }

    public static synchronized void a(b bVar) {
        if (a != null) {
            throw new IllegalStateException("Cannot re-initialize NativeLoader.");
        }
        a = bVar;
    }

    public static synchronized void b(b bVar) {
        if (!c()) {
            a(bVar);
        }
    }

    public static synchronized boolean c() {
        return a != null;
    }

    public static boolean d(String str) {
        return e(str, 0);
    }

    public static boolean e(String str, int i) {
        synchronized (a.class) {
            if (a == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return a.a(str, i);
    }
}
