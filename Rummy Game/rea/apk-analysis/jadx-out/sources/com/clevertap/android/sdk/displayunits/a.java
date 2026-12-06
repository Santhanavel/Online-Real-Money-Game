package com.clevertap.android.sdk.displayunits;

import android.text.TextUtils;
import com.clevertap.android.sdk.d0;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTDisplayUnitController.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    final HashMap<String, com.clevertap.android.sdk.displayunits.c.a> a = new HashMap<>();

    public synchronized ArrayList<com.clevertap.android.sdk.displayunits.c.a> a() {
        if (this.a.isEmpty()) {
            d0.b("DisplayUnit : ", "Failed to return Display Units, nothing found in the cache");
            return null;
        }
        return new ArrayList<>(this.a.values());
    }

    public synchronized com.clevertap.android.sdk.displayunits.c.a b(String str) {
        if (TextUtils.isEmpty(str)) {
            d0.b("DisplayUnit : ", "Can't return Display Unit, id was null");
            return null;
        }
        return this.a.get(str);
    }

    public synchronized void c() {
        this.a.clear();
        d0.b("DisplayUnit : ", "Cleared Display Units Cache");
    }

    public synchronized ArrayList<com.clevertap.android.sdk.displayunits.c.a> d(JSONArray jSONArray) {
        try {
            c();
            if (jSONArray == null || jSONArray.length() <= 0) {
                d0.b("DisplayUnit : ", "Null json array response can't parse Display Units ");
                return null;
            }
            ArrayList<com.clevertap.android.sdk.displayunits.c.a> arrayList = new ArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    com.clevertap.android.sdk.displayunits.c.a aVarF = com.clevertap.android.sdk.displayunits.c.a.f((JSONObject) jSONArray.get(i));
                    if (TextUtils.isEmpty(aVarF.a())) {
                        this.a.put(aVarF.d(), aVarF);
                        arrayList.add(aVarF);
                    } else {
                        d0.b("DisplayUnit : ", "Failed to convert JsonArray item at index:" + i + " to Display Unit");
                    }
                } catch (Exception e2) {
                    d0.b("DisplayUnit : ", "Failed while parsing Display Unit:" + e2.getLocalizedMessage());
                    return null;
                }
            }
            return arrayList.isEmpty() ? null : arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }
}
