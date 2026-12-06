package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: Personalization.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {
    private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f4903b = Collections.synchronizedMap(new HashMap());

    public s(com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar) {
        this.a = bVar;
    }

    public void a(String str, k kVar) {
        JSONObject jSONObjectOptJSONObject;
        com.google.firebase.analytics.a.a aVar = this.a.get();
        if (aVar == null) {
            return;
        }
        JSONObject jSONObjectF = kVar.f();
        if (jSONObjectF.length() < 1) {
            return;
        }
        JSONObject jSONObjectD = kVar.d();
        if (jSONObjectD.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectF.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f4903b) {
                if (strOptString.equals(this.f4903b.get(str))) {
                    return;
                }
                this.f4903b.put(str, strOptString);
                Bundle bundle = new Bundle();
                bundle.putString("arm_key", str);
                bundle.putString("arm_value", jSONObjectD.optString(str));
                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                aVar.c("fp", "personalization_assignment", bundle);
                Bundle bundle2 = new Bundle();
                bundle2.putString("_fpid", strOptString);
                aVar.c("fp", "_fpc", bundle2);
            }
        }
    }
}
