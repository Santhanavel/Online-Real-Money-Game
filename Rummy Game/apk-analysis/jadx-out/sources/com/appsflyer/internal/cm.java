package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class cm {
    public long AFVersionDeclaration;
    public final bz values;
    public final Map<String, Object> AFInAppEventParameterName = new ConcurrentHashMap();
    public final Map<String, Object> valueOf = new ConcurrentHashMap();
    public final Map<String, Object> AFKeystoreWrapper = new ConcurrentHashMap();
    public long AFInAppEventType = 0;
    public long AFLogger = 0;
    public final long[] afInfoLog = new long[2];
    public final long[] afDebugLog = new long[2];
    public final long[] afErrorLog = new long[2];
    private long afWarnLog = 0;
    public long afRDLog = 0;

    public cm(bz bzVar) {
        this.values = bzVar;
        this.AFInAppEventParameterName.putAll(valueOf("first_launch"));
        this.valueOf.putAll(valueOf("ddl"));
        this.AFKeystoreWrapper.putAll(valueOf("gcd"));
        this.AFVersionDeclaration = bzVar.values("prev_session_dur");
    }

    public final boolean AFInAppEventParameterName() {
        return this.values.AFInAppEventType("appsFlyerCount") == 0;
    }

    public final void AFInAppEventType(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 1) {
            long j = this.afWarnLog;
            if (j == 0) {
                AFLogger.afInfoLog("Metrics: launch start ts is missing");
                return;
            }
            this.AFInAppEventParameterName.put("net", Long.valueOf(jCurrentTimeMillis - j));
            this.values.AFInAppEventType("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
        }
    }

    public final void valueOf() {
        this.AFLogger = System.currentTimeMillis();
        if (AFInAppEventParameterName()) {
            long j = this.AFInAppEventType;
            if (j == 0) {
                AFLogger.afInfoLog("Metrics: init ts is missing");
                return;
            }
            this.AFInAppEventParameterName.put("init_to_fg", Long.valueOf(this.AFLogger - j));
            this.values.AFInAppEventType("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
        }
    }

    public final void values(ci ciVar) {
        if (AFInAppEventParameterName()) {
            this.AFInAppEventParameterName.put("start_with", ciVar.toString());
            this.values.AFInAppEventType("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
        }
    }

    public final void valueOf(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.afWarnLog = jCurrentTimeMillis;
        if (i == 1) {
            long j = this.AFLogger;
            if (j != 0) {
                this.AFInAppEventParameterName.put("from_fg", Long.valueOf(jCurrentTimeMillis - j));
                this.values.AFInAppEventType("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: fg ts is missing");
        }
    }

    public final void valueOf(DeepLinkResult deepLinkResult, long j) {
        this.valueOf.put("status", deepLinkResult.getStatus().toString());
        this.valueOf.put("timeout_value", Long.valueOf(j));
        this.values.AFInAppEventType("ddl", new JSONObject(this.valueOf).toString());
    }

    private Map<String, Object> valueOf(String str) {
        Map<String, Object> mapEmptyMap = Collections.emptyMap();
        String strValues = this.values.values(str, (String) null);
        if (strValues == null) {
            return mapEmptyMap;
        }
        try {
            return k.AFInAppEventParameterName(new JSONObject(strValues));
        } catch (Exception e2) {
            AFLogger.afErrorLog("Error while parsing cached json data", e2, true);
            return mapEmptyMap;
        }
    }
}
