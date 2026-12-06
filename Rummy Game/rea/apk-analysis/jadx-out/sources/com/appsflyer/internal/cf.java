package com.appsflyer.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.FirebaseMessagingServiceListener;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class cf extends co {
    private static String AFVersionDeclaration = null;
    private static int AppsFlyer2dXConversionCallback = 0;
    private static int onAppOpenAttributionNative = 1;
    private static int[] onInstallConversionFailureNative;
    private final SharedPreferences getLevel;
    private final bz onInstallConversionDataLoadedNative;

    static {
        AFLogger();
        StringBuilder sb = new StringBuilder("https://%sregister.%s/api/v");
        sb.append(ab.AFKeystoreWrapper);
        AFVersionDeclaration = sb.toString();
        int i = AppsFlyer2dXConversionCallback + 95;
        onAppOpenAttributionNative = i % 128;
        if (!(i % 2 != 0)) {
            int i2 = 86 / 0;
        }
    }

    public cf(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(AFVersionDeclaration, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        sb.append(context.getPackageName());
        super(null, sb.toString(), null, null, null, context);
        this.getLevel = ab.values(context);
        this.onInstallConversionDataLoadedNative = ab.AFKeystoreWrapper().AFInAppEventType(context);
    }

    private void AFInAppEventParameterName(CreateOneLinkHttpTask createOneLinkHttpTask) {
        int i = onAppOpenAttributionNative + 101;
        AppsFlyer2dXConversionCallback = i % 128;
        int i2 = i % 2;
        this.getLevel.edit().putString("afUninstallToken", createOneLinkHttpTask.AFInAppEventType).putLong("afUninstallToken_received_time", createOneLinkHttpTask.AFInAppEventParameterName).putBoolean("afUninstallToken_queued", createOneLinkHttpTask.AFKeystoreWrapper()).apply();
        int i3 = onAppOpenAttributionNative + 5;
        AppsFlyer2dXConversionCallback = i3 % 128;
        int i4 = i3 % 2;
    }

    static /* synthetic */ void AFKeystoreWrapper(cf cfVar) {
        int i = onAppOpenAttributionNative + 39;
        AppsFlyer2dXConversionCallback = i % 128;
        boolean z = i % 2 != 0;
        cfVar.AFLogger$LogLevel();
        if (!z) {
            return;
        }
        int i2 = 42 / 0;
    }

    static void AFLogger() {
        onInstallConversionFailureNative = new int[]{-795718386, -1787045375, -584916223, 1684983466, -260988174, -103608714, -2120388244, 1864576948, 1994854921, 571824504, 864043765, 791836994, -1022731191, 1986576270, 904010942, -868466276, 1699290978, 460153853};
    }

    private void AFLogger$LogLevel() {
        int i = AppsFlyer2dXConversionCallback + 71;
        onAppOpenAttributionNative = i % 128;
        if (i % 2 != 0) {
            this.onInstallConversionDataLoadedNative.AFInAppEventParameterName("sentRegisterRequestToAF", true);
        } else {
            this.onInstallConversionDataLoadedNative.AFInAppEventParameterName("sentRegisterRequestToAF", false);
        }
        AFLogger.afDebugLog("Successfully registered for Uninstall Tracking");
        int i2 = AppsFlyer2dXConversionCallback + 61;
        onAppOpenAttributionNative = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d A[PHI: r1
  0x007d: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v6 java.lang.String) binds: [B:26:0x007b, B:21:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    private CreateOneLinkHttpTask afWarnLog() {
        String string;
        String[] strArrSplit;
        String string2 = this.getLevel.getString("afUninstallToken", null);
        long j = this.getLevel.getLong("afUninstallToken_received_time", 0L);
        boolean z = this.getLevel.getBoolean("afUninstallToken_queued", false);
        this.onInstallConversionDataLoadedNative.AFInAppEventParameterName("afUninstallToken_queued", false);
        if ((string2 == null ? 'J' : 'a') == 'J') {
            String string3 = AppsFlyerProperties.getInstance().getString("afUninstallToken");
            if ((string3 != null ? (char) 2 : (char) 15) != 15) {
                int i = AppsFlyer2dXConversionCallback + 59;
                onAppOpenAttributionNative = i % 128;
                int i2 = i % 2;
                String[] strArrSplit2 = string3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                string2 = strArrSplit2[strArrSplit2.length - 1];
            }
        }
        if (j == 0) {
            int i3 = AppsFlyer2dXConversionCallback + 67;
            onAppOpenAttributionNative = i3 % 128;
            if (i3 % 2 == 0) {
                string = AppsFlyerProperties.getInstance().getString("afUninstallToken");
                int i4 = 35 / 0;
                if (string != null) {
                    strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length >= 2) {
                        int i5 = onAppOpenAttributionNative + 29;
                        AppsFlyer2dXConversionCallback = i5 % 128;
                        int i6 = i5 % 2;
                        try {
                            j = Long.parseLong(strArrSplit[strArrSplit.length - 2]);
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            } else {
                string = AppsFlyerProperties.getInstance().getString("afUninstallToken");
                if (string != null) {
                    strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length >= 2) {
                        int i7 = onAppOpenAttributionNative + 29;
                        AppsFlyer2dXConversionCallback = i7 % 128;
                        int i8 = i7 % 2;
                        j = Long.parseLong(strArrSplit[strArrSplit.length - 2]);
                    }
                }
            }
        }
        if (string2 != null) {
            return new CreateOneLinkHttpTask(string2, j, z);
        }
        return null;
    }

    public static boolean valueOf(Context context) {
        if (AppsFlyerLib.getInstance().isStopped()) {
            int i = onAppOpenAttributionNative + 5;
            AppsFlyer2dXConversionCallback = i % 128;
            int i2 = i % 2;
            return false;
        }
        try {
            Class.forName("com.google.firebase.messaging.FirebaseMessagingService");
            if (!(!ad.values(context, new Intent("com.google.firebase.MESSAGING_EVENT", null, context, FirebaseMessagingServiceListener.class)))) {
                int i3 = onAppOpenAttributionNative + 39;
                AppsFlyer2dXConversionCallback = i3 % 128;
                int i4 = i3 % 2;
                return true;
            }
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            AFLogger.afErrorLog("An error occurred while trying to verify manifest declarations: ", th);
        }
        return false;
    }

    public final void AFInAppEventType(String str) {
        if (str != null) {
            AFLogger.afInfoLog("[register] Firebase Refreshed Token = ".concat(String.valueOf(str)));
            CreateOneLinkHttpTask createOneLinkHttpTaskAfWarnLog = afWarnLog();
            if (createOneLinkHttpTaskAfWarnLog == null || !str.equals(createOneLinkHttpTaskAfWarnLog.AFInAppEventType)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                boolean z2 = createOneLinkHttpTaskAfWarnLog == null || jCurrentTimeMillis - createOneLinkHttpTaskAfWarnLog.AFInAppEventParameterName > TimeUnit.SECONDS.toMillis(2L);
                if (ab.AFKeystoreWrapper(this.getLevel) && z2) {
                    z = true;
                }
                AFInAppEventParameterName(new CreateOneLinkHttpTask(str, jCurrentTimeMillis, !z));
                if (z) {
                    valueOf(str);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0027 A[PHI: r0
  0x0027: PHI (r0v4 com.appsflyer.CreateOneLinkHttpTask) = (r0v3 com.appsflyer.CreateOneLinkHttpTask), (r0v12 com.appsflyer.CreateOneLinkHttpTask) binds: [B:16:0x0024, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0032  */
    /* JADX WARN: Code duplicated, block: B:24:0x0036  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void afErrorLog() {
        CreateOneLinkHttpTask createOneLinkHttpTaskAfWarnLog;
        char c;
        int i;
        int i2 = onAppOpenAttributionNative + 107;
        AppsFlyer2dXConversionCallback = i2 % 128;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        if (i2 % 2 != 0) {
            createOneLinkHttpTaskAfWarnLog = afWarnLog();
            int length = (objArr2 == true ? 1 : 0).length;
            if (createOneLinkHttpTaskAfWarnLog != null) {
                if (createOneLinkHttpTaskAfWarnLog.AFKeystoreWrapper()) {
                    c = '\"';
                } else {
                    c = 5;
                }
                if (c == '\"') {
                    i = onAppOpenAttributionNative + 67;
                    AppsFlyer2dXConversionCallback = i % 128;
                    if (i % 2 != 0) {
                        String str = createOneLinkHttpTaskAfWarnLog.AFInAppEventType;
                        AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        valueOf(str);
                        int length2 = objArr.length;
                    } else {
                        String str2 = createOneLinkHttpTaskAfWarnLog.AFInAppEventType;
                        AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str2)));
                        valueOf(str2);
                    }
                }
            }
        } else {
            createOneLinkHttpTaskAfWarnLog = afWarnLog();
            if (!(createOneLinkHttpTaskAfWarnLog == null)) {
                if (createOneLinkHttpTaskAfWarnLog.AFKeystoreWrapper()) {
                    c = '\"';
                } else {
                    c = 5;
                }
                if (c == '\"') {
                    i = onAppOpenAttributionNative + 67;
                    AppsFlyer2dXConversionCallback = i % 128;
                    if (i % 2 != 0) {
                        String str3 = createOneLinkHttpTaskAfWarnLog.AFInAppEventType;
                        AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str3)));
                        valueOf(str3);
                        int length3 = objArr.length;
                    } else {
                        String str4 = createOneLinkHttpTaskAfWarnLog.AFInAppEventType;
                        AFLogger.afDebugLog("Resending Uninstall token to AF servers: ".concat(String.valueOf(str4)));
                        valueOf(str4);
                    }
                }
            }
        }
        int i3 = AppsFlyer2dXConversionCallback + 105;
        onAppOpenAttributionNative = i3 % 128;
        int i4 = i3 % 2;
    }

    public static boolean valueOf(SharedPreferences sharedPreferences) {
        int i = onAppOpenAttributionNative + 65;
        AppsFlyer2dXConversionCallback = i % 128;
        int i2 = i % 2;
        boolean z = sharedPreferences.getBoolean("sentRegisterRequestToAF", false);
        int i3 = onAppOpenAttributionNative + 55;
        AppsFlyer2dXConversionCallback = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    private void valueOf(String str) {
        Application application = this.values;
        final ab abVarAFKeystoreWrapper = ab.AFKeystoreWrapper();
        if ((abVarAFKeystoreWrapper.valueOf() ? 'M' : (char) 24) != 'M') {
            String str2 = abVarAFKeystoreWrapper.values().afRDLog().AFKeystoreWrapper;
            if (str2 == null) {
                AFLogger.afWarnLog("[registerUninstall] AppsFlyer's SDK cannot send any event without providing DevKey.");
                return;
            }
            PackageManager packageManager = application.getPackageManager();
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(application.getPackageName(), 0);
                this.AFKeystoreWrapper.put(Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(packageInfo.versionCode));
                this.AFKeystoreWrapper.put("app_version_name", packageInfo.versionName);
                this.AFKeystoreWrapper.put("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
                this.AFKeystoreWrapper.put("installDate", ab.AFInAppEventType(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
            } catch (Throwable th) {
                AFLogger.afErrorLog("Exception while collecting application version info.", th);
            }
            ab.AFKeystoreWrapper(application, (Map<String, ? super String>) this.AFKeystoreWrapper);
            String strAFInAppEventParameterName = ab.AFInAppEventParameterName();
            if ((strAFInAppEventParameterName != null ? 'N' : (char) 21) == 'N') {
                this.AFKeystoreWrapper.put("appUserId", strAFInAppEventParameterName);
                int i = AppsFlyer2dXConversionCallback + 71;
                onAppOpenAttributionNative = i % 128;
                int i2 = i % 2;
            }
            try {
                this.AFKeystoreWrapper.put("model", Build.MODEL);
                this.AFKeystoreWrapper.put(AFInAppEventType(new int[]{-222263752, -312830286, 715810453, 1645688614}, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 6).intern(), Build.BRAND);
                int i3 = AppsFlyer2dXConversionCallback + 69;
                onAppOpenAttributionNative = i3 % 128;
                int i4 = i3 % 2;
            } catch (Throwable th2) {
                AFLogger.afErrorLog("Exception while collecting device brand and model.", th2);
            }
            if ((AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false) ? '`' : (char) 24) == '`') {
                this.AFKeystoreWrapper.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            }
            g gVarAFKeystoreWrapper = aa.AFKeystoreWrapper(application.getContentResolver());
            if (gVarAFKeystoreWrapper != null) {
                this.AFKeystoreWrapper.put("amazon_aid", gVarAFKeystoreWrapper.AFInAppEventType);
                this.AFKeystoreWrapper.put("amazon_aid_limit", String.valueOf(gVarAFKeystoreWrapper.AFKeystoreWrapper));
            }
            String string = AppsFlyerProperties.getInstance().getString("advertiserId");
            if ((string != null ? 'B' : '%') == 'B') {
                int i5 = AppsFlyer2dXConversionCallback + 71;
                onAppOpenAttributionNative = i5 % 128;
                int i6 = i5 % 2;
                this.AFKeystoreWrapper.put("advertiserId", string);
            }
            this.AFKeystoreWrapper.put("devkey", str2);
            this.AFKeystoreWrapper.put("uid", ag.values(new WeakReference(application)));
            this.AFKeystoreWrapper.put("af_gcm_token", str);
            this.AFKeystoreWrapper.put("launch_counter", Integer.toString(ab.values(this.getLevel, false)));
            this.AFKeystoreWrapper.put(PaymentConstants.Category.SDK, Integer.toString(Build.VERSION.SDK_INT));
            String strValueOf = abVarAFKeystoreWrapper.valueOf(application);
            if (strValueOf != null) {
                this.AFKeystoreWrapper.put(AppsFlyerProperties.CHANNEL, strValueOf);
            }
            new Thread(new Runnable() { // from class: com.appsflyer.internal.cf.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        cf cfVar = cf.this;
                        cfVar.AFLogger$LogLevel = abVarAFKeystoreWrapper.isStopped();
                        HttpURLConnection httpURLConnectionAFInAppEventParameterName = new ao(cfVar).AFInAppEventParameterName();
                        if (httpURLConnectionAFInAppEventParameterName != null) {
                            if (httpURLConnectionAFInAppEventParameterName.getResponseCode() == 200) {
                                cf.AFKeystoreWrapper(cf.this);
                            }
                            httpURLConnectionAFInAppEventParameterName.disconnect();
                        }
                    } catch (Throwable th3) {
                        AFLogger.afErrorLog(th3.getMessage(), th3);
                    }
                }
            }).start();
            return;
        }
        AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
        int i7 = onAppOpenAttributionNative + 15;
        AppsFlyer2dXConversionCallback = i7 % 128;
        int i8 = i7 % 2;
    }

    private static String AFInAppEventType(int[] iArr, int i) {
        String str;
        synchronized (dp.valueOf) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) onInstallConversionFailureNative.clone();
            dp.AFKeystoreWrapper = 0;
            while (dp.AFKeystoreWrapper < iArr.length) {
                cArr[0] = (char) (iArr[dp.AFKeystoreWrapper] >> 16);
                cArr[1] = (char) iArr[dp.AFKeystoreWrapper];
                cArr[2] = (char) (iArr[dp.AFKeystoreWrapper + 1] >> 16);
                cArr[3] = (char) iArr[dp.AFKeystoreWrapper + 1];
                dp.values = (cArr[0] << 16) + cArr[1];
                dp.AFInAppEventType = (cArr[2] << 16) + cArr[3];
                dp.valueOf(iArr2);
                for (int i2 = 0; i2 < 16; i2++) {
                    int i3 = dp.values ^ iArr2[i2];
                    dp.values = i3;
                    dp.AFInAppEventType = dp.valueOf(i3) ^ dp.AFInAppEventType;
                    int i4 = dp.values;
                    dp.values = dp.AFInAppEventType;
                    dp.AFInAppEventType = i4;
                }
                int i5 = dp.values;
                dp.values = dp.AFInAppEventType;
                dp.AFInAppEventType = i5;
                dp.AFInAppEventType = i5 ^ iArr2[16];
                dp.values ^= iArr2[17];
                int i6 = dp.AFInAppEventType;
                cArr[0] = (char) (dp.values >>> 16);
                cArr[1] = (char) dp.values;
                cArr[2] = (char) (dp.AFInAppEventType >>> 16);
                cArr[3] = (char) dp.AFInAppEventType;
                dp.valueOf(iArr2);
                cArr2[dp.AFKeystoreWrapper << 1] = cArr[0];
                cArr2[(dp.AFKeystoreWrapper << 1) + 1] = cArr[1];
                cArr2[(dp.AFKeystoreWrapper << 1) + 2] = cArr[2];
                cArr2[(dp.AFKeystoreWrapper << 1) + 3] = cArr[3];
                dp.AFKeystoreWrapper += 2;
            }
            str = new String(cArr2, 0, i);
        }
        return str;
    }
}
