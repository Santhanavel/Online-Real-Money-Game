package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.r;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DisplayUnitResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends d {
    private final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.d f2596b;
    private final c c;
    private final com.clevertap.android.sdk.n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f2597e;
    private final d0 f;

    public g(c cVar, com.clevertap.android.sdk.n nVar, com.clevertap.android.sdk.d dVar, r rVar) {
        this.c = cVar;
        this.d = nVar;
        this.f = nVar.m();
        this.f2596b = dVar;
        this.f2597e = rVar;
    }

    private void b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            this.f.s(this.d.d(), "DisplayUnit : Can't parse Display Units, jsonArray is either empty or null");
            return;
        }
        synchronized (this.a) {
            if (this.f2597e.c() == null) {
                this.f2597e.k(new com.clevertap.android.sdk.displayunits.a());
            }
        }
        this.f2596b.m(this.f2597e.c().d(jSONArray));
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        this.f.s(this.d.d(), "Processing Display Unit items...");
        if (this.d.o()) {
            this.f.s(this.d.d(), "CleverTap instance is configured to analytics only, not processing Display Unit response");
            this.c.a(jSONObject, str, context);
            return;
        }
        if (jSONObject == null) {
            this.f.s(this.d.d(), "DisplayUnit : Can't parse Display Unit Response, JSON response object is null");
            return;
        }
        if (!jSONObject.has("adUnit_notifs")) {
            this.f.s(this.d.d(), "DisplayUnit : JSON object doesn't contain the Display Units key");
            this.c.a(jSONObject, str, context);
            return;
        }
        try {
            this.f.s(this.d.d(), "DisplayUnit : Processing Display Unit response");
            b(jSONObject.getJSONArray("adUnit_notifs"));
        } catch (Throwable th) {
            this.f.t(this.d.d(), "DisplayUnit : Failed to parse response", th);
        }
        this.c.a(jSONObject, str, context);
    }
}
