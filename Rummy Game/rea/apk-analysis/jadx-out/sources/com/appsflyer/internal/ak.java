package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ak {
    int AFInAppEventParameterName;
    String AFInAppEventType;
    long AFKeystoreWrapper;
    Throwable afErrorLog;
    da afInfoLog;
    long valueOf;
    String values;

    public ak() {
    }

    public static Map<String, String> valueOf(Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                map2.put(URLEncoder.encode(entry.getKey(), "utf-8"), URLEncoder.encode(entry.getValue(), "utf-8"));
            } catch (UnsupportedEncodingException e2) {
                AFLogger.afErrorLog(e2);
            }
        }
        return map2;
    }

    public ak(String str, String str2, long j, long j2, int i, da daVar, Throwable th) {
        this.values = str;
        this.AFInAppEventType = str2;
        this.valueOf = j;
        this.AFKeystoreWrapper = j2;
        this.AFInAppEventParameterName = i;
        this.afInfoLog = daVar;
        this.afErrorLog = th;
    }
}
