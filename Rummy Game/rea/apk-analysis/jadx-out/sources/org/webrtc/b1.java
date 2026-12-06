package org.webrtc;

/* JADX INFO: compiled from: NativeLibrary.java */
/* JADX INFO: loaded from: classes4.dex */
class b1 {
    private static String a = "NativeLibrary";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f6849b = new Object();
    private static boolean c;

    /* JADX INFO: compiled from: NativeLibrary.java */
    static class a implements c1 {
        a() {
        }

        @Override // org.webrtc.c1
        public boolean a(String str) {
            Logging.b(b1.a, "Loading library: " + str);
            try {
                System.loadLibrary(str);
                return true;
            } catch (UnsatisfiedLinkError e2) {
                Logging.e(b1.a, "Failed to load native library: " + str, e2);
                return false;
            }
        }
    }

    static void b(c1 c1Var, String str) {
        synchronized (f6849b) {
            if (c) {
                Logging.b(a, "Native library has already been loaded.");
                return;
            }
            Logging.b(a, "Loading native library: " + str);
            c = c1Var.a(str);
        }
    }

    static boolean c() {
        boolean z;
        synchronized (f6849b) {
            z = c;
        }
        return z;
    }
}
