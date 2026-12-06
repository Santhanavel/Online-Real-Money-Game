package com.clevertap.android.sdk.inapp;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTInAppNotificationButton.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new a();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2534b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2535e;
    private JSONObject f;
    private HashMap<String, String> g;
    private String h;
    private String i;

    /* JADX INFO: compiled from: CTInAppNotificationButton.java */
    class a implements Parcelable.Creator<v> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v createFromParcel(Parcel parcel) {
            return new v(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public v[] newArray(int i) {
            return new v[i];
        }
    }

    v() {
    }

    private boolean j(JSONObject jSONObject) throws JSONException {
        return jSONObject != null && jSONObject.has("type") && "kv".equalsIgnoreCase(jSONObject.getString("type")) && jSONObject.has("kv");
    }

    public String a() {
        return this.a;
    }

    String b() {
        return this.f2534b;
    }

    String c() {
        return this.c;
    }

    String d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    String e() {
        return this.f2535e;
    }

    public HashMap<String, String> f() {
        return this.g;
    }

    public String g() {
        return this.h;
    }

    String h() {
        return this.i;
    }

    v i(JSONObject jSONObject) {
        JSONObject jSONObject2;
        Iterator<String> itKeys;
        try {
            this.f = jSONObject;
            this.h = jSONObject.has("text") ? jSONObject.getString("text") : "";
            this.i = jSONObject.has("color") ? jSONObject.getString("color") : "#0000FF";
            this.f2534b = jSONObject.has("bg") ? jSONObject.getString("bg") : "#FFFFFF";
            this.c = jSONObject.has("border") ? jSONObject.getString("border") : "#FFFFFF";
            this.d = jSONObject.has("radius") ? jSONObject.getString("radius") : "";
            JSONObject jSONObject3 = jSONObject.has("actions") ? jSONObject.getJSONObject("actions") : null;
            if (jSONObject3 != null) {
                String string = jSONObject3.has(PaymentConstants.SubCategory.LifeCycle.ANDROID) ? jSONObject3.getString(PaymentConstants.SubCategory.LifeCycle.ANDROID) : "";
                if (!string.isEmpty()) {
                    this.a = string;
                }
            }
            if (j(jSONObject3) && (jSONObject2 = jSONObject3.getJSONObject("kv")) != null && (itKeys = jSONObject2.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string2 = jSONObject2.getString(next);
                    if (!TextUtils.isEmpty(next)) {
                        if (this.g == null) {
                            this.g = new HashMap<>();
                        }
                        this.g.put(next, string2);
                    }
                }
            }
        } catch (JSONException unused) {
            this.f2535e = "Invalid JSON";
        }
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.f2534b);
        parcel.writeString(this.a);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        if (this.f == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.f.toString());
        }
        parcel.writeString(this.f2535e);
        parcel.writeMap(this.g);
    }

    protected v(Parcel parcel) {
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.f2534b = parcel.readString();
        this.a = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        try {
            this.f = parcel.readByte() == 0 ? null : new JSONObject(parcel.readString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.f2535e = parcel.readString();
        this.g = parcel.readHashMap(null);
    }
}
