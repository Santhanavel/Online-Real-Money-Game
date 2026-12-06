package com.mixpanel.reactnative;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutomaticProperties.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static JSONObject a;

    public static void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = a;
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, a.get(next));
            }
        }
    }

    public static void b(JSONObject jSONObject) {
        a = jSONObject;
    }
}
