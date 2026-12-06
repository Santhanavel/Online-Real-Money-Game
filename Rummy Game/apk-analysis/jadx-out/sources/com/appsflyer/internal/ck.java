package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ck {
    static void AFInAppEventType(String str) {
        if (ab.AFInAppEventParameterName != null) {
            AFLogger.afDebugLog("[GCD-A02] Calling onConversionFailure with:\n".concat(String.valueOf(str)));
            ab.AFInAppEventParameterName.onConversionDataFail(str);
        }
    }

    static void AFKeystoreWrapper(Map<String, Object> map) {
        if (ab.AFInAppEventParameterName != null) {
            StringBuilder sb = new StringBuilder("[GCD-A02] Calling onConversionDataSuccess with:\n");
            sb.append(map.toString());
            AFLogger.afDebugLog(sb.toString());
            ab.AFInAppEventParameterName.onConversionDataSuccess(map);
        }
    }
}
