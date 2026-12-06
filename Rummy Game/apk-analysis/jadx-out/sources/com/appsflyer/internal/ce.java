package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ce {
    private static final long AFInAppEventType = TimeUnit.HOURS.toSeconds(24);
    private final au AFInAppEventParameterName;
    private final cb valueOf;

    public ce(au auVar, cb cbVar) {
        this.AFInAppEventParameterName = auVar;
        this.valueOf = cbVar;
    }

    public final boolean AFInAppEventParameterName() {
        return Boolean.parseBoolean(this.AFInAppEventParameterName.AFInAppEventType("com.appsflyer.rc.sandbox"));
    }

    public final boolean AFInAppEventType() {
        if (this.valueOf.AFInAppEventType == null) {
            AFLogger.afInfoLog("CFG: active config is missing - fetching from CDN");
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        cb cbVar = this.valueOf;
        return jCurrentTimeMillis - cbVar.values > TimeUnit.SECONDS.toMillis(cbVar.AFKeystoreWrapper);
    }

    public final long valueOf() {
        String strAFInAppEventType = this.AFInAppEventParameterName.AFInAppEventType("com.appsflyer.rc.cache.max-age-fallback");
        if (strAFInAppEventType == null) {
            return AFInAppEventType;
        }
        try {
            return Long.parseLong(strAFInAppEventType);
        } catch (NumberFormatException e2) {
            StringBuilder sb = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
            sb.append(e2.getMessage());
            AFLogger.afErrorLog(sb.toString(), e2);
            return AFInAppEventType;
        }
    }
}
