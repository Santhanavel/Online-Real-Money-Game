package com.clevertap.android.sdk.events;

import android.content.Context;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.q;
import com.clevertap.android.sdk.s;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventMediator.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private final s a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2486b;
    private final Context c;

    public c(Context context, n nVar, s sVar) {
        this.c = context;
        this.f2486b = nVar;
        this.a = sVar;
    }

    private boolean a() {
        return ((int) (System.currentTimeMillis() / 1000)) - g0.d(this.c, this.f2486b, "comms_mtd", 0) < 86400;
    }

    public boolean b(JSONObject jSONObject, int i) {
        if (this.f2486b.r()) {
            return false;
        }
        if (jSONObject.has("evtName")) {
            try {
                if (Arrays.asList(q.a).contains(jSONObject.getString("evtName"))) {
                    return false;
                }
            } catch (JSONException unused) {
            }
        }
        return i == 4 && !this.a.w();
    }

    public boolean c(JSONObject jSONObject, int i) {
        if (i == 7) {
            return false;
        }
        if (this.a.y()) {
            String string = jSONObject == null ? "null" : jSONObject.toString();
            this.f2486b.m().f(this.f2486b.d(), "Current user is opted out dropping event: " + string);
            return true;
        }
        if (!a()) {
            return false;
        }
        this.f2486b.m().s(this.f2486b.d(), "CleverTap is muted, dropping event - " + jSONObject.toString());
        return true;
    }
}
