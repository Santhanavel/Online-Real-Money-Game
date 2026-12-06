package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import in.juspay.hypersdk.core.PaymentConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ae {
    private static String AFInAppEventType;
    private static String AFKeystoreWrapper;
    public final String AFInAppEventParameterName;
    private final boolean afDebugLog;
    public final String valueOf;
    public final cy values;

    public ae() {
    }

    public static void AFInAppEventParameterName(String str) {
        if (AFKeystoreWrapper == null) {
            values(ab.AFKeystoreWrapper().values().afRDLog().AFKeystoreWrapper);
        }
        String str2 = AFKeystoreWrapper;
        if (str2 != null) {
            AFLogger.afInfoLog(str.replace(str2, AFInAppEventType));
        }
    }

    static void values(String str) {
        AFKeystoreWrapper = str;
        if (str == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (i == 0 || i == str.length() - 1) {
                sb.append(str.charAt(i));
            } else {
                sb.append("*");
            }
        }
        AFInAppEventType = sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ae.class != obj.getClass()) {
            return false;
        }
        ae aeVar = (ae) obj;
        if (this.afDebugLog == aeVar.afDebugLog && this.valueOf.equals(aeVar.valueOf)) {
            return this.AFInAppEventParameterName.equals(aeVar.AFInAppEventParameterName);
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.afDebugLog ? 1 : 0) * 31) + this.valueOf.hashCode()) * 31) + this.AFInAppEventParameterName.hashCode();
    }

    public ae(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Failed to parse remote configuration JSON: originalJson is null");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.valueOf = jSONObject.getString("ver");
            this.afDebugLog = jSONObject.optBoolean(PaymentConstants.TEST_MODE);
            this.AFInAppEventParameterName = str;
            this.values = this.valueOf.startsWith("default") ? cy.DEFAULT : cy.CUSTOM;
        } catch (JSONException unused) {
            throw new JSONException("Failed to parse remote configuration JSON");
        }
    }
}
