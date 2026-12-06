package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.u;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetadataResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends d {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.n f2605b;
    private final u c;
    private final d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.clevertap.android.sdk.n0.b f2606e;

    public l(c cVar, com.clevertap.android.sdk.n nVar, u uVar, com.clevertap.android.sdk.n0.b bVar) {
        this.a = cVar;
        this.f2605b = nVar;
        this.d = nVar.m();
        this.c = uVar;
        this.f2606e = bVar;
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        try {
            if (jSONObject.has("g")) {
                String string = jSONObject.getString("g");
                this.c.k(string);
                this.d.s(this.f2605b.d(), "Got a new device ID: " + string);
            }
        } catch (Throwable th) {
            this.d.t(this.f2605b.d(), "Failed to update device ID!", th);
        }
        try {
            if (jSONObject.has("_i")) {
                this.f2606e.F(context, jSONObject.getLong("_i"));
            }
        } catch (Throwable unused) {
        }
        try {
            if (jSONObject.has("_j")) {
                this.f2606e.G(context, jSONObject.getLong("_j"));
            }
        } catch (Throwable unused2) {
        }
        this.a.a(jSONObject, str, context);
    }
}
