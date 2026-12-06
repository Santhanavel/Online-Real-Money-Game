package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeofenceResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends d {
    private final com.clevertap.android.sdk.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2599b;
    private final com.clevertap.android.sdk.n c;
    private final d0 d;

    public i(c cVar, com.clevertap.android.sdk.n nVar, com.clevertap.android.sdk.d dVar) {
        this.f2599b = cVar;
        this.c = nVar;
        this.d = nVar.m();
        this.a = dVar;
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        this.d.s(this.c.d(), "Processing GeoFences response...");
        if (this.c.o()) {
            this.d.s(this.c.d(), "CleverTap instance is configured to analytics only, not processing geofence response");
            this.f2599b.a(jSONObject, str, context);
            return;
        }
        if (jSONObject == null) {
            this.d.s(this.c.d(), "Geofences : Can't parse Geofences Response, JSON response object is null");
            return;
        }
        if (!jSONObject.has("geofences")) {
            this.d.s(this.c.d(), "Geofences : JSON object doesn't contain the Geofences key");
            this.f2599b.a(jSONObject, str, context);
            return;
        }
        try {
            if (this.a.e() != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("geofences", jSONObject.getJSONArray("geofences"));
                this.d.s(this.c.d(), "Geofences : Processing Geofences response");
                this.a.e().b(jSONObject2);
            } else {
                this.d.f(this.c.d(), "Geofences : Geofence SDK has not been initialized to handle the response");
            }
        } catch (Throwable th) {
            this.d.t(this.c.d(), "Geofences : Failed to handle Geofences response", th);
        }
        this.f2599b.a(jSONObject, str, context);
    }
}
