package com.gameskraft.rummyculture.utils;

import android.content.Context;
import android.util.Log;
import com.clevertap.android.sdk.CleverTapAPI;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppUtil {
    private static String TAG = "AppUtil";
    private static CleverTapAPI ct;

    public static CleverTapAPI getClevertapInstancefromContext(Context context) {
        if (ct == null) {
            try {
                ct = CleverTapAPI.T(context);
                CleverTapAPI.k1(-1);
                ct.A(false);
            } catch (Exception e2) {
                Log.e(TAG, "CleverTapMetaDataNotFoundException : " + e2.getMessage(), e2);
            }
        }
        return ct;
    }

    public static void sendCrashlyticsException(Exception exc) {
        FirebaseCrashlytics.getInstance().recordException(exc);
    }

    public static void setCrashlyticsSuperkey(String str, String str2) {
        FirebaseCrashlytics.getInstance().setCustomKey(str, str2);
    }

    public static void setCrashlyticsSuperkeysBatch(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            setCrashlyticsSuperkey(entry.getKey(), entry.getValue());
        }
    }
}
