package com.appsflyer.internal;

import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class ch implements Runnable {
    private static final List<String> AFKeystoreWrapper = Arrays.asList("googleplay", "playstore", "googleplaystore");
    private final bz AFInAppEventParameterName;
    private final int AFInAppEventType;
    private final aj AFLogger;
    private final cd afDebugLog;
    private final au afErrorLog;
    private final cm afInfoLog;
    private final ba afRDLog;
    private final AtomicInteger valueOf;
    final ScheduledExecutorService values;

    ch(az azVar) {
        if (m.values == null) {
            m.values = new m();
        }
        this.values = m.values.valueOf();
        this.valueOf = new AtomicInteger(0);
        this.AFInAppEventParameterName = azVar.values();
        this.afDebugLog = azVar.afRDLog();
        this.afErrorLog = azVar.AFKeystoreWrapper();
        this.afInfoLog = azVar.afInfoLog();
        this.AFLogger = azVar.afErrorLog();
        this.afRDLog = azVar.AFInAppEventParameterName();
        this.AFInAppEventType = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strConcat;
        String str = this.afDebugLog.AFKeystoreWrapper;
        if (str == null || str.trim().length() == 0) {
            AFLogger.afDebugLog("[GCD-E05] AppsFlyer dev key is missing");
            ck.AFInAppEventType("AppsFlyer dev key is missing");
            return;
        }
        if (this.afDebugLog.AFInAppEventParameterName()) {
            AFLogger.afDebugLog("[GCD-E03] 'isStopTracking' enabled");
            ck.AFInAppEventType("'isStopTracking' enabled");
            return;
        }
        this.valueOf.incrementAndGet();
        try {
            String strAFInAppEventParameterName = ab.AFInAppEventParameterName(this.AFInAppEventParameterName, this.afErrorLog.values());
            if (strAFInAppEventParameterName == null) {
                strConcat = "";
            } else if (AFKeystoreWrapper.contains(strAFInAppEventParameterName.toLowerCase())) {
                AFLogger.afWarnLog(String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", strAFInAppEventParameterName));
                strConcat = "";
            } else {
                strConcat = Constants.ACCEPT_TIME_SEPARATOR_SERVER.concat(String.valueOf(strAFInAppEventParameterName));
            }
            bb<Map<String, Object>> bbVarValueOf = this.afRDLog.valueOf(strConcat, str);
            String str2 = bbVarValueOf.AFKeystoreWrapper.AFKeystoreWrapper;
            aj.values().AFInAppEventParameterName(str2, "");
            ae.AFInAppEventParameterName("[GCD-B01] URL: ".concat(String.valueOf(str2)));
            this.afInfoLog.afRDLog = System.currentTimeMillis();
            bl<Map<String, Object>> blVarAFInAppEventParameterName = bbVarValueOf.AFInAppEventParameterName();
            Map<String, Object> body = blVarAFInAppEventParameterName.getBody();
            String string = new JSONObject(body).toString();
            int statusCode = blVarAFInAppEventParameterName.getStatusCode();
            aj.values().AFKeystoreWrapper(str2, statusCode, string);
            if (statusCode == 200 || statusCode == 404) {
                cm cmVar = this.afInfoLog;
                int i = this.AFInAppEventType;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (cmVar.afRDLog != 0) {
                    cmVar.AFKeystoreWrapper.put("net", Long.valueOf(jCurrentTimeMillis - cmVar.afRDLog));
                } else {
                    AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
                }
                cmVar.AFKeystoreWrapper.put("retries", Integer.valueOf(i));
                cmVar.values.AFInAppEventType("gcd", new JSONObject(cmVar.AFKeystoreWrapper).toString());
                ae.AFInAppEventParameterName("Attribution data: ".concat(String.valueOf(string)));
                Map<String, Object> map = body;
                Boolean bool = (Boolean) map.get("iscache");
                if (statusCode == 404) {
                    map.remove("error_reason");
                    map.remove("status_code");
                    map.put("af_status", "Organic");
                    map.put("af_message", "organic install");
                }
                if (bool != null && !bool.booleanValue()) {
                    this.AFInAppEventParameterName.AFKeystoreWrapper("appsflyerConversionDataCacheExpiration", System.currentTimeMillis());
                }
                if (map.containsKey("af_siteid")) {
                    if (map.containsKey(AFInAppEventParameterName.AF_CHANNEL)) {
                        StringBuilder sb = new StringBuilder("[Invite] Detected App-Invite via channel: ");
                        sb.append(map.get(AFInAppEventParameterName.AF_CHANNEL));
                        AFLogger.afDebugLog(sb.toString());
                    } else {
                        AFLogger.afDebugLog(String.format("[CrossPromotion] App was installed via %s's Cross Promotion", map.get("af_siteid")));
                    }
                }
                if (map.containsKey("af_siteid")) {
                    StringBuilder sb2 = new StringBuilder("[Invite] Detected App-Invite via channel: ");
                    sb2.append(map.get(AFInAppEventParameterName.AF_CHANNEL));
                    AFLogger.afDebugLog(sb2.toString());
                }
                map.put("is_first_launch", Boolean.FALSE);
                this.AFInAppEventParameterName.AFInAppEventType("attributionId", new JSONObject(map).toString());
                if (ab.AFInAppEventParameterName != null && this.valueOf.intValue() <= 1) {
                    try {
                        Map<String, Object> mapAFInAppEventParameterName = cl.AFInAppEventParameterName(this.AFInAppEventParameterName);
                        if (!this.AFInAppEventParameterName.AFKeystoreWrapper("sixtyDayConversionData")) {
                            mapAFInAppEventParameterName.put("is_first_launch", Boolean.TRUE);
                        }
                        map = mapAFInAppEventParameterName;
                    } catch (cc e2) {
                        AFLogger.afErrorLog("Exception while trying to fetch attribution data. ", e2);
                    }
                    ck.AFKeystoreWrapper(map);
                }
            } else if ((statusCode == 403 || statusCode >= 500) && this.AFInAppEventType < 2) {
                ch chVar = new ch(this);
                ab.AFKeystoreWrapper();
                ab.AFInAppEventParameterName(chVar.values, chVar, 10L, TimeUnit.MILLISECONDS);
            } else {
                ck.AFInAppEventType("Error connection to server: ".concat(String.valueOf(statusCode)));
            }
        } catch (Throwable th) {
            try {
                if (this.AFInAppEventType < 2) {
                    ch chVar2 = new ch(this);
                    ab.AFKeystoreWrapper();
                    ab.AFInAppEventParameterName(chVar2.values, chVar2, 10L, TimeUnit.MILLISECONDS);
                } else {
                    ck.AFInAppEventType(th.getMessage());
                }
                AFLogger.afErrorLog(th.getMessage(), th);
            } catch (Throwable th2) {
                this.valueOf.decrementAndGet();
                throw th2;
            }
        }
        this.valueOf.decrementAndGet();
        this.values.shutdown();
        AFLogger.afDebugLog("[GCD-A03] Server retrieving attempt finished");
    }

    private ch(ch chVar) {
        if (m.values == null) {
            m.values = new m();
        }
        this.values = m.values.valueOf();
        this.valueOf = new AtomicInteger(0);
        this.AFInAppEventParameterName = chVar.AFInAppEventParameterName;
        this.afDebugLog = chVar.afDebugLog;
        this.afErrorLog = chVar.afErrorLog;
        this.afInfoLog = chVar.afInfoLog;
        this.AFLogger = chVar.AFLogger;
        this.afRDLog = chVar.afRDLog;
        this.AFInAppEventType = chVar.AFInAppEventType + 1;
    }
}
