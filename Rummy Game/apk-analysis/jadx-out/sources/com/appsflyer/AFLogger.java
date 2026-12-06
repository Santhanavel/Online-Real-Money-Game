package com.appsflyer;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import com.appsflyer.internal.ab;
import com.appsflyer.internal.aj;
import com.appsflyer.internal.aw;

/* JADX INFO: loaded from: classes.dex */
public class AFLogger {
    private static final long valueOf = System.currentTimeMillis();

    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private int AFKeystoreWrapper;

        LogLevel(int i) {
            this.AFKeystoreWrapper = i;
        }

        public final int getLevel() {
            return this.AFKeystoreWrapper;
        }
    }

    private static String AFInAppEventParameterName(String str, boolean z) {
        if (str == null) {
            str = "null";
        }
        if (!z && LogLevel.VERBOSE.getLevel() > AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) {
            return str;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(System.currentTimeMillis() - valueOf);
        sb.append(") [");
        sb.append(Thread.currentThread().getName());
        sb.append("] ");
        sb.append(str);
        return sb.toString();
    }

    private static boolean AFInAppEventType(LogLevel logLevel) {
        return logLevel.getLevel() <= AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel());
    }

    public static void AFKeystoreWrapper(String str) {
        if (!AFInAppEventType()) {
            Log.d("AppsFlyer_6.6.1", AFInAppEventParameterName(str, false));
        }
        aj.values().AFKeystoreWrapper("F", str);
    }

    public static void afDebugLog(String str) {
        if (AFInAppEventType(LogLevel.DEBUG)) {
            Log.d("AppsFlyer_6.6.1", AFInAppEventParameterName(str, false));
        }
        aj.values().AFKeystoreWrapper("D", AFInAppEventParameterName(str, true));
    }

    public static void afErrorLog(String str, Throwable th) {
        AFInAppEventParameterName(str, th, true, false);
    }

    public static void afInfoLog(String str, boolean z) {
        if (AFInAppEventType(LogLevel.INFO)) {
            Log.i("AppsFlyer_6.6.1", AFInAppEventParameterName(str, false));
        }
        if (z) {
            aj.values().AFKeystoreWrapper("I", AFInAppEventParameterName(str, true));
        }
    }

    public static void afRDLog(String str) {
        if (AFInAppEventType(LogLevel.VERBOSE)) {
            Log.v("AppsFlyer_6.6.1", AFInAppEventParameterName(str, false));
        }
        aj.values().AFKeystoreWrapper("V", AFInAppEventParameterName(str, true));
    }

    public static void afWarnLog(String str) {
        AFInAppEventParameterName(str);
    }

    public static void afErrorLog(String str, Throwable th, boolean z) {
        AFInAppEventParameterName(str, th, true, z);
    }

    private static boolean AFInAppEventType() {
        return AppsFlyerProperties.getInstance().isLogsDisabledCompletely();
    }

    public static void afErrorLog(Throwable th) {
        AFInAppEventParameterName(null, th, false, false);
    }

    private static void AFInAppEventParameterName(String str, Throwable th, boolean z, boolean z2) {
        if (AFInAppEventType(LogLevel.ERROR)) {
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(th.getClass().getSimpleName());
                sb.append(" at ");
                sb.append(th.getStackTrace()[0].toString());
                str = sb.toString();
            }
            String strAFInAppEventParameterName = AFInAppEventParameterName(str, false);
            if (z2) {
                Log.e("AppsFlyer_6.6.1", strAFInAppEventParameterName, th);
            } else if (z) {
                Log.d("AppsFlyer_6.6.1", strAFInAppEventParameterName);
            }
        }
        aj.values().AFInAppEventParameterName(th);
        Application application = aw.AFInAppEventParameterName;
        if (application != null) {
            SharedPreferences.Editor editorEdit = ab.values(application).edit();
            Application application2 = aw.AFInAppEventParameterName;
            editorEdit.putLong("exception_number", (application2 == null ? -1L : ab.values(application2).getLong("exception_number", 0L)) + 1).apply();
        }
    }

    public static void afInfoLog(String str) {
        afInfoLog(str, true);
    }

    public static void AFInAppEventParameterName(String str) {
        if (AFInAppEventType(LogLevel.WARNING)) {
            Log.w("AppsFlyer_6.6.1", AFInAppEventParameterName(str, false));
        }
        aj.values().AFKeystoreWrapper("W", AFInAppEventParameterName(str, true));
    }
}
