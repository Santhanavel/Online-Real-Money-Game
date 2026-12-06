package com.facebook.imagepipeline.memory;

/* JADX INFO: compiled from: BitmapCounterProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final int a = b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2866b = 384;
    private static volatile b c;

    public static b a() {
        if (c == null) {
            synchronized (c.class) {
                if (c == null) {
                    c = new b(f2866b, a);
                }
            }
        }
        return c;
    }

    private static int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
