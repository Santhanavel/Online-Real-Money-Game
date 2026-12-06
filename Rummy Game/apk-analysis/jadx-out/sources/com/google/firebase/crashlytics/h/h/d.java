package com.google.firebase.crashlytics.h.h;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BreadcrumbAnalyticsEventReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements b, com.google.firebase.crashlytics.h.i.b {
    private com.google.firebase.crashlytics.h.i.a a;

    private static String b(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // com.google.firebase.crashlytics.h.i.b
    public void a(com.google.firebase.crashlytics.h.i.a aVar) {
        this.a = aVar;
        com.google.firebase.crashlytics.h.f.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.google.firebase.crashlytics.h.h.b
    public void l(String str, Bundle bundle) {
        com.google.firebase.crashlytics.h.i.a aVar = this.a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                com.google.firebase.crashlytics.h.f.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
