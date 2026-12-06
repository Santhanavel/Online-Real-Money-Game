package com.clevertap.android.sdk.o0;

import android.content.Context;
import android.content.SharedPreferences;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.r;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InAppResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends d {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.n f2600b;
    private final r c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f2601e;

    /* JADX INFO: compiled from: InAppResponse.java */
    class a implements Callable<Void> {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            j.this.c.g().x(this.a);
            return null;
        }
    }

    public j(c cVar, com.clevertap.android.sdk.n nVar, r rVar, boolean z) {
        this.a = cVar;
        this.f2600b = nVar;
        this.f2601e = nVar.m();
        this.c = rVar;
        this.d = z;
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        try {
            if (this.f2600b.o()) {
                this.f2601e.s(this.f2600b.d(), "CleverTap instance is configured to analytics only, not processing inapp messages");
                this.a.a(jSONObject, str, context);
                return;
            }
            this.f2601e.s(this.f2600b.d(), "InApp: Processing response");
            if (!jSONObject.has("inapp_notifs")) {
                this.f2601e.s(this.f2600b.d(), "InApp: Response JSON object doesn't contain the inapp key, failing");
                this.a.a(jSONObject, str, context);
                return;
            }
            int i = 10;
            int i2 = (jSONObject.has("imc") && (jSONObject.get("imc") instanceof Integer)) ? jSONObject.getInt("imc") : 10;
            if (jSONObject.has("imp") && (jSONObject.get("imp") instanceof Integer)) {
                i = jSONObject.getInt("imp");
            }
            if (this.d || this.c.h() == null) {
                this.f2601e.s(this.f2600b.d(), "controllerManager.getInAppFCManager() is NULL, not Updating InAppFC Limits");
            } else {
                d0.n("Updating InAppFC Limits");
                this.c.h().w(context, i, i2);
                this.c.h().u(context, jSONObject);
            }
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("inapp_notifs");
                SharedPreferences.Editor editorEdit = g0.g(context).edit();
                try {
                    JSONArray jSONArray2 = new JSONArray(g0.k(context, this.f2600b, "inApp", "[]"));
                    if (jSONArray != null && jSONArray.length() > 0) {
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            try {
                                jSONArray2.put(jSONArray.getJSONObject(i3));
                            } catch (JSONException unused) {
                                d0.n("InAppManager: Malformed inapp notification");
                            }
                        }
                    }
                    editorEdit.putString(g0.t(this.f2600b, "inApp"), jSONArray2.toString());
                    g0.l(editorEdit);
                } catch (Throwable th) {
                    this.f2601e.s(this.f2600b.d(), "InApp: Failed to parse the in-app notifications properly");
                    this.f2601e.t(this.f2600b.d(), "InAppManager: Reason: " + th.getMessage(), th);
                }
                com.clevertap.android.sdk.task.a.a(this.f2600b).d("TAG_FEATURE_IN_APPS").d("InAppResponse#processResponse", new a(context));
            } catch (JSONException unused2) {
                this.f2601e.f(this.f2600b.d(), "InApp: In-app key didn't contain a valid JSON array");
                this.a.a(jSONObject, str, context);
                return;
            }
        } catch (Throwable th2) {
            d0.q("InAppManager: Failed to parse response", th2);
        }
        this.a.a(jSONObject, str, context);
    }
}
