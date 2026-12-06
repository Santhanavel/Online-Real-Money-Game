package com.clevertap.android.sdk.inbox;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.clevertap.android.sdk.d0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTInboxMessageContent.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new a();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2565b;
    private Boolean c;
    private Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2566e;
    private JSONArray f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;

    /* JADX INFO: compiled from: CTInboxMessageContent.java */
    class a implements Parcelable.Creator<k> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i) {
            return new k[i];
        }
    }

    k() {
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.f2565b;
    }

    public String c() {
        return this.f2566e;
    }

    public String d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.has("bg") ? jSONObject.getString("bg") : "";
        } catch (JSONException e2) {
            d0.n("Unable to get Link Text Color with JSON - " + e2.getLocalizedMessage());
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.has("color") ? jSONObject.getString("color") : "";
        } catch (JSONException e2) {
            d0.n("Unable to get Link Text Color with JSON - " + e2.getLocalizedMessage());
            return null;
        }
    }

    public String f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        try {
            JSONObject jSONObject2 = jSONObject.has("copyText") ? jSONObject.getJSONObject("copyText") : null;
            return (jSONObject2 == null || !jSONObject2.has("text")) ? "" : jSONObject2.getString("text");
        } catch (JSONException e2) {
            d0.n("Unable to get Link Text with JSON - " + e2.getLocalizedMessage());
            return "";
        }
    }

    public HashMap<String, String> g(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("kv")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("kv");
                Iterator<String> itKeys = jSONObject2.keys();
                HashMap<String, String> map = new HashMap<>();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject2.getString(next);
                    if (!TextUtils.isEmpty(next)) {
                        map.put(next, string);
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            } catch (JSONException e2) {
                d0.n("Unable to get Link Key Value with JSON - " + e2.getLocalizedMessage());
            }
        }
        return null;
    }

    public String h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.has("text") ? jSONObject.getString("text") : "";
        } catch (JSONException e2) {
            d0.n("Unable to get Link Text with JSON - " + e2.getLocalizedMessage());
            return null;
        }
    }

    public String i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.has(PaymentConstants.URL) ? jSONObject.getJSONObject(PaymentConstants.URL) : null;
            if (jSONObject2 == null) {
                return null;
            }
            JSONObject jSONObject3 = jSONObject2.has(PaymentConstants.SubCategory.LifeCycle.ANDROID) ? jSONObject2.getJSONObject(PaymentConstants.SubCategory.LifeCycle.ANDROID) : null;
            return (jSONObject3 == null || !jSONObject3.has("text")) ? "" : jSONObject3.getString("text");
        } catch (JSONException e2) {
            d0.n("Unable to get Link URL with JSON - " + e2.getLocalizedMessage());
            return null;
        }
    }

    public JSONArray j() {
        return this.f;
    }

    public String k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.has("type") ? jSONObject.getString("type") : "";
        } catch (JSONException e2) {
            d0.n("Unable to get Link Type with JSON - " + e2.getLocalizedMessage());
            return null;
        }
    }

    public String l() {
        return this.g;
    }

    public String m() {
        return this.h;
    }

    public String n() {
        return this.i;
    }

    public String o() {
        return this.j;
    }

    public String p() {
        return this.k;
    }

    public String q() {
        return this.l;
    }

    k r(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.has("title") ? jSONObject.getJSONObject("title") : null;
            if (jSONObject2 != null) {
                this.k = jSONObject2.has("text") ? jSONObject2.getString("text") : "";
                this.l = jSONObject2.has("color") ? jSONObject2.getString("color") : "";
            }
            JSONObject jSONObject3 = jSONObject.has("message") ? jSONObject.getJSONObject("message") : null;
            if (jSONObject3 != null) {
                this.h = jSONObject3.has("text") ? jSONObject3.getString("text") : "";
                this.i = jSONObject3.has("color") ? jSONObject3.getString("color") : "";
            }
            JSONObject jSONObject4 = jSONObject.has("icon") ? jSONObject.getJSONObject("icon") : null;
            if (jSONObject4 != null) {
                this.f2566e = jSONObject4.has(PaymentConstants.URL) ? jSONObject4.getString(PaymentConstants.URL) : "";
            }
            JSONObject jSONObject5 = jSONObject.has("media") ? jSONObject.getJSONObject("media") : null;
            if (jSONObject5 != null) {
                this.g = jSONObject5.has(PaymentConstants.URL) ? jSONObject5.getString(PaymentConstants.URL) : "";
                this.f2565b = jSONObject5.has("content_type") ? jSONObject5.getString("content_type") : "";
                this.j = jSONObject5.has("poster") ? jSONObject5.getString("poster") : "";
            }
            JSONObject jSONObject6 = jSONObject.has(PaymentConstants.LogCategory.ACTION) ? jSONObject.getJSONObject(PaymentConstants.LogCategory.ACTION) : null;
            if (jSONObject6 != null) {
                boolean z = true;
                this.d = Boolean.valueOf(jSONObject6.has("hasUrl") && jSONObject6.getBoolean("hasUrl"));
                if (!jSONObject6.has("hasLinks") || !jSONObject6.getBoolean("hasLinks")) {
                    z = false;
                }
                this.c = Boolean.valueOf(z);
                JSONObject jSONObject7 = jSONObject6.has(PaymentConstants.URL) ? jSONObject6.getJSONObject(PaymentConstants.URL) : null;
                if (jSONObject7 != null && this.d.booleanValue()) {
                    JSONObject jSONObject8 = jSONObject7.has(PaymentConstants.SubCategory.LifeCycle.ANDROID) ? jSONObject7.getJSONObject(PaymentConstants.SubCategory.LifeCycle.ANDROID) : null;
                    if (jSONObject8 != null) {
                        this.a = jSONObject8.has("text") ? jSONObject8.getString("text") : "";
                    }
                }
                if (jSONObject7 != null && this.c.booleanValue()) {
                    this.f = jSONObject6.has("links") ? jSONObject6.getJSONArray("links") : null;
                }
            }
        } catch (JSONException e2) {
            d0.n("Unable to init CTInboxMessageContent with JSON - " + e2.getLocalizedMessage());
        }
        return this;
    }

    public boolean s() {
        String strB = b();
        return (strB == null || this.g == null || !strB.startsWith("audio")) ? false : true;
    }

    public boolean t() {
        String strB = b();
        return (strB == null || this.g == null || !strB.equals("image/gif")) ? false : true;
    }

    public boolean u() {
        String strB = b();
        return (strB == null || this.g == null || !strB.startsWith("image") || strB.equals("image/gif")) ? false : true;
    }

    public boolean v() {
        String strB = b();
        return (strB == null || this.g == null || !strB.startsWith("video")) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.g);
        parcel.writeByte(this.d.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeString(this.a);
        parcel.writeString(this.f2566e);
        if (this.f == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.f.toString());
        }
        parcel.writeString(this.f2565b);
        parcel.writeString(this.j);
    }

    protected k(Parcel parcel) {
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.g = parcel.readString();
        this.d = Boolean.valueOf(parcel.readByte() != 0);
        this.c = Boolean.valueOf(parcel.readByte() != 0);
        this.a = parcel.readString();
        this.f2566e = parcel.readString();
        try {
            this.f = parcel.readByte() == 0 ? null : new JSONArray(parcel.readString());
        } catch (JSONException e2) {
            d0.n("Unable to init CTInboxMessageContent with Parcel - " + e2.getLocalizedMessage());
        }
        this.f2565b = parcel.readString();
        this.j = parcel.readString();
    }
}
