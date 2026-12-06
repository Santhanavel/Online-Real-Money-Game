package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private static final Date f = new Date(0);
    private JSONObject a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f4888b;
    private Date c;
    private JSONArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f4889e;

    /* JADX INFO: compiled from: ConfigContainer.java */
    public static class b {
        private JSONObject a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f4890b;
        private JSONArray c;
        private JSONObject d;

        public k a() throws JSONException {
            return new k(this.a, this.f4890b, this.c, this.d);
        }

        public b b(Map<String, String> map) {
            this.a = new JSONObject(map);
            return this;
        }

        public b c(JSONObject jSONObject) {
            try {
                this.a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b d(JSONArray jSONArray) {
            try {
                this.c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b e(Date date) {
            this.f4890b = date;
            return this;
        }

        public b f(JSONObject jSONObject) {
            try {
                this.d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        private b() {
            this.a = new JSONObject();
            this.f4890b = k.f;
            this.c = new JSONArray();
            this.d = new JSONObject();
        }
    }

    static k b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        return new k(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObjectOptJSONObject);
    }

    public static b g() {
        return new b();
    }

    public JSONArray c() {
        return this.d;
    }

    public JSONObject d() {
        return this.f4888b;
    }

    public Date e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            return this.a.toString().equals(((k) obj).toString());
        }
        return false;
    }

    public JSONObject f() {
        return this.f4889e;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }

    private k(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        this.f4888b = jSONObject;
        this.c = date;
        this.d = jSONArray;
        this.f4889e = jSONObject2;
        this.a = jSONObject3;
    }
}
