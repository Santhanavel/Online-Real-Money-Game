package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ac implements Runnable {
    private static String AFKeystoreWrapper = "https://%ssdk-services.%s/validate-android-signature";
    private static String valueOf;
    private String AFInAppEventParameterName;
    private String AFInAppEventType;
    private String AFLogger;
    private Map<String, String> afDebugLog;
    private String afErrorLog;
    private String afInfoLog;
    private String afRDLog;
    private WeakReference<Context> values;

    static {
        StringBuilder sb = new StringBuilder("https://%svalidate.%s/api/v");
        sb.append(ab.AFInAppEventType);
        sb.append("/androidevent?buildnumber=6.6.1&app_id=");
        valueOf = sb.toString();
    }

    ac(Context context, String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        this.values = new WeakReference<>(context);
        this.AFInAppEventType = str;
        this.AFInAppEventParameterName = str2;
        this.AFLogger = str4;
        this.afInfoLog = str5;
        this.afErrorLog = str6;
        this.afDebugLog = map;
        this.afRDLog = str3;
    }

    private static void AFInAppEventType(boolean z, String str, String str2, String str3, String str4) {
        if (ab.values != null) {
            StringBuilder sb = new StringBuilder("Validate callback parameters: ");
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(" ");
            sb.append(str3);
            AFLogger.afDebugLog(sb.toString());
            if (z) {
                AFLogger.afDebugLog("Validate in app purchase success: ".concat(String.valueOf(str4)));
                ab.values.onValidateInApp();
                return;
            }
            AFLogger.afDebugLog("Validate in app purchase failed: ".concat(String.valueOf(str4)));
            AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = ab.values;
            if (str4 == null) {
                str4 = "Failed validating";
            }
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure(str4);
        }
    }

    @Deprecated
    private static HttpURLConnection AFKeystoreWrapper(cs csVar) {
        StringBuilder sb = new StringBuilder("Calling ");
        sb.append(csVar.init);
        AFLogger.afDebugLog(sb.toString());
        csVar.AFLogger$LogLevel = AppsFlyerLib.getInstance().isStopped();
        return new ao(csVar).AFInAppEventParameterName();
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.AFInAppEventType;
        if (str == null || str.length() == 0 || AppsFlyerLib.getInstance().isStopped()) {
            return;
        }
        HttpURLConnection httpURLConnection = null;
        try {
            final Context context = this.values.get();
            if (context == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put("public-key", this.AFInAppEventParameterName);
            map.put("sig-data", this.AFLogger);
            map.put(PaymentConstants.SIGNATURE, this.afRDLog);
            final HashMap map2 = new HashMap(map);
            new Thread(new Runnable() { // from class: com.appsflyer.internal.ac.5
                @Override // java.lang.Runnable
                public final void run() {
                    ac acVar = ac.this;
                    ac.AFKeystoreWrapper(acVar, map2, acVar.afDebugLog, context);
                }
            }).start();
            map.put("dev_key", this.AFInAppEventType);
            map.put(Constants.APP_ID, context.getPackageName());
            map.put("uid", AppsFlyerLib.getInstance().getAppsFlyerUID(context));
            String string = AppsFlyerProperties.getInstance().getString("advertiserId");
            if (string != null) {
                map.put("advertiserId", string);
            }
            String str2 = String.format(AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName());
            cz czVar = (cz) new cz().AFInAppEventType(map).AFKeystoreWrapper(str2);
            aj.values().AFInAppEventParameterName(str2, new JSONObject(map).toString());
            HttpURLConnection httpURLConnectionAFKeystoreWrapper = AFKeystoreWrapper(czVar);
            int responseCode = httpURLConnectionAFKeystoreWrapper != null ? httpURLConnectionAFKeystoreWrapper.getResponseCode() : -1;
            String strAFInAppEventParameterName = ab.AFInAppEventParameterName(httpURLConnectionAFKeystoreWrapper);
            aj.values().AFKeystoreWrapper(str2, responseCode, strAFInAppEventParameterName);
            JSONObject jSONObject = new JSONObject(strAFInAppEventParameterName);
            jSONObject.put("code", responseCode);
            if (responseCode == 200) {
                StringBuilder sb = new StringBuilder("Validate response 200 ok: ");
                sb.append(jSONObject.toString());
                AFLogger.afInfoLog(sb.toString());
                AFInAppEventType(jSONObject.optBoolean("result"), this.AFLogger, this.afInfoLog, this.afErrorLog, jSONObject.toString());
            } else {
                AFLogger.afInfoLog("Failed Validate request");
                AFInAppEventType(false, this.AFLogger, this.afInfoLog, this.afErrorLog, jSONObject.toString());
            }
            if (httpURLConnectionAFKeystoreWrapper != null) {
                httpURLConnectionAFKeystoreWrapper.disconnect();
            }
        } catch (Throwable th) {
            try {
                if (ab.values != null) {
                    AFLogger.afErrorLog("Failed Validate request + ex", th);
                    AFInAppEventType(false, this.AFLogger, this.afInfoLog, this.afErrorLog, th.getMessage());
                }
                AFLogger.afErrorLog(th.getMessage(), th);
            } finally {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
            }
        }
    }

    static /* synthetic */ void AFKeystoreWrapper(ac acVar, Map map, Map map2, Context context) {
        u.values(context).AFKeystoreWrapper();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(valueOf, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        sb.append(context.getPackageName());
        String string = sb.toString();
        String string2 = ab.values(context).getString("referrer", "");
        h cxVar = new cx(context);
        cxVar.afDebugLog = acVar.AFInAppEventType;
        cxVar.AFLogger = string2;
        ab abVarAFKeystoreWrapper = ab.AFKeystoreWrapper();
        Map<String, Object> mapAFInAppEventType = abVarAFKeystoreWrapper.AFInAppEventType(cxVar);
        mapAFInAppEventType.put("price", acVar.afInfoLog);
        mapAFInAppEventType.put("currency", acVar.afErrorLog);
        mapAFInAppEventType.put("receipt_data", map);
        if (map2 != null) {
            mapAFInAppEventType.put("extra_prms", map2);
        }
        mapAFInAppEventType.putAll(abVarAFKeystoreWrapper.values().afRDLog().AFInAppEventType());
        cx cxVar2 = (cx) cxVar.AFInAppEventType(mapAFInAppEventType).AFKeystoreWrapper(string);
        aj.values().AFInAppEventParameterName(string, new JSONObject(mapAFInAppEventType).toString());
        HttpURLConnection httpURLConnectionAFKeystoreWrapper = null;
        try {
            httpURLConnectionAFKeystoreWrapper = AFKeystoreWrapper(cxVar2);
            int responseCode = httpURLConnectionAFKeystoreWrapper != null ? httpURLConnectionAFKeystoreWrapper.getResponseCode() : -1;
            String strAFInAppEventParameterName = ab.AFInAppEventParameterName(httpURLConnectionAFKeystoreWrapper);
            aj.values().AFKeystoreWrapper(string, responseCode, strAFInAppEventParameterName);
            StringBuilder sb2 = new StringBuilder("Validate-WH response - ");
            sb2.append(responseCode);
            sb2.append(": ");
            sb2.append(new JSONObject(strAFInAppEventParameterName));
            AFLogger.afInfoLog(sb2.toString());
            if (httpURLConnectionAFKeystoreWrapper != null) {
                httpURLConnectionAFKeystoreWrapper.disconnect();
            }
        } catch (Throwable th) {
            try {
                AFLogger.afErrorLog(th.getMessage(), th);
            } finally {
                if (httpURLConnectionAFKeystoreWrapper != null) {
                    httpURLConnectionAFKeystoreWrapper.disconnect();
                }
            }
        }
    }
}
