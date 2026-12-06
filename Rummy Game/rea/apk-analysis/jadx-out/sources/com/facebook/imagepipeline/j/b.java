package com.facebook.imagepipeline.j;

/* JADX INFO: compiled from: FrescoSystrace.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static volatile a a;

    /* JADX INFO: compiled from: FrescoSystrace.java */
    public interface a {
        void a(String str);

        void b();

        boolean isTracing();
    }

    private b() {
    }

    public static void a(String str) {
        c().a(str);
    }

    public static void b() {
        c().b();
    }

    private static a c() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new com.facebook.imagepipeline.j.a();
                }
            }
        }
        return a;
    }

    public static boolean d() {
        return c().isTracing();
    }
}
