package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeatureFlagResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends d {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.n f2598b;
    private final d0 c;
    private final r d;

    public h(c cVar, com.clevertap.android.sdk.n nVar, r rVar) {
        this.a = cVar;
        this.f2598b = nVar;
        this.c = nVar.m();
        this.d = rVar;
    }

    private void b(JSONObject jSONObject) throws JSONException {
        if (jSONObject.getJSONArray("kv") == null || this.d.d() == null) {
            this.f2598b.m().s(this.f2598b.d(), "Feature Flag : Can't parse feature flags, CTFeatureFlagsController is null");
        } else {
            this.d.d().r(jSONObject);
        }
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        this.c.s(this.f2598b.d(), "Processing Feature Flags response...");
        if (this.f2598b.o()) {
            this.c.s(this.f2598b.d(), "CleverTap instance is configured to analytics only, not processing Feature Flags response");
            this.a.a(jSONObject, str, context);
            return;
        }
        if (jSONObject == null) {
            this.c.s(this.f2598b.d(), "Feature Flag : Can't parse Feature Flags Response, JSON response object is null");
            return;
        }
        if (!jSONObject.has("ff_notifs")) {
            this.c.s(this.f2598b.d(), "Feature Flag : JSON object doesn't contain the Feature Flags key");
            this.a.a(jSONObject, str, context);
            return;
        }
        try {
            this.c.s(this.f2598b.d(), "Feature Flag : Processing Feature Flags response");
            b(jSONObject.getJSONObject("ff_notifs"));
        } catch (Throwable th) {
            this.c.t(this.f2598b.d(), "Feature Flag : Failed to parse response", th);
        }
        this.a.a(jSONObject, str, context);
    }
}
