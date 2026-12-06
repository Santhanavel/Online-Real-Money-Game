package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 {
    private static final String a = "q1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6993b = g();

    public static int a(String str, String str2) {
        return Log.d(str, str2);
    }

    public static int b(String str, String str2, String str3) {
        return c(str, str2, str3, null);
    }

    public static int c(String str, String str2, String str3, Throwable th) {
        if (str == null) {
            str = "NULL_TAG";
        }
        String str4 = str + ".PII";
        char c = 3;
        if (!f6993b) {
            if ((!h1.e() || !Log.isLoggable("com.amazon.identity.pii", 3)) && h1.e()) {
                str3 = "<obscured>";
            }
            return d(str4, str2, str3, th, 3);
        }
        c = 4;
        String strF = f(str2, str3);
        if (th != null) {
            return c == 4 ? Log.i(str4, strF, th) : Log.d(str4, strF, th);
        }
        return c == 4 ? Log.i(str4, strF) : Log.d(str4, strF);
    }

    private static int d(String str, String str2, String str3, Throwable th, int i) {
        String strF = f(str2, str3);
        if (th != null) {
            return i == 4 ? Log.i(str, strF, th) : Log.d(str, strF, th);
        }
        return i == 4 ? Log.i(str, strF) : Log.d(str, strF);
    }

    public static int e(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }

    private static String f(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer(str);
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    private static boolean g() {
        try {
            String str = Build.VERSION.INCREMENTAL;
            if (TextUtils.isEmpty(str)) {
                j(a, "Incremental version was empty");
                return false;
            }
            Pattern patternCompile = Pattern.compile("^(?:(.*?)_)??(?:([^_]*)_)?([0-9]+)$");
            b(a, "Extracting verison incremental", "Build.VERSION.INCREMENTAL: " + str);
            Matcher matcher = patternCompile.matcher(str);
            if (!matcher.find()) {
                b(a, "Incremental version '%s' was in invalid format.", "ver=" + str);
                return false;
            }
            if (matcher.groupCount() < 3) {
                h(a, "Error parsing build version string.");
                return false;
            }
            String strGroup = matcher.group(2);
            b(a, "Extracting flavor", "Build flavor: " + strGroup);
            if (!TextUtils.isEmpty(strGroup) && (strGroup.equals("userdebug") || strGroup.equals("eng"))) {
                i(a, "MAP is running on 1st party debug");
                return true;
            }
            return false;
        } catch (Exception e2) {
            e(a, e2.getMessage(), e2);
        }
    }

    public static int h(String str, String str2) {
        return Log.e(str, str2);
    }

    public static int i(String str, String str2) {
        return Log.i(str, str2);
    }

    public static int j(String str, String str2) {
        return Log.w(str, str2);
    }
}
