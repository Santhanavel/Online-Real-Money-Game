package com.mixpanel.android.mpmetrics;

import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
class j {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5065b;
    private long c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SecureRandom f5066e;

    j() {
        d();
        this.f5066e = new SecureRandom();
    }

    private JSONObject c(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("$mp_event_id", Long.toHexString(this.f5066e.nextLong()));
            jSONObject.put("$mp_session_id", this.d);
            jSONObject.put("$mp_session_seq_id", z ? this.a : this.f5065b);
            jSONObject.put("$mp_session_start_sec", this.c);
            if (z) {
                this.a++;
            } else {
                this.f5065b++;
            }
        } catch (JSONException e2) {
            com.mixpanel.android.util.c.d(b.a, "Cannot create session metadata JSON object", e2);
        }
        return jSONObject;
    }

    public JSONObject a() {
        return c(true);
    }

    public JSONObject b() {
        return c(false);
    }

    protected void d() {
        this.a = 0L;
        this.f5065b = 0L;
        this.d = Long.toHexString(new SecureRandom().nextLong());
        this.c = System.currentTimeMillis() / 1000;
    }
}
