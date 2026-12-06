package com.airbnb.lottie;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f1996b = false;
    private static String[] c;
    private static long[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f1997e;
    private static int f;

    public static void a(String str) {
        if (f1996b) {
            int i = f1997e;
            if (i == 20) {
                f++;
                return;
            }
            c[i] = str;
            d[i] = System.nanoTime();
            androidx.core.os.i.a(str);
            f1997e++;
        }
    }

    public static float b(String str) {
        int i = f;
        if (i > 0) {
            f = i - 1;
            return 0.0f;
        }
        if (!f1996b) {
            return 0.0f;
        }
        int i2 = f1997e - 1;
        f1997e = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(c[i2])) {
            androidx.core.os.i.b();
            return (System.nanoTime() - d[f1997e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + c[f1997e] + ".");
    }
}
