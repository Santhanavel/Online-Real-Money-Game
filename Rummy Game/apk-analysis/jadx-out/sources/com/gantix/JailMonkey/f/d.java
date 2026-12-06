package com.gantix.JailMonkey.f;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: RootedCheck.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static boolean a(Context context) {
        return (Build.VERSION.SDK_INT >= 23 ? new b() : new c()).a() || b(context);
    }

    private static boolean b(Context context) {
        return new com.scottyab.rootbeer.b(context).o();
    }
}
