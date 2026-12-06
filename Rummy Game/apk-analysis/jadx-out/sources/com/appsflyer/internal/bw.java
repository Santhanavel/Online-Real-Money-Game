package com.appsflyer.internal;

import android.content.Context;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class bw extends bq<Map<String, Object>> {
    private static final int values = (int) TimeUnit.SECONDS.toMillis(2);
    private final Uri AFInAppEventParameterName;
    private final Context AFInAppEventType;
    private final Map<String, Object> AFKeystoreWrapper;
    private final List<String> valueOf;

    public bw(Context context, Map<String, Object> map, Uri uri, List<String> list) {
        super(bo.RESOLVE_ESP, new bo[]{bo.RC_CDN}, "ResolveEsp");
        this.AFInAppEventType = context;
        this.AFKeystoreWrapper = map;
        this.AFInAppEventParameterName = uri;
        this.valueOf = list;
    }

    private static Map<String, Object> valueOf(Uri uri) {
        HashMap map = new HashMap();
        try {
            StringBuilder sb = new StringBuilder("ESP deeplink resolving is started: ");
            sb.append(uri.toString());
            AFLogger.afDebugLog(sb.toString());
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(uri.toString()).openConnection()));
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setReadTimeout(values);
            httpURLConnection.setConnectTimeout(values);
            httpURLConnection.setRequestProperty("User-agent", "Dalvik/2.1.0 (Linux; U; Android 6.0.1; Nexus 5 Build/M4B30Z)");
            httpURLConnection.setRequestProperty("af-esp", "6.6.1");
            int responseCode = httpURLConnection.getResponseCode();
            map.put("status", Integer.valueOf(responseCode));
            if (300 <= responseCode && responseCode <= 305) {
                map.put("res", httpURLConnection.getHeaderField("Location"));
            }
            httpURLConnection.disconnect();
            AFLogger.afDebugLog("ESP deeplink resolving is finished");
        } catch (Throwable th) {
            map.put("error", th.getLocalizedMessage());
            AFLogger.afErrorLog(th.getMessage(), th);
        }
        return map;
    }

    @Override // com.appsflyer.internal.bq
    public final bj AFInAppEventParameterName() throws Exception {
        if (!AFInAppEventParameterName(this.AFInAppEventParameterName.toString())) {
            ab.AFKeystoreWrapper().AFInAppEventParameterName(this.AFInAppEventType, this.AFKeystoreWrapper, this.AFInAppEventParameterName);
            return bj.SUCCESS;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = this.AFInAppEventParameterName.toString();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        Integer num = null;
        String str = null;
        while (i < 5) {
            Map<String, Object> mapValueOf = valueOf(Uri.parse(string));
            String str2 = (String) mapValueOf.get("res");
            Integer num2 = (Integer) mapValueOf.get("status");
            String str3 = (String) mapValueOf.get("error");
            if (str2 == null || !AFInAppEventParameterName(str2)) {
                str = str3;
                string = str2;
                num = num2;
                break;
            }
            if (i < 4) {
                arrayList.add(str2);
            }
            i++;
            str = str3;
            string = str2;
            num = num2;
        }
        HashMap map = new HashMap();
        map.put("res", string != null ? string : "");
        map.put("status", Integer.valueOf(num != null ? num.intValue() : -1));
        if (str != null) {
            map.put("error", str);
        }
        if (!arrayList.isEmpty()) {
            map.put("redirects", arrayList);
        }
        map.put("latency", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        synchronized (this.AFKeystoreWrapper) {
            this.AFKeystoreWrapper.put("af_deeplink_r", map);
            this.AFKeystoreWrapper.put("af_deeplink", this.AFInAppEventParameterName.toString());
        }
        ab.AFKeystoreWrapper().AFInAppEventParameterName(this.AFInAppEventType, this.AFKeystoreWrapper, string != null ? Uri.parse(string) : this.AFInAppEventParameterName);
        return bj.SUCCESS;
    }

    private boolean AFInAppEventParameterName(String str) {
        if (str.contains("af_tranid=")) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Validate if link ");
        sb.append(str);
        sb.append(" belongs to ESP domains: ");
        sb.append(this.valueOf);
        AFLogger.afRDLog(sb.toString());
        try {
            return this.valueOf.contains(new URL(str).getHost());
        } catch (MalformedURLException unused) {
            return false;
        }
    }
}
