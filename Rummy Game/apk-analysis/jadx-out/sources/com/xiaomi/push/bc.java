package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class bc implements Comparable<bc> {
    protected int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f125a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f126a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final LinkedList<as> f127a;

    public bc() {
        this(null, 0);
    }

    public bc(String str) {
        this(str, 0);
    }

    public bc(String str, int i) {
        this.f127a = new LinkedList<>();
        this.f125a = 0L;
        this.f126a = str;
        this.a = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(bc bcVar) {
        if (bcVar == null) {
            return 1;
        }
        return bcVar.a - this.a;
    }

    public synchronized bc a(JSONObject jSONObject) {
        this.f125a = jSONObject.getLong("tt");
        this.a = jSONObject.getInt("wt");
        this.f126a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f127a.add(new as().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f125a);
        jSONObject.put("wt", this.a);
        jSONObject.put("host", this.f126a);
        JSONArray jSONArray = new JSONArray();
        Iterator<as> it = this.f127a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m98a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    protected synchronized void a(as asVar) {
        if (asVar != null) {
            this.f127a.add(asVar);
            int iA = asVar.a();
            if (iA > 0) {
                this.a += asVar.a();
            } else {
                int i = 0;
                for (int size = this.f127a.size() - 1; size >= 0 && this.f127a.get(size).a() < 0; size--) {
                    i++;
                }
                this.a += iA * i;
            }
            if (this.f127a.size() > 30) {
                this.a -= this.f127a.remove().a();
            }
        }
    }

    public String toString() {
        return this.f126a + Constants.COLON_SEPARATOR + this.a;
    }
}
