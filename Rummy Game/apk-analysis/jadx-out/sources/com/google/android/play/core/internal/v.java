package com.google.android.play.core.internal;

import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class v {
    public static u a() {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            throw new AssertionError("Unsupported Android Version");
        }
        switch (i) {
            case 21:
                return new b0();
            case 22:
                return new c0();
            case 23:
                return new g0();
            case 24:
                return new h0();
            case 25:
                return new i0();
            case 26:
                return new l0();
            case 27:
                if (Build.VERSION.PREVIEW_SDK_INT == 0) {
                    return new m0();
                }
                break;
        }
        return new o0();
    }

    public static String b(File file) {
        if (!file.getName().endsWith(".apk")) {
            throw new IllegalArgumentException("Non-apk found in splits directory.");
        }
        String str = "";
        String strReplaceFirst = file.getName().replaceFirst("(_\\d+)?\\.apk", "");
        if (strReplaceFirst.equals("base-master")) {
            return "";
        }
        String str2 = "base-";
        if (strReplaceFirst.startsWith("base-")) {
            str = "config.";
        } else {
            strReplaceFirst = strReplaceFirst.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ".config.");
            str2 = ".config.master";
        }
        return strReplaceFirst.replace(str2, str);
    }

    public static void c(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static <T> void d(T t2, Object obj) {
        if (t2 == null) {
            throw new NullPointerException((String) obj);
        }
    }
}
