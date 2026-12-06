package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    static volatile boolean AFInAppEventType;
    public static Intent AFKeystoreWrapper;
    private static i AFLogger;
    public static String[] valueOf;
    static final List<String> values = new ArrayList();
    public DeepLinkListener AFInAppEventParameterName;
    public List<List<String>> afDebugLog = new ArrayList();
    public Map<String, String> afInfoLog;
    public String afRDLog;

    public static i AFInAppEventParameterName() {
        if (AFLogger == null) {
            AFLogger = new i();
        }
        return AFLogger;
    }

    static Uri AFInAppEventType(Intent intent) {
        if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) {
            return null;
        }
        return intent.getData();
    }

    final void AFKeystoreWrapper(Map<String, Object> map, Intent intent, Context context) {
        ab.AFKeystoreWrapper().AFKeystoreWrapper(context);
        az azVarValues = ab.AFKeystoreWrapper().values();
        bz bzVarValues = azVarValues.values();
        if (!AFKeystoreWrapper(intent, context, map) && this.AFInAppEventParameterName != null && azVarValues.AFKeystoreWrapper().AFInAppEventParameterName.AFInAppEventType("appsFlyerCount") == 0 && !bzVarValues.AFKeystoreWrapper("ddl_sent")) {
            new ar(context, azVarValues).AFLogger();
        }
        bzVarValues.AFInAppEventParameterName("ddl_sent", true);
    }

    final void AFInAppEventParameterName(Context context, Map<String, Object> map, Uri uri) {
        final bw bwVar = new bw(context, map, uri, values);
        ab.AFKeystoreWrapper().AFKeystoreWrapper(context);
        AFInAppEventType = true;
        if (m.values == null) {
            m.values = new m();
        }
        m mVar = m.values;
        if (mVar.AFInAppEventParameterName == null) {
            mVar.AFInAppEventParameterName = Executors.newSingleThreadScheduledExecutor(mVar.AFKeystoreWrapper);
        }
        mVar.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.i.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    bwVar.call();
                } catch (Exception unused) {
                }
                i.AFInAppEventType = false;
            }
        });
        AFKeystoreWrapper = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    private boolean AFKeystoreWrapper(Intent intent, Context context, Map<String, Object> map) {
        String string;
        Uri uriAFInAppEventParameterName;
        Uri uri = null;
        Uri data = (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) ? null : intent.getData();
        Intent intent2 = AFKeystoreWrapper;
        Uri data2 = (intent2 == null || !"android.intent.action.VIEW".equals(intent2.getAction())) ? null : intent2.getData();
        if (intent == null) {
            AFLogger.afDebugLog("Could not extract deeplink from null intent");
        } else {
            Bundle extras = intent.getExtras();
            List<List<String>> list = this.afDebugLog;
            if (list != null && !list.isEmpty() && extras != null) {
                for (List<String> list2 : this.afDebugLog) {
                    if (list2 == null) {
                        uriAFInAppEventParameterName = null;
                    } else {
                        Iterator<String> it = list2.iterator();
                        if (it.hasNext() && (string = extras.getString(it.next())) != null) {
                            uriAFInAppEventParameterName = AFInAppEventParameterName(string, it);
                        } else {
                            uriAFInAppEventParameterName = null;
                        }
                    }
                    if (uriAFInAppEventParameterName != null) {
                        StringBuilder sb = new StringBuilder("Found deeplink in push payload at ");
                        sb.append(list2.toString());
                        AFLogger.afDebugLog(sb.toString());
                        ab.AFInAppEventType(map).put("payloadKey", this.afDebugLog);
                        uri = uriAFInAppEventParameterName;
                        break;
                    }
                }
            }
        }
        if (data != null) {
            if (!intent.hasExtra("af_consumed")) {
                intent.putExtra("af_consumed", System.currentTimeMillis());
                AFInAppEventParameterName(context, map, data);
                return true;
            }
            StringBuilder sb2 = new StringBuilder("skipping re-use of previously consumed deep link: ");
            sb2.append(data.toString());
            sb2.append(" w/af_consumed");
            AFLogger.afInfoLog(sb2.toString());
            return false;
        }
        if (data2 != null) {
            if (!AFKeystoreWrapper.hasExtra("af_consumed")) {
                AFKeystoreWrapper.putExtra("af_consumed", System.currentTimeMillis());
                AFInAppEventParameterName(context, map, data2);
                return true;
            }
            StringBuilder sb3 = new StringBuilder("skipping re-use of previously consumed trampoline deep link: ");
            sb3.append(data2.toString());
            sb3.append(" w/af_consumed");
            AFLogger.afInfoLog(sb3.toString());
            return false;
        }
        if (uri != null) {
            if (!intent.hasExtra("af_consumed")) {
                intent.putExtra("af_consumed", System.currentTimeMillis());
                AFInAppEventParameterName(context, map, uri);
                return true;
            }
            StringBuilder sb4 = new StringBuilder("skipping re-use of previously consumed deep link from push: ");
            sb4.append(uri.toString());
            sb4.append(" w/af_consumed");
            AFLogger.afInfoLog(sb4.toString());
            return false;
        }
        AFLogger.afDebugLog("No deep link detected");
        return false;
    }

    private Uri AFInAppEventParameterName(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri uri = Uri.parse(obj.toString());
                if (uri == null || uri.getScheme() == null || uri.getHost() == null) {
                    return null;
                }
                return uri;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException unused) {
                return null;
            }
        }
        return null;
    }
}
