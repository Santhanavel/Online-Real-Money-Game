package com.amazon.apay.hardened.external.model;

import android.content.Intent;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public class APayError extends Exception {
    public ErrorType a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2147b;

    public enum ErrorType {
        AUTH_ERROR,
        PAYMENT_ERROR,
        BROWSING_EXPERIENCE
    }

    public APayError(JSONObject jSONObject) throws JSONException {
        super(jSONObject.getString("message"));
        this.a = ErrorType.valueOf(jSONObject.getString("errorType"));
        this.f2147b = jSONObject.getString("code");
    }

    public static APayError a(Intent intent) {
        if (intent == null || intent.getStringExtra("error") == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("error");
        Timber.d("%s", new Object[]{stringExtra});
        try {
            return new APayError(new JSONObject(stringExtra));
        } catch (JSONException e2) {
            Timber.e(e2);
            return null;
        }
    }

    public Intent b() {
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errorType", this.a);
            jSONObject.put("code", this.f2147b);
            jSONObject.put("message", getMessage());
            intent.putExtra("error", jSONObject.toString());
            return intent;
        } catch (JSONException e2) {
            Timber.e(e2);
            return new Intent();
        }
    }

    public ErrorType c() {
        return this.a;
    }

    public APayError(ErrorType errorType, String str, String str2, Throwable th) {
        super(str2, th);
        this.a = errorType;
        this.f2147b = str;
    }
}
