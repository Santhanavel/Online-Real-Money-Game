package in.juspay.hypersdk.core;

import android.util.Log;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public final class JuspayLogger {
    private JuspayLogger() {
    }

    public static void d(String str, String str2) {
        if (JuspayCoreLib.isAppDebuggable()) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (JuspayCoreLib.isAppDebuggable()) {
            Log.e(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (JuspayCoreLib.isAppDebuggable()) {
            Log.e(str, str2, th);
        }
    }

    public static void i(String str, String str2) {
        if (JuspayCoreLib.isAppDebuggable()) {
            Log.i(str, str2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public static void log(String str, String str2, String str3) {
        byte b2;
        switch (str2) {
            case "info":
                b2 = 3;
                break;
            case "debug":
                b2 = 4;
                break;
            case "error":
                b2 = 1;
                break;
            case "warning":
                b2 = 2;
                break;
            case "critical":
                b2 = 0;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1) {
            e(str, str3);
            return;
        }
        if (b2 == 2) {
            w(str, str3);
        } else if (b2 == 3) {
            i(str, str3);
        } else {
            if (b2 != 4) {
                return;
            }
            d(str, str3);
        }
    }

    public static void w(String str, String str2) {
        if (JuspayCoreLib.isAppDebuggable()) {
            Log.w(str, str2);
        }
    }
}
