package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class cb {
    public static final Charset AFInAppEventParameterName = Charset.forName("UTF-8");
    public ae AFInAppEventType = AFKeystoreWrapper();
    public long AFKeystoreWrapper;
    public final bz valueOf;
    public long values;

    public cb(bz bzVar) {
        this.valueOf = bzVar;
        this.values = bzVar.values("af_rc_timestamp");
        this.AFKeystoreWrapper = bzVar.values("af_rc_max_age");
    }

    private ae AFKeystoreWrapper() {
        String strValues = this.valueOf.values("af_remote_config", (String) null);
        if (strValues == null) {
            AFLogger.afDebugLog("CFG: No configuration found in cache");
            return null;
        }
        try {
            return new ae(new String(Base64.decode(strValues, 2), AFInAppEventParameterName));
        } catch (Exception e2) {
            AFLogger.afErrorLog("CFG: Error reading malformed configuration from cache, requires fetching from remote again", e2, true);
            return null;
        }
    }
}
