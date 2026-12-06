package com.clevertap.android.sdk.o0;

import android.content.Context;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.r;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InboxResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends d {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.d f2603b;
    private final c c;
    private final com.clevertap.android.sdk.n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f2604e;
    private final r f;

    public k(c cVar, com.clevertap.android.sdk.n nVar, com.clevertap.android.sdk.j jVar, com.clevertap.android.sdk.d dVar, r rVar) {
        this.c = cVar;
        this.d = nVar;
        this.f2603b = dVar;
        this.f2604e = nVar.m();
        this.a = jVar.b();
        this.f = rVar;
    }

    private void b(JSONArray jSONArray) {
        synchronized (this.a) {
            if (this.f.e() == null) {
                this.f.j();
            }
            if (this.f.e() != null && this.f.e().p(jSONArray)) {
                this.f2603b.b();
            }
        }
    }

    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        if (this.d.o()) {
            this.f2604e.s(this.d.d(), "CleverTap instance is configured to analytics only, not processing inbox messages");
            this.c.a(jSONObject, str, context);
            return;
        }
        this.f2604e.s(this.d.d(), "Inbox: Processing response");
        if (!jSONObject.has("inbox_notifs")) {
            this.f2604e.s(this.d.d(), "Inbox: Response JSON object doesn't contain the inbox key");
            this.c.a(jSONObject, str, context);
        } else {
            try {
                b(jSONObject.getJSONArray("inbox_notifs"));
            } catch (Throwable th) {
                this.f2604e.t(this.d.d(), "InboxResponse: Failed to parse response", th);
            }
            this.c.a(jSONObject, str, context);
        }
    }
}
