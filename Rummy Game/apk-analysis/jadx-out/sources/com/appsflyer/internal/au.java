package com.appsflyer.internal;

import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;

/* JADX INFO: loaded from: classes.dex */
public final class au {
    private static String valueOf = "178";
    public final bz AFInAppEventParameterName;
    private Bundle AFInAppEventType = null;
    public final ay values;

    public au(ay ayVar, bz bzVar) {
        this.values = ayVar;
        this.AFInAppEventParameterName = bzVar;
    }

    public static String AFKeystoreWrapper() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    public final String AFInAppEventType(String str) {
        Object obj;
        try {
            if (this.AFInAppEventType == null) {
                this.AFInAppEventType = ((PackageItemInfo) this.values.valueOf.getPackageManager().getApplicationInfo(this.values.valueOf.getPackageName(), 128)).metaData;
            }
            Bundle bundle = this.AFInAppEventType;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Could not load manifest metadata!");
            sb.append(th.getMessage());
            AFLogger.afErrorLog(sb.toString(), th);
            return null;
        }
    }

    public final String values() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = AFInAppEventType("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }

    public static String AFInAppEventType() {
        StringBuilder sb = new StringBuilder("version: 6.6.1 (build ");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
