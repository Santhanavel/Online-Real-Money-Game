package com.facebook.imagepipeline.g;

/* JADX INFO: compiled from: FrescoInstrumenter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static volatile InterfaceC0175a a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrescoInstrumenter.java */
    public interface InterfaceC0175a {
        Runnable a(Runnable runnable, String str);

        void b(Object obj, Throwable th);

        Object c(String str);

        void d(Object obj);

        Object e(Object obj, String str);

        boolean isTracing();
    }

    public static Runnable a(Runnable runnable, String str) {
        InterfaceC0175a interfaceC0175a = a;
        if (interfaceC0175a == null || runnable == null) {
            return runnable;
        }
        if (str == null) {
            str = "";
        }
        return interfaceC0175a.a(runnable, str);
    }

    public static boolean b() {
        InterfaceC0175a interfaceC0175a = a;
        if (interfaceC0175a == null) {
            return false;
        }
        return interfaceC0175a.isTracing();
    }

    public static void c(Object obj, Throwable th) {
        InterfaceC0175a interfaceC0175a = a;
        if (interfaceC0175a == null || obj == null) {
            return;
        }
        interfaceC0175a.b(obj, th);
    }

    public static Object d(String str) {
        InterfaceC0175a interfaceC0175a = a;
        if (interfaceC0175a == null || str == null) {
            return null;
        }
        return interfaceC0175a.c(str);
    }

    public static Object e(Object obj, String str) {
        InterfaceC0175a interfaceC0175a = a;
        if (interfaceC0175a == null || obj == null) {
            return null;
        }
        return interfaceC0175a.e(obj, str);
    }

    public static void f(Object obj) {
        InterfaceC0175a interfaceC0175a = a;
        if (interfaceC0175a == null || obj == null) {
            return;
        }
        interfaceC0175a.d(obj);
    }
}
