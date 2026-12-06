package com.facebook.react.uimanager;

/* JADX INFO: compiled from: ReactRootViewTagGenerator.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {
    private static int a = 1;

    public static synchronized int a() {
        int i;
        i = a;
        a += 10;
        return i;
    }
}
