package com.appsflyer.internal;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import io.sentry.protocol.OperatingSystem;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ar extends co {
    private static String AFVersionDeclaration = "https://%sdlsdk.%s/v1.0/android/";
    public static long getLevel;
    private final CountDownLatch AppsFlyer2dXConversionCallback;
    private int onAppOpenAttribution;
    private final List<dc> onAppOpenAttributionNative;
    private final cd onAttributionFailureNative;
    private int onConversionDataFail;
    private final dg onConversionDataSuccess;
    private int onDeepLinkingNative;
    private final au onInstallConversionDataLoadedNative;
    private final cm onInstallConversionFailureNative;
    private boolean onResponseErrorNative;
    private final ExecutorService onResponseNative;

    /* JADX INFO: renamed from: com.appsflyer.internal.ar$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFInAppEventParameterName;

        static {
            int[] iArr = new int[dc.d.values().length];
            AFInAppEventParameterName = iArr;
            try {
                iArr[dc.d.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                AFInAppEventParameterName[dc.d.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public ar(Context context, az azVar) {
        super(null, AFVersionDeclaration, Boolean.FALSE, Boolean.TRUE, null, context);
        this.onAppOpenAttributionNative = new ArrayList();
        this.AppsFlyer2dXConversionCallback = new CountDownLatch(1);
        this.onInstallConversionFailureNative = azVar.afInfoLog();
        this.onInstallConversionDataLoadedNative = azVar.AFKeystoreWrapper();
        this.onAttributionFailureNative = azVar.afRDLog();
        this.onConversionDataSuccess = azVar.afDebugLog();
        this.onResponseNative = azVar.AFInAppEventType();
    }

    private boolean afErrorLog() {
        List list = (List) this.AFKeystoreWrapper.get("referrers");
        return (list != null ? list.size() : 0) < this.onAppOpenAttribution && !this.AFKeystoreWrapper.containsKey("referrers");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0145  */
    public void init() {
        HashMap map;
        String[] strArr;
        this.onDeepLinkingNative++;
        StringBuilder sb = new StringBuilder("[DDL] Preparing request ");
        sb.append(this.onDeepLinkingNative);
        AFLogger.afDebugLog(sb.toString());
        if (this.onDeepLinkingNative == 1) {
            ab abVarAFKeystoreWrapper = ab.AFKeystoreWrapper();
            this.AFKeystoreWrapper.put("is_first", Boolean.valueOf(this.onInstallConversionDataLoadedNative.AFInAppEventParameterName.AFInAppEventType("appsFlyerCount") == 0));
            Map<String, Object> map2 = this.AFKeystoreWrapper;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Locale.getDefault().getLanguage());
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(Locale.getDefault().getCountry());
            map2.put("lang", sb2.toString());
            this.AFKeystoreWrapper.put(OperatingSystem.TYPE, Build.VERSION.RELEASE);
            this.AFKeystoreWrapper.put("type", Build.MODEL);
            this.AFKeystoreWrapper.put("request_id", ag.values(new WeakReference(this.onInstallConversionDataLoadedNative.values.valueOf)));
            x xVar = abVarAFKeystoreWrapper.AFLogger;
            if (xVar != null && (strArr = xVar.AFInAppEventParameterName) != null) {
                this.AFKeystoreWrapper.put("sharing_filter", strArr);
            }
            Map<String, Object> mapValues = values(aa.AFInAppEventParameterName(this.onInstallConversionDataLoadedNative.values.valueOf, new HashMap()));
            Map<String, Object> mapValues2 = values(aa.values(this.onInstallConversionDataLoadedNative.values.valueOf));
            if (mapValues != null) {
                this.AFKeystoreWrapper.put("gaid", mapValues);
            }
            if (mapValues2 != null) {
                this.AFKeystoreWrapper.put("oaid", mapValues2);
            }
        }
        Map<String, Object> map3 = this.AFKeystoreWrapper;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        long jCurrentTimeMillis = System.currentTimeMillis();
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        map3.put(PaymentConstants.TIMESTAMP, simpleDateFormat.format(new Date(jCurrentTimeMillis)));
        this.AFKeystoreWrapper.put("request_count", Integer.valueOf(this.onDeepLinkingNative));
        ArrayList arrayList = new ArrayList();
        for (dc dcVar : this.onAppOpenAttributionNative) {
            if (dcVar.AFKeystoreWrapper == dc.d.FINISHED) {
                map = new HashMap();
                String str = (String) dcVar.AFInAppEventParameterName.get("referrer");
                if (str != null) {
                    map.put("source", (String) dcVar.AFInAppEventParameterName.get("source"));
                    map.put("value", str);
                } else {
                    map = null;
                }
            } else {
                map = null;
            }
            if (map != null) {
                arrayList.add(map);
            }
        }
        if (!arrayList.isEmpty()) {
            this.AFKeystoreWrapper.put("referrers", arrayList);
        }
        String str2 = this.onAttributionFailureNative.AFKeystoreWrapper;
        String packageName = this.onInstallConversionDataLoadedNative.values.valueOf.getPackageName();
        String strValues = this.onInstallConversionDataLoadedNative.values();
        String strConcat = (strValues == null || strValues.trim().isEmpty()) ? "" : Constants.ACCEPT_TIME_SEPARATOR_SERVER.concat(String.valueOf(strValues));
        Uri.Builder builderBuildUpon = Uri.parse(String.format(AFVersionDeclaration, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName())).buildUpon();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(packageName);
        sb3.append(strConcat);
        Uri.Builder builderAppendPath = builderBuildUpon.appendPath(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.AFKeystoreWrapper.get(PaymentConstants.TIMESTAMP));
        sb4.append(str2);
        AFKeystoreWrapper(builderAppendPath.appendQueryParameter("af_sig", ai.values(sb4.toString(), str2)).appendQueryParameter("sdk_version", ab.AFInAppEventType).build().toString());
    }

    static /* synthetic */ void valueOf(ar arVar) {
        ArrayList<dc> arrayList = new ArrayList();
        for (dc dcVar : arVar.onConversionDataSuccess.AFInAppEventParameterName()) {
            if (dcVar != null && dcVar.AFKeystoreWrapper != dc.d.NOT_STARTED) {
                arrayList.add(dcVar);
            }
        }
        arVar.onAppOpenAttribution = arrayList.size();
        for (final dc dcVar2 : arrayList) {
            int i = AnonymousClass2.AFInAppEventParameterName[dcVar2.AFKeystoreWrapper.ordinal()];
            if (i == 1) {
                StringBuilder sb = new StringBuilder("[DDL] ");
                sb.append(dcVar2.AFInAppEventParameterName.get("source"));
                sb.append(" referrer collected earlier");
                AFLogger.afDebugLog(sb.toString());
                arVar.AFInAppEventParameterName(dcVar2);
            } else if (i == 2) {
                dcVar2.addObserver(new Observer() { // from class: com.appsflyer.internal.ar.3
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        StringBuilder sb2 = new StringBuilder("[DDL] ");
                        sb2.append(dcVar2.AFInAppEventParameterName.get("source"));
                        sb2.append(" referrer collected via observer");
                        AFLogger.afDebugLog(sb2.toString());
                        ar.this.AFInAppEventParameterName((dc) observable);
                    }
                });
            }
        }
    }

    private Map<String, Object> values(final g gVar) {
        Boolean bool;
        boolean z = false;
        if (gVar != null && gVar.AFInAppEventType != null && ((bool = gVar.AFKeystoreWrapper) == null || !bool.booleanValue())) {
            z = true;
        }
        if (z) {
            return new HashMap<String, Object>() { // from class: com.appsflyer.internal.ar.1
                {
                    put("type", "unhashed");
                    put("value", gVar.AFInAppEventType);
                }
            };
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0071  */
    /* JADX WARN: Code duplicated, block: B:12:0x0074  */
    public final DeepLinkResult AFLogger() {
        DeepLinkResult.Error error;
        AFLogger.afDebugLog("[DDL] start");
        FutureTask futureTask = new FutureTask(new Callable<DeepLinkResult>() { // from class: com.appsflyer.internal.ar.5
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ DeepLinkResult call() throws Exception {
                Application application = ar.this.values;
                ar.valueOf(ar.this);
                ar.this.init();
                return ar.values(ar.this, application);
            }
        });
        this.onResponseNative.execute(futureTask);
        try {
            DeepLinkResult deepLinkResult = (DeepLinkResult) futureTask.get(getLevel, TimeUnit.MILLISECONDS);
            this.onInstallConversionFailureNative.valueOf(deepLinkResult, getLevel);
            ao.valueOf(deepLinkResult);
            return deepLinkResult;
        } catch (InterruptedException e2) {
            e = e2;
            AFLogger.afErrorLog("[DDL] Error occurred", e, true);
            if (e.getCause() instanceof IOException) {
                error = DeepLinkResult.Error.NETWORK;
            } else {
                error = DeepLinkResult.Error.UNEXPECTED;
            }
            DeepLinkResult deepLinkResult2 = new DeepLinkResult(null, error);
            this.onInstallConversionFailureNative.valueOf(deepLinkResult2, getLevel);
            ao.valueOf(deepLinkResult2);
            return deepLinkResult2;
        } catch (ExecutionException e3) {
            e = e3;
            AFLogger.afErrorLog("[DDL] Error occurred", e, true);
            if (e.getCause() instanceof IOException) {
                error = DeepLinkResult.Error.NETWORK;
            } else {
                error = DeepLinkResult.Error.UNEXPECTED;
            }
            DeepLinkResult deepLinkResult3 = new DeepLinkResult(null, error);
            this.onInstallConversionFailureNative.valueOf(deepLinkResult3, getLevel);
            ao.valueOf(deepLinkResult3);
            return deepLinkResult3;
        } catch (TimeoutException unused) {
            StringBuilder sb = new StringBuilder("[DDL] Timeout, didn't manage to find deferred deep link after ");
            sb.append(this.onDeepLinkingNative);
            sb.append(" attempt(s) within ");
            sb.append(getLevel);
            sb.append(" milliseconds");
            AFLogger.afDebugLog(sb.toString());
            DeepLinkResult deepLinkResult4 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
            this.onInstallConversionFailureNative.valueOf(deepLinkResult4, getLevel);
            ao.valueOf(deepLinkResult4);
            return deepLinkResult4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AFInAppEventParameterName(dc dcVar) {
        if (AFInAppEventType(dcVar)) {
            this.onAppOpenAttributionNative.add(dcVar);
            this.AppsFlyer2dXConversionCallback.countDown();
            StringBuilder sb = new StringBuilder("[DDL] Added non-organic ");
            sb.append(dcVar.getClass().getSimpleName());
            AFLogger.afDebugLog(sb.toString());
            return;
        }
        int i = this.onConversionDataFail + 1;
        this.onConversionDataFail = i;
        if (i == this.onAppOpenAttribution) {
            this.AppsFlyer2dXConversionCallback.countDown();
        }
    }

    private static boolean AFInAppEventType(dc dcVar) {
        Long l = (Long) dcVar.AFInAppEventParameterName.get("click_ts");
        return l != null && System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l.longValue()) < TimeUnit.DAYS.toMillis(1L);
    }

    static /* synthetic */ DeepLinkResult values(ar arVar, Context context) throws JSONException, InterruptedException, IOException {
        DeepLink deepLinkAFKeystoreWrapper;
        while (true) {
            cm cmVar = arVar.onInstallConversionFailureNative;
            int i = arVar.onDeepLinkingNative;
            if (i > 0 && i <= 2) {
                int i2 = i - 1;
                cmVar.afInfoLog[i2] = System.currentTimeMillis();
                if (i2 == 0) {
                    long j = cmVar.AFLogger;
                    if (j != 0) {
                        cmVar.valueOf.put("from_fg", Long.valueOf(cmVar.afInfoLog[i2] - j));
                        cmVar.values.AFInAppEventType("ddl", new JSONObject(cmVar.valueOf).toString());
                    } else {
                        AFLogger.afInfoLog("Metrics: fg ts is missing");
                    }
                }
            } else {
                AFLogger.afErrorLog(new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i))));
            }
            HttpURLConnection httpURLConnectionAFInAppEventParameterName = new ao(arVar).AFInAppEventParameterName();
            cm cmVar2 = arVar.onInstallConversionFailureNative;
            int i3 = arVar.onDeepLinkingNative;
            if (i3 > 0 && i3 <= 2) {
                int i4 = i3 - 1;
                cmVar2.afDebugLog[i4] = System.currentTimeMillis();
                long[] jArr = cmVar2.afInfoLog;
                if (jArr[i4] != 0) {
                    long[] jArr2 = cmVar2.afErrorLog;
                    jArr2[i4] = cmVar2.afDebugLog[i4] - jArr[i4];
                    cmVar2.valueOf.put("net", jArr2);
                    cmVar2.values.AFInAppEventType("ddl", new JSONObject(cmVar2.valueOf).toString());
                } else {
                    StringBuilder sb = new StringBuilder("Metrics: ddlStart[");
                    sb.append(i4);
                    sb.append("] ts is missing");
                    AFLogger.afInfoLog(sb.toString());
                }
            } else {
                AFLogger.afErrorLog(new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i3))));
            }
            if (httpURLConnectionAFInAppEventParameterName.getResponseCode() == 200) {
                JSONObject jSONObject = new JSONObject(ab.AFInAppEventParameterName(httpURLConnectionAFInAppEventParameterName));
                arVar.onResponseErrorNative = jSONObject.optBoolean("is_second_ping", true);
                if (jSONObject.optBoolean("found")) {
                    deepLinkAFKeystoreWrapper = DeepLink.AFKeystoreWrapper(jSONObject.optJSONObject("click_event"));
                    deepLinkAFKeystoreWrapper.AFInAppEventType.put("is_deferred", true);
                } else {
                    deepLinkAFKeystoreWrapper = null;
                }
                if (deepLinkAFKeystoreWrapper != null) {
                    return new DeepLinkResult(deepLinkAFKeystoreWrapper, null);
                }
                if (arVar.onDeepLinkingNative <= 1 && arVar.afErrorLog() && arVar.onResponseErrorNative) {
                    AFLogger.afDebugLog("[DDL] Waiting for referrers...");
                    arVar.AppsFlyer2dXConversionCallback.await();
                    cm cmVar3 = arVar.onInstallConversionFailureNative;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long[] jArr3 = cmVar3.afDebugLog;
                    if (jArr3[0] != 0) {
                        cmVar3.valueOf.put("rfr_wait", Long.valueOf(jCurrentTimeMillis - jArr3[0]));
                        cmVar3.values.AFInAppEventType("ddl", new JSONObject(cmVar3.valueOf).toString());
                    } else {
                        AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
                    }
                    if (arVar.onConversionDataFail == arVar.onAppOpenAttribution) {
                        return new DeepLinkResult(null, null);
                    }
                    arVar.init();
                } else {
                    return new DeepLinkResult(null, null);
                }
            } else {
                StringBuilder sb2 = new StringBuilder("[DDL] Error occurred. Server response code = ");
                sb2.append(httpURLConnectionAFInAppEventParameterName.getResponseCode());
                AFLogger.afDebugLog(sb2.toString());
                return new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
            }
        }
    }
}
