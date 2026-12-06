package com.clevertap.android.sdk.inbox;

import android.text.TextUtils;
import com.clevertap.android.sdk.d0;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTMessageDAO.java */
/* JADX INFO: loaded from: classes.dex */
public class m {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2567b;
    private long c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f2568e;
    private boolean f;
    private List<String> g;
    private String h;
    private JSONObject i;

    public m() {
        this.g = new ArrayList();
    }

    private static JSONObject i(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.startsWith("wzrk_")) {
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        return jSONObject2;
    }

    static m k(JSONObject jSONObject, String str) {
        try {
            String string = jSONObject.has("_id") ? jSONObject.getString("_id") : null;
            long j = jSONObject.has("date") ? jSONObject.getInt("date") : System.currentTimeMillis() / 1000;
            long j2 = jSONObject.has("wzrk_ttl") ? jSONObject.getInt("wzrk_ttl") : (System.currentTimeMillis() + 86400000) / 1000;
            JSONObject jSONObject2 = jSONObject.has("msg") ? jSONObject.getJSONObject("msg") : null;
            ArrayList arrayList = new ArrayList();
            if (jSONObject2 != null) {
                JSONArray jSONArray = jSONObject2.has("tags") ? jSONObject2.getJSONArray("tags") : null;
                if (jSONArray != null) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(jSONArray.getString(i));
                    }
                }
            }
            String string2 = jSONObject.has("wzrk_id") ? jSONObject.getString("wzrk_id") : "0_0";
            if (string2.equalsIgnoreCase("0_0")) {
                jSONObject.put("wzrk_id", string2);
            }
            JSONObject jSONObjectI = i(jSONObject);
            if (string == null) {
                return null;
            }
            return new m(string, jSONObject2, false, j, j2, str, arrayList, string2, jSONObjectI);
        } catch (JSONException e2) {
            d0.a("Unable to parse Notification inbox message to CTMessageDao - " + e2.getLocalizedMessage());
            return null;
        }
    }

    boolean a() {
        k kVar = new i(v()).e().get(0);
        return kVar.v() || kVar.s();
    }

    public String b() {
        return this.a;
    }

    public long c() {
        return this.f2567b;
    }

    public long d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public JSONObject f() {
        return this.f2568e;
    }

    public String g() {
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.g);
    }

    public String h() {
        return this.h;
    }

    public JSONObject j() {
        return this.i;
    }

    public int l() {
        return this.f ? 1 : 0;
    }

    public void m(String str) {
        this.a = str;
    }

    public void n(long j) {
        this.f2567b = j;
    }

    public void o(long j) {
        this.c = j;
    }

    public void p(String str) {
        this.d = str;
    }

    public void q(JSONObject jSONObject) {
        this.f2568e = jSONObject;
    }

    public void r(int i) {
        this.f = i == 1;
    }

    public void s(String str) {
        this.g.addAll(Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
    }

    public void t(String str) {
        this.h = str;
    }

    public void u(JSONObject jSONObject) {
        this.i = jSONObject;
    }

    public JSONObject v() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.d);
            jSONObject.put("msg", this.f2568e);
            jSONObject.put("isRead", this.f);
            jSONObject.put("date", this.f2567b);
            jSONObject.put("wzrk_ttl", this.c);
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.g.size(); i++) {
                jSONArray.put(this.g.get(i));
            }
            jSONObject.put("tags", jSONArray);
            jSONObject.put("wzrk_id", this.a);
            jSONObject.put("wzrkParams", this.i);
            return jSONObject;
        } catch (JSONException e2) {
            d0.n("Unable to convert CTMessageDao to JSON - " + e2.getLocalizedMessage());
            return jSONObject;
        }
    }

    private m(String str, JSONObject jSONObject, boolean z, long j, long j2, String str2, List<String> list, String str3, JSONObject jSONObject2) {
        this.g = new ArrayList();
        this.d = str;
        this.f2568e = jSONObject;
        this.f = z;
        this.f2567b = j;
        this.c = j2;
        this.h = str2;
        this.g = list;
        this.a = str3;
        this.i = jSONObject2;
    }
}
