package com.appsflyer.share;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.ab;
import com.appsflyer.internal.al;
import com.appsflyer.internal.az;
import com.appsflyer.internal.bs;
import com.appsflyer.internal.dj;
import io.sentry.protocol.App;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CrossPromotionHelper {
    private static String values = "https://%simpression.%s";

    private static LinkGenerator AFInAppEventParameterName(Context context, String str, String str2, Map<String, String> map, String str3) {
        LinkGenerator linkGenerator = new LinkGenerator("af_cross_promotion");
        linkGenerator.AFKeystoreWrapper = str3;
        linkGenerator.values = str;
        linkGenerator.addParameter("af_siteid", context.getPackageName());
        if (str2 != null) {
            linkGenerator.setCampaign(str2);
        }
        if (map != null) {
            linkGenerator.addParameters(map);
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (string != null) {
            linkGenerator.addParameter("advertising_id", string);
        }
        return linkGenerator;
    }

    public static void logAndOpenStore(Context context, String str, String str2) {
        logAndOpenStore(context, str, str2, null);
    }

    public static void logCrossPromoteImpression(Context context, String str, String str2) {
        logCrossPromoteImpression(context, str, str2, null);
    }

    public static void setUrl(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            String key = entry.getKey();
            byte b2 = -1;
            int iHashCode = key.hashCode();
            if (iHashCode != 96801) {
                if (iHashCode == 120623625 && key.equals("impression")) {
                    b2 = 1;
                }
            } else if (key.equals(App.TYPE)) {
                b2 = 0;
            }
            if (b2 == 0) {
                dj.AFInAppEventParameterName = value;
            } else if (b2 == 1) {
                values = value;
            }
        }
    }

    private static void valueOf(String str, Context context, al alVar) {
        ab abVarAFKeystoreWrapper = ab.AFKeystoreWrapper();
        abVarAFKeystoreWrapper.AFKeystoreWrapper(context);
        az azVarValues = abVarAFKeystoreWrapper.values();
        final bs bsVar = new bs(azVarValues, str, alVar);
        azVarValues.AFInAppEventType().execute(new Runnable() { // from class: com.appsflyer.share.CrossPromotionHelper.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    bsVar.call();
                } catch (Exception unused) {
                }
            }
        });
    }

    public static void logAndOpenStore(Context context, String str, String str2, Map<String, String> map) {
        LinkGenerator linkGeneratorAFInAppEventParameterName = AFInAppEventParameterName(context, str, str2, map, String.format(dj.AFInAppEventParameterName, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            AFLogger.afInfoLog("CustomerUserId not set, track And Open Store is disabled", true);
            return;
        }
        if (AppsFlyerLib.getInstance().isStopped()) {
            AFLogger.afInfoLog("SDK is stopped, track And Open Store is disabled", true);
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("af_campaign", str2);
        AppsFlyerLib.getInstance().logEvent(context, "af_cross_promotion", map);
        valueOf(linkGeneratorAFInAppEventParameterName.generateLink(), context, new al(context));
    }

    public static void logCrossPromoteImpression(Context context, String str, String str2, Map<String, String> map) {
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            AFLogger.afInfoLog("CustomerUserId not set, Promote Impression is disabled", true);
        } else if (AppsFlyerLib.getInstance().isStopped()) {
            AFLogger.afInfoLog("SDK is stopped, Promote Impression is disabled", true);
        } else {
            valueOf(AFInAppEventParameterName(context, str, str2, map, String.format(values, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName())).generateLink(), context, null);
        }
    }
}
