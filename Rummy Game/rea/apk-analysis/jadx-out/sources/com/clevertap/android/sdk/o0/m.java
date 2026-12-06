package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.r;
import com.clevertap.android.sdk.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProductConfigResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends d {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.n f2607b;
    private final s c;
    private final d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f2608e;

    public m(c cVar, com.clevertap.android.sdk.n nVar, s sVar, r rVar) {
        this.a = cVar;
        this.f2607b = nVar;
        this.d = nVar.m();
        this.c = sVar;
        this.f2608e = rVar;
    }

    private void b() {
        if (this.c.E()) {
            if (this.f2608e.f() != null) {
                this.f2608e.f().y();
            }
            this.c.Z(false);
        }
    }

    private void c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.getJSONArray("kv") == null || this.f2608e.f() == null) {
            b();
        } else {
            this.f2608e.f().z(jSONObject);
        }
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        this.d.s(this.f2607b.d(), "Processing Product Config response...");
        if (this.f2607b.o()) {
            this.d.s(this.f2607b.d(), "CleverTap instance is configured to analytics only, not processing Product Config response");
            this.a.a(jSONObject, str, context);
            return;
        }
        if (jSONObject == null) {
            this.d.s(this.f2607b.d(), "Product Config : Can't parse Product Config Response, JSON response object is null");
            b();
            return;
        }
        if (!jSONObject.has("pc_notifs")) {
            this.d.s(this.f2607b.d(), "Product Config : JSON object doesn't contain the Product Config key");
            b();
            this.a.a(jSONObject, str, context);
        } else {
            try {
                this.d.s(this.f2607b.d(), "Product Config : Processing Product Config response");
                c(jSONObject.getJSONObject("pc_notifs"));
            } catch (Throwable th) {
                b();
                this.d.t(this.f2607b.d(), "Product Config : Failed to parse Product Config response", th);
            }
            this.a.a(jSONObject, str, context);
        }
    }
}
