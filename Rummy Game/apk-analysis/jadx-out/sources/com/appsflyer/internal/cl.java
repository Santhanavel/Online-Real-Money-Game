package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class cl {
    static Map<String, Object> AFInAppEventParameterName(bz bzVar) throws cc {
        String strValues = bzVar.values("attributionId", (String) null);
        if (strValues == null || strValues.length() <= 0) {
            throw new cc();
        }
        return AFInAppEventType(strValues);
    }

    public static void AFInAppEventType(az azVar, h hVar, Integer num, Throwable th) {
        if (hVar.AFKeystoreWrapper()) {
            if (ab.AFInAppEventParameterName == null) {
                AFLogger.afDebugLog("[GCD-E01] AppsFlyerConversionListener is null - skip gcd");
                return;
            }
            bz bzVarValues = azVar.values();
            StringBuilder sb = new StringBuilder("[GCD-A01] Loading conversion data. Counter: ");
            sb.append(hVar.afWarnLog);
            AFLogger.afDebugLog(sb.toString());
            long jValues = bzVarValues.values("appsflyerConversionDataCacheExpiration");
            if (jValues != 0 && System.currentTimeMillis() - jValues > 5184000000L) {
                AFLogger.afDebugLog("[GCD-E02] Cached conversion data expired");
                bzVarValues.AFInAppEventParameterName("sixtyDayConversionData", true);
                bzVarValues.AFInAppEventType("attributionId", null);
                bzVarValues.AFKeystoreWrapper("appsflyerConversionDataCacheExpiration", 0L);
            }
            if (bzVarValues.values("attributionId", (String) null) == null) {
                if (th != null) {
                    StringBuilder sb2 = new StringBuilder("Launch exception: ");
                    sb2.append(th.getMessage());
                    ck.AFInAppEventType(sb2.toString());
                    return;
                } else {
                    if (num.intValue() != 200) {
                        ck.AFInAppEventType("Launch status code: ".concat(String.valueOf(num)));
                        return;
                    }
                    ch chVar = new ch(azVar);
                    ab.AFKeystoreWrapper();
                    ab.AFInAppEventParameterName(chVar.values, chVar, 10L, TimeUnit.MILLISECONDS);
                    return;
                }
            }
            if (bzVarValues.AFInAppEventType("appsFlyerCount") <= 1) {
                return;
            }
            try {
                Map<String, Object> mapAFInAppEventParameterName = AFInAppEventParameterName(bzVarValues);
                if (mapAFInAppEventParameterName == null) {
                    return;
                }
                try {
                    if (!mapAFInAppEventParameterName.containsKey("is_first_launch")) {
                        mapAFInAppEventParameterName.put("is_first_launch", Boolean.FALSE);
                    }
                    ck.AFKeystoreWrapper(mapAFInAppEventParameterName);
                } catch (Throwable th2) {
                    AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
                }
            } catch (cc e2) {
                AFLogger.afErrorLog(e2.getMessage(), e2);
            }
        }
    }

    private static Map<String, Object> AFInAppEventType(String str) {
        try {
            return bg.valueOf(str);
        } catch (JSONException e2) {
            StringBuilder sb = new StringBuilder("[GCD] Failed to parse GCD response: ");
            sb.append(e2.getMessage());
            AFLogger.afErrorLog(sb.toString(), e2);
            return null;
        }
    }
}
