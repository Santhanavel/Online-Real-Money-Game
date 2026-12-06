package com.scottyab.rootbeer;

/* JADX INFO: loaded from: classes3.dex */
public class RootBeerNative {
    private static boolean a = false;

    static {
        try {
            System.loadLibrary("toolChecker");
            a = true;
        } catch (UnsatisfiedLinkError e2) {
            com.scottyab.rootbeer.c.a.b(e2);
        }
    }

    public boolean a() {
        return a;
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z);
}
