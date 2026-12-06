package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;

/* JADX INFO: loaded from: classes.dex */
public final class bs extends bv<String> {
    private final String AFInAppEventParameterName;
    private final al values;

    public bs(az azVar, String str, al alVar) {
        super(bo.IMPRESSIONS, new bo[]{bo.RC_CDN}, azVar, str);
        this.AFInAppEventParameterName = str;
        this.values = alVar;
    }

    @Override // com.appsflyer.internal.bv, com.appsflyer.internal.bq
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        bl<String> blVarAfErrorLog = afErrorLog();
        if (blVarAfErrorLog != null) {
            int statusCode = blVarAfErrorLog.getStatusCode();
            if (statusCode == 200) {
                StringBuilder sb = new StringBuilder("Cross promotion impressions success: ");
                sb.append(this.AFInAppEventParameterName);
                AFLogger.afInfoLog(sb.toString(), false);
                return;
            }
            if (statusCode != 301 && statusCode != 302) {
                StringBuilder sb2 = new StringBuilder("call to ");
                sb2.append(this.AFInAppEventParameterName);
                sb2.append(" failed: ");
                sb2.append(statusCode);
                AFLogger.afInfoLog(sb2.toString());
                return;
            }
            StringBuilder sb3 = new StringBuilder("Cross promotion redirection success: ");
            sb3.append(this.AFInAppEventParameterName);
            AFLogger.afInfoLog(sb3.toString(), false);
            String strValues = blVarAfErrorLog.values("Location");
            al alVar = this.values;
            if (alVar == null || strValues == null) {
                return;
            }
            alVar.AFInAppEventParameterName = strValues;
            Context context = alVar.AFKeystoreWrapper.get();
            if (context != null) {
                try {
                    if (alVar.AFInAppEventParameterName != null) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(alVar.AFInAppEventParameterName)).setFlags(268435456));
                    }
                } catch (Exception e2) {
                    AFLogger.afErrorLog("Failed to open cross promotion url, does OS have browser installed?".concat(String.valueOf(e2)), e2);
                }
            }
        }
    }

    @Override // com.appsflyer.internal.bv
    protected final AppsFlyerRequestListener afRDLog() {
        return null;
    }

    @Override // com.appsflyer.internal.bv
    protected final bb<String> valueOf(String str) {
        return this.valueOf.valueOf(this.AFInAppEventParameterName);
    }
}
