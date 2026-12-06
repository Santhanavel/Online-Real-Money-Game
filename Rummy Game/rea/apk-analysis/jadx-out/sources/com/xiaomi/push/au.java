package com.xiaomi.push;

import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class au {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<at> f109a = new ArrayList<>();

    public au() {
    }

    public au(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.a = str;
    }

    public synchronized at a() {
        for (int size = this.f109a.size() - 1; size >= 0; size--) {
            at atVar = this.f109a.get(size);
            if (atVar.m102a()) {
                ax.a().m112a(atVar.a());
                return atVar;
            }
        }
        return null;
    }

    public synchronized au a(JSONObject jSONObject) {
        this.a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f109a.add(new at(this.a).a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m103a() {
        return this.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ArrayList<at> m104a() {
        return this.f109a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m105a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.a);
        JSONArray jSONArray = new JSONArray();
        Iterator<at> it = this.f109a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m100a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized void a(at atVar) {
        int i = 0;
        while (i < this.f109a.size()) {
            if (this.f109a.get(i).a(atVar)) {
                this.f109a.set(i, atVar);
                break;
            }
            i++;
        }
        if (i >= this.f109a.size()) {
            this.f109a.add(atVar);
        }
    }

    public synchronized void a(boolean z) {
        ArrayList<at> arrayList;
        for (int size = this.f109a.size() - 1; size >= 0; size--) {
            at atVar = this.f109a.get(size);
            if (z) {
                if (atVar.c()) {
                    arrayList = this.f109a;
                    arrayList.remove(size);
                }
            } else if (!atVar.b()) {
                arrayList = this.f109a;
                arrayList.remove(size);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        Iterator<at> it = this.f109a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
