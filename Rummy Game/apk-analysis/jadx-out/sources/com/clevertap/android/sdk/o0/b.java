package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.b0;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.u;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends d {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.n f2593b;
    private final b0 c;
    private final d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.clevertap.android.sdk.n0.b f2594e;

    public b(Context context, com.clevertap.android.sdk.n nVar, u uVar, com.clevertap.android.sdk.n0.b bVar, b0 b0Var, c cVar) {
        this.a = cVar;
        this.f2593b = nVar;
        this.d = nVar.m();
        this.f2594e = bVar;
        this.c = b0Var;
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        if (str == null) {
            this.d.s(this.f2593b.d(), "Problem processing queue response, response is null");
            return;
        }
        try {
            this.d.s(this.f2593b.d(), "Trying to process response: " + str);
            JSONObject jSONObject2 = new JSONObject(str);
            this.a.a(jSONObject2, str, context);
            try {
                this.c.W(context, jSONObject2);
            } catch (Throwable th) {
                this.d.t(this.f2593b.d(), "Failed to sync local cache with upstream", th);
            }
        } catch (Throwable th2) {
            this.f2594e.v();
            this.d.t(this.f2593b.d(), "Problem process send queue response", th2);
        }
    }
}
