package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 {
    private static final String a = "k1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SQLiteDatabase f5818b;

    private k1() throws Exception {
        throw new Exception("This class is not instantiable!");
    }

    public static synchronized SQLiteDatabase a(Context context) {
        if (f5818b == null) {
            try {
                f5818b = new v(context).getWritableDatabase();
            } catch (SQLiteException unused) {
                h(context);
                f5818b = new v(context).getWritableDatabase();
            }
        }
        return f5818b;
    }

    public static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            q1.j(a, "Unable to get verison info from app" + e2.getMessage());
            return "N/A";
        }
    }

    public static String c(Context context, String str) {
        String string = "www";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("host.type")) {
                return "www";
            }
            string = applicationInfo.metaData.getString("host.type");
            q1.b(a, "Host Type", "hostType=" + string + " package=" + str);
            return string;
        } catch (PackageManager.NameNotFoundException unused) {
            q1.a(a, "No host type found in package " + str);
            return string;
        }
    }

    public static String d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    public static String e(String[] strArr, String str) {
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        int i = 0;
        String string = "";
        while (i < strArr.length) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(strArr[i].trim());
            sb.append(i == strArr.length + (-1) ? "" : str);
            string = sb.toString();
            i++;
        }
        return string;
    }

    public static boolean f(Context context) {
        if (context == null) {
            return false;
        }
        return c(context, context.getPackageName()).equalsIgnoreCase("development");
    }

    public static String[] g(String str, String str2) {
        if (str == null || str.trim().length() <= 0) {
            return null;
        }
        return str.trim().split("[" + str2 + "]");
    }

    public static SQLiteDatabase h(Context context) {
        try {
            q1.a(a, "deleteDatabase so we can create it from scratch");
            boolean zDeleteDatabase = context.deleteDatabase("MAPDataStore.db");
            q1.a(a, "deleteDatabase was successful : " + zDeleteDatabase);
        } catch (SQLiteException e2) {
            q1.a(a, "deleteDatabase exception: " + e2.getMessage());
        }
        return f5818b;
    }

    public static String i(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : context.getPackageName());
    }
}
