package com.clevertap.android.sdk.o0;

import android.content.Context;
import android.content.SharedPreferences;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.product_config.CTProductConfigController;
import com.clevertap.android.sdk.r;
import com.clevertap.android.sdk.validation.Validator;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ARPResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends d {
    private final CTProductConfigController a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2591b;
    private final com.clevertap.android.sdk.n c;
    private final d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.clevertap.android.sdk.n0.b f2592e;
    private final Validator f;

    public a(c cVar, com.clevertap.android.sdk.n nVar, com.clevertap.android.sdk.n0.b bVar, Validator validator, r rVar) {
        this.f2591b = cVar;
        this.c = nVar;
        this.a = rVar.f();
        this.d = this.c.m();
        this.f2592e = bVar;
        this.f = validator;
    }

    private void b(Context context, JSONObject jSONObject) {
        String strR;
        if (jSONObject == null || jSONObject.length() == 0 || (strR = this.f2592e.r()) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = g0.h(context, strR).edit();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof Number) {
                    editorEdit.putInt(next, ((Number) obj).intValue());
                } else if (obj instanceof String) {
                    if (((String) obj).length() < 100) {
                        editorEdit.putString(next, (String) obj);
                    } else {
                        this.d.s(this.c.d(), "ARP update for key " + next + " rejected (string value too long)");
                    }
                } else if (obj instanceof Boolean) {
                    editorEdit.putBoolean(next, ((Boolean) obj).booleanValue());
                } else {
                    this.d.s(this.c.d(), "ARP update for key " + next + " rejected (invalid data type)");
                }
            } catch (JSONException unused) {
            }
        }
        this.d.s(this.c.d(), "Stored ARP for namespace key: " + strR + " values: " + jSONObject.toString());
        g0.l(editorEdit);
    }

    private void c(JSONObject jSONObject) {
        if (!jSONObject.has("d_e")) {
            this.d.s(this.c.d(), "ARP doesn't contain the Discarded Events key");
            return;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("d_e");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            }
            if (this.f != null) {
                this.f.l(arrayList);
            } else {
                this.d.s(this.c.d(), "Validator object is NULL");
            }
        } catch (JSONException e2) {
            this.d.s(this.c.d(), "Error parsing discarded events list" + e2.getLocalizedMessage());
        }
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        try {
            if (jSONObject.has("arp")) {
                JSONObject jSONObject2 = (JSONObject) jSONObject.get("arp");
                if (jSONObject2.length() > 0) {
                    if (this.a != null) {
                        this.a.G(jSONObject2);
                    }
                    try {
                        c(jSONObject2);
                    } catch (Throwable th) {
                        this.d.r("Error handling discarded events response: " + th.getLocalizedMessage());
                    }
                    b(context, jSONObject2);
                }
            }
        } catch (Throwable th2) {
            this.d.t(this.c.d(), "Failed to process ARP", th2);
        }
        this.f2591b.a(jSONObject, str, context);
    }
}
