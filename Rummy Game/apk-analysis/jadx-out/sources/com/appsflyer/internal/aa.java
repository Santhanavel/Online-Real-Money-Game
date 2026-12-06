package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.oaid.OaidClient;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aa {
    static String AFInAppEventParameterName;
    static Boolean values;
    public final String AFInAppEventType;
    public final String AFKeystoreWrapper;
    private final boolean AFLogger;
    public int afDebugLog;
    public boolean afErrorLog;
    private final byte[] afInfoLog;
    public boolean afRDLog;
    private boolean getLevel;
    public final Map<String, String> valueOf;

    public aa() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:13:0x003a, B:15:0x0040), top: B:57:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #1 {all -> 0x00a6, blocks: (B:28:0x008a, B:30:0x009a, B:32:0x00a0), top: B:55:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:55:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static g AFInAppEventParameterName(Context context, Map<String, Object> map) {
        String string;
        Throwable th;
        Boolean boolValueOf;
        boolean z;
        Boolean boolValueOf2;
        boolean z2;
        if (!afRDLog()) {
            return null;
        }
        AFLogger.afInfoLog("Trying to fetch GAID..");
        StringBuilder sb = new StringBuilder();
        int i = -1;
        try {
            i = com.google.android.gms.common.e.r().i(context);
        } catch (Throwable unused) {
        }
        try {
            Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
            AdvertisingIdClient.a advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            if (advertisingIdInfo == null) {
                sb.append("gpsAdInfo-null |");
                throw new IllegalStateException("GpsAdIndo is null");
            }
            string = advertisingIdInfo.a();
            try {
                boolValueOf2 = Boolean.valueOf(advertisingIdInfo.b());
                if (string != null) {
                    try {
                        if (string.length() == 0) {
                            sb.append("emptyOrNull |");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        boolValueOf = boolValueOf2;
                        z = true;
                        AFLogger.afErrorLog(th.getMessage(), th);
                        sb.append(th.getClass().getSimpleName());
                        sb.append(" |");
                        AFLogger.afInfoLog("WARNING: Google Play Services is missing.");
                        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.ENABLE_GPS_FALLBACK, true)) {
                            try {
                                z.b bVarAFInAppEventParameterName = z.AFInAppEventParameterName(context);
                                string = bVarAFInAppEventParameterName.AFInAppEventParameterName;
                                boolValueOf = Boolean.valueOf(bVarAFInAppEventParameterName.AFInAppEventParameterName());
                                if (string != null || string.length() == 0) {
                                    sb.append("emptyOrNull (bypass) |");
                                }
                            } catch (Throwable th3) {
                                AFLogger.afErrorLog(th3.getMessage(), th3);
                                sb.append(th3.getClass().getSimpleName());
                                sb.append(" |");
                                string = AppsFlyerProperties.getInstance().getString("advertiserId");
                                Boolean boolValueOf3 = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
                                if (th3.getLocalizedMessage() != null) {
                                    AFLogger.afInfoLog(th3.getLocalizedMessage());
                                } else {
                                    AFLogger.afInfoLog(th3.toString());
                                }
                                boolean z3 = z;
                                boolValueOf2 = boolValueOf3;
                                z2 = z3;
                            }
                        }
                        z2 = z;
                        boolValueOf2 = boolValueOf;
                    }
                } else {
                    sb.append("emptyOrNull |");
                }
                z2 = true;
            } catch (Throwable th4) {
                th = th4;
                boolValueOf = null;
                z = false;
                AFLogger.afErrorLog(th.getMessage(), th);
                sb.append(th.getClass().getSimpleName());
                sb.append(" |");
                AFLogger.afInfoLog("WARNING: Google Play Services is missing.");
                if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.ENABLE_GPS_FALLBACK, true)) {
                    z.b bVarAFInAppEventParameterName2 = z.AFInAppEventParameterName(context);
                    string = bVarAFInAppEventParameterName2.AFInAppEventParameterName;
                    boolValueOf = Boolean.valueOf(bVarAFInAppEventParameterName2.AFInAppEventParameterName());
                    if (string != null) {
                        sb.append("emptyOrNull (bypass) |");
                    } else {
                        sb.append("emptyOrNull (bypass) |");
                    }
                }
                z2 = z;
                boolValueOf2 = boolValueOf;
                if (context.getClass().getName().equals("android.app.ReceiverRestrictedContext")) {
                    string = AppsFlyerProperties.getInstance().getString("advertiserId");
                    boolValueOf2 = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
                    sb.append("context = android.app.ReceiverRestrictedContext |");
                }
                if (sb.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i);
                    sb2.append(": ");
                    sb2.append((Object) sb);
                    map.put("gaidError", sb2.toString());
                }
                if (string != null) {
                    map.put("advertiserId", string);
                    map.put("advertiserIdEnabled", String.valueOf(!boolValueOf2.booleanValue()));
                    AppsFlyerProperties.getInstance().set("advertiserId", string);
                    AppsFlyerProperties.getInstance().set("advertiserIdEnabled", String.valueOf(!boolValueOf2.booleanValue()));
                    map.put("isGaidWithGps", String.valueOf(z2));
                }
                return new g(string, boolValueOf2);
            }
            if (context.getClass().getName().equals("android.app.ReceiverRestrictedContext")) {
                string = AppsFlyerProperties.getInstance().getString("advertiserId");
                boolValueOf2 = Boolean.valueOf(!Boolean.parseBoolean(AppsFlyerProperties.getInstance().getString("advertiserIdEnabled")));
                sb.append("context = android.app.ReceiverRestrictedContext |");
            }
            if (sb.length() > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i);
                sb3.append(": ");
                sb3.append((Object) sb);
                map.put("gaidError", sb3.toString());
            }
            if (string != null && boolValueOf2 != null) {
                map.put("advertiserId", string);
                map.put("advertiserIdEnabled", String.valueOf(!boolValueOf2.booleanValue()));
                AppsFlyerProperties.getInstance().set("advertiserId", string);
                AppsFlyerProperties.getInstance().set("advertiserIdEnabled", String.valueOf(!boolValueOf2.booleanValue()));
                map.put("isGaidWithGps", String.valueOf(z2));
            }
            return new g(string, boolValueOf2);
        } catch (Throwable th5) {
            string = null;
            th = th5;
            boolValueOf = null;
        }
    }

    public static g AFKeystoreWrapper(ContentResolver contentResolver) {
        String string;
        if (!afRDLog() || contentResolver == null || AppsFlyerProperties.getInstance().getString("amazon_aid") != null || !"Amazon".equals(Build.MANUFACTURER)) {
            return null;
        }
        int i = Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 2);
        if (i == 0) {
            return new g(Settings.Secure.getString(contentResolver, "advertising_id"), Boolean.FALSE);
        }
        if (i == 2) {
            return null;
        }
        try {
            string = Settings.Secure.getString(contentResolver, "advertising_id");
        } catch (Throwable th) {
            AFLogger.afErrorLog("Couldn't fetch Amazon Advertising ID (Ad-Tracking is limited!)", th);
            string = "";
        }
        return new g(string, Boolean.TRUE);
    }

    private static boolean afRDLog() {
        Boolean bool = values;
        return bool == null || bool.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060 A[RETURN] */
    public static g values(Context context) {
        String str;
        Boolean lat;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        boolean z = AFInAppEventParameterName != null;
        if (!z) {
            Boolean bool = values;
            if ((bool == null || !bool.booleanValue()) && !(values == null && appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_OAID, true))) {
                str = null;
                lat = null;
            } else {
                try {
                    OaidClient oaidClient = new OaidClient(context);
                    oaidClient.setLogging(appsFlyerProperties.isEnableLog());
                    OaidClient.Info infoFetch = oaidClient.fetch();
                    if (infoFetch != null) {
                        String id = infoFetch.getId();
                        try {
                            lat = infoFetch.getLat();
                            str = id;
                        } catch (Throwable unused) {
                            str = id;
                            AFLogger.afDebugLog("No OAID library");
                            lat = null;
                        }
                    } else {
                        str = null;
                        lat = null;
                    }
                } catch (Throwable unused2) {
                    str = null;
                }
            }
            if (str != null) {
                return null;
            }
            g gVar = new g(str, lat);
            gVar.AFInAppEventParameterName = Boolean.valueOf(z);
            return gVar;
        }
        str = AFInAppEventParameterName;
        lat = null;
        if (str != null) {
            return null;
        }
        g gVar2 = new g(str, lat);
        gVar2.AFInAppEventParameterName = Boolean.valueOf(z);
        return gVar2;
    }

    public final boolean AFInAppEventType() {
        return this.AFLogger;
    }

    public final boolean valueOf() {
        return this.afErrorLog;
    }

    public aa(String str, byte[] bArr, String str2, Map<String, String> map, boolean z) {
        this.getLevel = true;
        this.afErrorLog = false;
        this.afRDLog = true;
        this.afDebugLog = -1;
        this.AFKeystoreWrapper = str;
        this.afInfoLog = bArr;
        this.AFInAppEventType = str2;
        this.valueOf = map;
        this.AFLogger = false;
    }

    public final boolean AFKeystoreWrapper() {
        return this.afRDLog;
    }

    public aa(String str, String str2) {
        this(str, null, str2, new HashMap(), false);
    }

    public final byte[] values() {
        return this.afInfoLog;
    }

    public final boolean AFInAppEventParameterName() {
        return this.getLevel;
    }
}
