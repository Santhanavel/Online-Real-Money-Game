package com.google.android.play.core.splitinstall;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    static {
        new com.google.android.play.core.internal.g("SplitInstallInfoProvider");
    }

    public j(Context context) {
        context.getPackageName();
    }

    public static boolean a(String str) {
        return str.startsWith("config.");
    }

    public static boolean b(String str) {
        return a(str) || str.contains(".config.");
    }
}
