package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.d0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConsoleResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.n f2595b;
    private final d0 c;

    public f(c cVar, com.clevertap.android.sdk.n nVar) {
        this.a = cVar;
        this.f2595b = nVar;
        this.c = nVar.m();
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        int i;
        try {
            if (jSONObject.has("console")) {
                JSONArray jSONArray = (JSONArray) jSONObject.get("console");
                if (jSONArray.length() > 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        this.c.f(this.f2595b.d(), jSONArray.get(i2).toString());
                    }
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (jSONObject.has("dbg_lvl") && (i = jSONObject.getInt("dbg_lvl")) >= 0) {
                CleverTapAPI.k1(i);
                this.c.s(this.f2595b.d(), "Set debug level to " + i + " for this session (set by upstream)");
            }
        } catch (Throwable unused2) {
        }
        this.a.a(jSONObject, str, context);
    }
}
