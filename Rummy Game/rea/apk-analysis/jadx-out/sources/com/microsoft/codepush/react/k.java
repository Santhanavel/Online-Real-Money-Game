package com.microsoft.codepush.react;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private SharedPreferences a;

    public k(Context context) {
        this.a = context.getSharedPreferences("CodePush", 0);
    }

    public JSONArray a() {
        String string = this.a.getString("CODE_PUSH_FAILED_UPDATES", null);
        if (string == null) {
            return new JSONArray();
        }
        try {
            return new JSONArray(string);
        } catch (JSONException unused) {
            JSONArray jSONArray = new JSONArray();
            this.a.edit().putString("CODE_PUSH_FAILED_UPDATES", jSONArray.toString()).commit();
            return jSONArray;
        }
    }

    public JSONObject b() {
        String string = this.a.getString("LATEST_ROLLBACK_INFO", null);
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            f.h("Unable to parse latest rollback metadata " + string + " stored in SharedPreferences");
            return null;
        }
    }

    public JSONObject c() {
        String string = this.a.getString("CODE_PUSH_PENDING_UPDATE", null);
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException unused) {
            f.h("Unable to parse pending update metadata " + string + " stored in SharedPreferences");
            return null;
        }
    }

    public boolean d(String str) {
        JSONArray jSONArrayA = a();
        if (str != null) {
            for (int i = 0; i < jSONArrayA.length(); i++) {
                try {
                    if (str.equals(jSONArrayA.getJSONObject(i).getString("packageHash"))) {
                        return true;
                    }
                } catch (JSONException e2) {
                    throw new c("Unable to read failedUpdates data stored in SharedPreferences.", e2);
                }
            }
        }
        return false;
    }

    public boolean e(String str) {
        JSONObject jSONObjectC = c();
        if (jSONObjectC != null) {
            try {
                if (!jSONObjectC.getBoolean("isLoading") && (str == null || jSONObjectC.getString("hash").equals(str))) {
                    return true;
                }
            } catch (JSONException e2) {
                throw new c("Unable to read pending update metadata in isPendingUpdate.", e2);
            }
        }
        return false;
    }

    public void f() {
        this.a.edit().remove("CODE_PUSH_FAILED_UPDATES").commit();
    }

    public void g() {
        this.a.edit().remove("CODE_PUSH_PENDING_UPDATE").commit();
    }

    public void h(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            if (d(jSONObject.getString("packageHash"))) {
                return;
            }
            String string = this.a.getString("CODE_PUSH_FAILED_UPDATES", null);
            if (string == null) {
                jSONArray = new JSONArray();
            } else {
                try {
                    jSONArray = new JSONArray(string);
                } catch (JSONException e2) {
                    throw new CodePushMalformedDataException("Unable to parse failed updates information " + string + " stored in SharedPreferences", e2);
                }
            }
            jSONArray.put(jSONObject);
            this.a.edit().putString("CODE_PUSH_FAILED_UPDATES", jSONArray.toString()).commit();
        } catch (JSONException e3) {
            throw new c("Unable to read package hash from package.", e3);
        }
    }

    public void i(String str, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hash", str);
            jSONObject.put("isLoading", z);
            this.a.edit().putString("CODE_PUSH_PENDING_UPDATE", jSONObject.toString()).commit();
        } catch (JSONException e2) {
            throw new c("Unable to save pending update.", e2);
        }
    }

    public void j(String str) {
        JSONObject jSONObjectB = b();
        int i = 0;
        if (jSONObjectB != null) {
            try {
                if (jSONObjectB.getString("packageHash").equals(str)) {
                    i = jSONObjectB.getInt("count");
                }
            } catch (JSONException unused) {
                f.h("Unable to parse latest rollback info.");
            }
        } else {
            jSONObjectB = new JSONObject();
        }
        try {
            jSONObjectB.put("packageHash", str);
            jSONObjectB.put("time", System.currentTimeMillis());
            jSONObjectB.put("count", i + 1);
            this.a.edit().putString("LATEST_ROLLBACK_INFO", jSONObjectB.toString()).commit();
        } catch (JSONException e2) {
            throw new c("Unable to save latest rollback info.", e2);
        }
    }
}
