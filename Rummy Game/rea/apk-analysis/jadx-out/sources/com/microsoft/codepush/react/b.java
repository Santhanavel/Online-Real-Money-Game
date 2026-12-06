package com.microsoft.codepush.react;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CodePushTelemetryManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private SharedPreferences a;

    public b(Context context) {
        this.a = context.getSharedPreferences("CodePush", 0);
    }

    private void a() {
        this.a.edit().remove("CODE_PUSH_RETRY_DEPLOYMENT_REPORT").commit();
    }

    private String c(String str) {
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return null;
    }

    private String d(ReadableMap readableMap) {
        String strL = f.l(readableMap, "deploymentKey");
        String strL2 = f.l(readableMap, "label");
        if (strL == null || strL2 == null) {
            return null;
        }
        return strL + Constants.COLON_SEPARATOR + strL2;
    }

    private String e() {
        return this.a.getString("CODE_PUSH_LAST_DEPLOYMENT_REPORT", null);
    }

    private String i(String str) {
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length > 1) {
            return strArrSplit[1];
        }
        return null;
    }

    private boolean j(String str) {
        return str != null && str.contains(Constants.COLON_SEPARATOR);
    }

    private void m(String str) {
        this.a.edit().putString("CODE_PUSH_LAST_DEPLOYMENT_REPORT", str).commit();
    }

    public WritableMap b(String str) {
        String strE = e();
        if (strE == null) {
            a();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("appVersion", str);
            return writableMapCreateMap;
        }
        if (strE.equals(str)) {
            return null;
        }
        a();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (j(strE)) {
            String strC = c(strE);
            String strI = i(strE);
            writableMapCreateMap2.putString("appVersion", str);
            writableMapCreateMap2.putString("previousDeploymentKey", strC);
            writableMapCreateMap2.putString("previousLabelOrAppVersion", strI);
        } else {
            writableMapCreateMap2.putString("appVersion", str);
            writableMapCreateMap2.putString("previousLabelOrAppVersion", strE);
        }
        return writableMapCreateMap2;
    }

    public WritableMap f() {
        String string = this.a.getString("CODE_PUSH_RETRY_DEPLOYMENT_REPORT", null);
        if (string != null) {
            a();
            try {
                return f.c(new JSONObject(string));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public WritableMap g(WritableMap writableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap("package", writableMap);
        writableMapCreateMap.putString("status", "DeploymentFailed");
        return writableMapCreateMap;
    }

    public WritableMap h(WritableMap writableMap) {
        String strD = d(writableMap);
        String strE = e();
        if (strD != null) {
            if (strE == null) {
                a();
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("package", writableMap);
                writableMapCreateMap.putString("status", "DeploymentSucceeded");
                return writableMapCreateMap;
            }
            if (!strE.equals(strD)) {
                a();
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                if (!j(strE)) {
                    writableMapCreateMap2.putMap("package", writableMap);
                    writableMapCreateMap2.putString("status", "DeploymentSucceeded");
                    writableMapCreateMap2.putString("previousLabelOrAppVersion", strE);
                    return writableMapCreateMap2;
                }
                String strC = c(strE);
                String strI = i(strE);
                writableMapCreateMap2.putMap("package", writableMap);
                writableMapCreateMap2.putString("status", "DeploymentSucceeded");
                writableMapCreateMap2.putString("previousDeploymentKey", strC);
                writableMapCreateMap2.putString("previousLabelOrAppVersion", strI);
                return writableMapCreateMap2;
            }
        }
        return null;
    }

    public void k(ReadableMap readableMap) {
        if (readableMap.hasKey("status") && "DeploymentFailed".equals(readableMap.getString("status"))) {
            return;
        }
        if (readableMap.hasKey("appVersion")) {
            m(readableMap.getString("appVersion"));
        } else if (readableMap.hasKey("package")) {
            m(d(readableMap.getMap("package")));
        }
    }

    public void l(ReadableMap readableMap) {
        this.a.edit().putString("CODE_PUSH_RETRY_DEPLOYMENT_REPORT", f.e(readableMap).toString()).commit();
    }
}
