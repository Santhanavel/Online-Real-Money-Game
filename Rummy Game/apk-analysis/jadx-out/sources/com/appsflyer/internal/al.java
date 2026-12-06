package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class al {
    public String AFInAppEventParameterName;
    public final WeakReference<Context> AFKeystoreWrapper;

    public al() {
    }

    static JSONObject valueOf(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                boolean z = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
                if (!jSONObject2.optBoolean("monitor", false) || z) {
                    aj.values().AFKeystoreWrapper();
                    aj.values().AFInAppEventParameterName();
                } else {
                    aj.values().valueOf();
                }
                if (!jSONObject2.has("ol_id")) {
                    return jSONObject2;
                }
                String strOptString = jSONObject2.optString("ol_scheme", null);
                String strOptString2 = jSONObject2.optString("ol_domain", null);
                String strOptString3 = jSONObject2.optString("ol_ver", null);
                if (strOptString != null) {
                    AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_SCHEME, strOptString);
                }
                if (strOptString2 != null) {
                    AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_DOMAIN, strOptString2);
                }
                if (strOptString3 == null) {
                    return jSONObject2;
                }
                AppsFlyerProperties.getInstance().set("onelinkVersion", strOptString3);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                AFLogger.afErrorLog(th.getMessage(), th);
                aj.values().AFKeystoreWrapper();
                aj.values().AFInAppEventParameterName();
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public al(Context context) {
        this.AFKeystoreWrapper = new WeakReference<>(context);
    }
}
