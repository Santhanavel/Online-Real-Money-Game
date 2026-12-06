package com.xiaomi.push;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class as {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f103a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5355b;
    private long c;

    public as() {
        this(0, 0L, 0L, null);
    }

    public as(int i, long j, long j2, Exception exc) {
        this.a = i;
        this.f103a = j;
        this.c = j2;
        this.f5355b = System.currentTimeMillis();
        if (exc != null) {
            this.f104a = exc.getClass().getSimpleName();
        }
    }

    public int a() {
        return this.a;
    }

    public as a(JSONObject jSONObject) {
        this.f103a = jSONObject.getLong("cost");
        this.c = jSONObject.getLong("size");
        this.f5355b = jSONObject.getLong("ts");
        this.a = jSONObject.getInt("wt");
        this.f104a = jSONObject.optString("expt");
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public JSONObject m98a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f103a);
        jSONObject.put("size", this.c);
        jSONObject.put("ts", this.f5355b);
        jSONObject.put("wt", this.a);
        jSONObject.put("expt", this.f104a);
        return jSONObject;
    }
}
