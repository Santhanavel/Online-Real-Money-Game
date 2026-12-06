package com.facebook.react.v;

/* JADX INFO: compiled from: ReactFeatureFlags.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static volatile boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f3208b = false;
    public static boolean c = false;
    public static boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f3209e = false;
    public static boolean f = false;
    public static boolean g = false;
    public static boolean h = false;
    public static boolean i = false;
    private static InterfaceC0201a j;

    /* JADX INFO: renamed from: com.facebook.react.v.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReactFeatureFlags.java */
    public interface InterfaceC0201a {
        boolean get();
    }

    public static boolean a() {
        InterfaceC0201a interfaceC0201a = j;
        if (interfaceC0201a != null) {
            return interfaceC0201a.get();
        }
        return false;
    }
}
