package com.clevertap.android.sdk.o0;

import android.content.Context;
import android.os.Bundle;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.clevertap.android.sdk.r;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PushAmpResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends d {
    private final com.clevertap.android.sdk.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2609b;
    private final com.clevertap.android.sdk.n c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f2610e;
    private final r f;
    private final com.clevertap.android.sdk.db.a g;

    public n(c cVar, Context context, com.clevertap.android.sdk.n nVar, com.clevertap.android.sdk.db.a aVar, com.clevertap.android.sdk.d dVar, r rVar) {
        this.f2609b = cVar;
        this.d = context;
        this.c = nVar;
        this.f2610e = nVar.m();
        this.g = aVar;
        this.a = dVar;
        this.f = rVar;
    }

    private void b(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Bundle bundle = new Bundle();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.has("wzrk_ttl")) {
                    bundle.putLong("wzrk_ttl", jSONObject.getLong("wzrk_ttl"));
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String string = itKeys.next().toString();
                    bundle.putString(string, jSONObject.getString(string));
                }
                if (bundle.isEmpty() || this.g.c(this.d).x(jSONObject.getString("wzrk_pid"))) {
                    this.f2610e.s(this.c.d(), "Push Notification already shown, ignoring local notification :" + jSONObject.getString("wzrk_pid"));
                } else {
                    this.f2610e.r("Creating Push Notification locally");
                    if (this.a.j() != null) {
                        this.a.j().onPushAmpPayloadReceived(bundle);
                    } else {
                        com.clevertap.android.sdk.pushnotification.i.d().c(this.d, bundle, PushConstants.PushType.FCM.toString());
                    }
                }
            } catch (JSONException unused) {
                this.f2610e.s(this.c.d(), "Error parsing push notification JSON");
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0089 A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:6:0x0021, B:8:0x0027, B:10:0x0044, B:11:0x0054, B:17:0x0083, B:19:0x0089, B:21:0x00a5, B:23:0x00b4, B:24:0x00ba, B:26:0x00bd, B:27:0x00c6, B:16:0x0069, B:13:0x005a), top: B:31:0x0021, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5 A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:6:0x0021, B:8:0x0027, B:10:0x0044, B:11:0x0054, B:17:0x0083, B:19:0x0089, B:21:0x00a5, B:23:0x00b4, B:24:0x00ba, B:26:0x00bd, B:27:0x00c6, B:16:0x0069, B:13:0x005a), top: B:31:0x0021, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4 A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:6:0x0021, B:8:0x0027, B:10:0x0044, B:11:0x0054, B:17:0x0083, B:19:0x0089, B:21:0x00a5, B:23:0x00b4, B:24:0x00ba, B:26:0x00bd, B:27:0x00c6, B:16:0x0069, B:13:0x005a), top: B:31:0x0021, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd A[Catch: all -> 0x00d6, LOOP:0: B:24:0x00ba->B:26:0x00bd, LOOP_END, TryCatch #0 {all -> 0x00d6, blocks: (B:6:0x0021, B:8:0x0027, B:10:0x0044, B:11:0x0054, B:17:0x0083, B:19:0x0089, B:21:0x00a5, B:23:0x00b4, B:24:0x00ba, B:26:0x00bd, B:27:0x00c6, B:16:0x0069, B:13:0x005a), top: B:31:0x0021, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0089, please report this as an issue */
    @Override // com.clevertap.android.sdk.o0.c
    public void a(JSONObject jSONObject, String str, Context context) {
        boolean z;
        JSONArray jSONArrayD;
        int i;
        String[] strArr;
        if (this.c.o()) {
            this.f2610e.s(this.c.d(), "CleverTap instance is configured to analytics only, not processing push amp response");
            this.f2609b.a(jSONObject, str, context);
            return;
        }
        try {
            if (jSONObject.has("pushamp_notifs")) {
                this.f2610e.s(this.c.d(), "Processing pushamp messages...");
                JSONObject jSONObject2 = jSONObject.getJSONObject("pushamp_notifs");
                JSONArray jSONArray = jSONObject2.getJSONArray("list");
                if (jSONArray.length() > 0) {
                    this.f2610e.s(this.c.d(), "Handling Push payload locally");
                    b(jSONArray);
                }
                if (jSONObject2.has("pf")) {
                    try {
                        this.f.i().c0(context, jSONObject2.getInt("pf"));
                    } catch (Throwable th) {
                        this.f2610e.r("Error handling ping frequency in response : " + th.getMessage());
                    }
                    if (jSONObject2.has("ack")) {
                        z = jSONObject2.getBoolean("ack");
                        this.f2610e.r("Received ACK -" + z);
                        if (z) {
                            jSONArrayD = com.clevertap.android.sdk.p0.a.d(this.g.c(context));
                            strArr = new String[0];
                            if (jSONArrayD != null) {
                                strArr = new String[jSONArrayD.length()];
                            }
                            for (i = 0; i < strArr.length; i++) {
                                strArr[i] = jSONArrayD.getString(i);
                            }
                            this.f2610e.r("Updating RTL values...");
                            this.g.c(context).N(strArr);
                        }
                    }
                } else if (jSONObject2.has("ack")) {
                    z = jSONObject2.getBoolean("ack");
                    this.f2610e.r("Received ACK -" + z);
                    if (z) {
                        jSONArrayD = com.clevertap.android.sdk.p0.a.d(this.g.c(context));
                        strArr = new String[0];
                        if (jSONArrayD != null) {
                            strArr = new String[jSONArrayD.length()];
                        }
                        while (i < strArr.length) {
                            strArr[i] = jSONArrayD.getString(i);
                        }
                        this.f2610e.r("Updating RTL values...");
                        this.g.c(context).N(strArr);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f2609b.a(jSONObject, str, context);
    }
}
