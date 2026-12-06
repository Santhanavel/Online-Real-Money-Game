package com.clevertap.android.sdk.displayunits.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.clevertap.android.sdk.d0;
import in.juspay.hypersdk.core.PaymentConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: CleverTapDisplayUnitContent.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2481b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2482e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    /* JADX INFO: compiled from: CleverTapDisplayUnitContent.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    static b b(JSONObject jSONObject) {
        String str;
        String string;
        String str2;
        String string2;
        String string3;
        String str3;
        String str4;
        String string4;
        try {
            JSONObject jSONObject2 = jSONObject.has("title") ? jSONObject.getJSONObject("title") : null;
            String string5 = "";
            if (jSONObject2 != null) {
                String string6 = jSONObject2.has("text") ? jSONObject2.getString("text") : "";
                string = jSONObject2.has("color") ? jSONObject2.getString("color") : "";
                str = string6;
            } else {
                str = "";
                string = str;
            }
            JSONObject jSONObject3 = jSONObject.has("message") ? jSONObject.getJSONObject("message") : null;
            if (jSONObject3 != null) {
                String string7 = jSONObject3.has("text") ? jSONObject3.getString("text") : "";
                string2 = jSONObject3.has("color") ? jSONObject3.getString("color") : "";
                str2 = string7;
            } else {
                str2 = "";
                string2 = str2;
            }
            JSONObject jSONObject4 = jSONObject.has("icon") ? jSONObject.getJSONObject("icon") : null;
            if (jSONObject4 != null) {
                string3 = jSONObject4.has(PaymentConstants.URL) ? jSONObject4.getString(PaymentConstants.URL) : "";
            } else {
                string3 = "";
            }
            JSONObject jSONObject5 = jSONObject.has("media") ? jSONObject.getJSONObject("media") : null;
            if (jSONObject5 != null) {
                String string8 = jSONObject5.has(PaymentConstants.URL) ? jSONObject5.getString(PaymentConstants.URL) : "";
                String string9 = jSONObject5.has("content_type") ? jSONObject5.getString("content_type") : "";
                string4 = jSONObject5.has("poster") ? jSONObject5.getString("poster") : "";
                str4 = string9;
                str3 = string8;
            } else {
                str3 = "";
                str4 = str3;
                string4 = str4;
            }
            JSONObject jSONObject6 = jSONObject.has(PaymentConstants.LogCategory.ACTION) ? jSONObject.getJSONObject(PaymentConstants.LogCategory.ACTION) : null;
            if (jSONObject6 != null) {
                JSONObject jSONObject7 = jSONObject6.has(PaymentConstants.URL) ? jSONObject6.getJSONObject(PaymentConstants.URL) : null;
                if (jSONObject7 != null) {
                    JSONObject jSONObject8 = jSONObject7.has(PaymentConstants.SubCategory.LifeCycle.ANDROID) ? jSONObject7.getJSONObject(PaymentConstants.SubCategory.LifeCycle.ANDROID) : null;
                    if (jSONObject8 != null && jSONObject8.has("text")) {
                        string5 = jSONObject8.getString("text");
                    }
                }
            }
            return new b(str, string, str2, string2, string3, str3, str4, string4, string5, null);
        } catch (Exception e2) {
            d0.b("DisplayUnit : ", "Unable to init CleverTapDisplayUnitContent with JSON - " + e2.getLocalizedMessage());
            return new b("", "", "", "", "", "", "", "", "", "Error Creating DisplayUnit Content from JSON : " + e2.getLocalizedMessage());
        }
    }

    public String a() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[ title:" + this.i + ", titleColor:" + this.j + " message:" + this.f + ", messageColor:" + this.g + ", media:" + this.f2482e + ", contentType:" + this.f2481b + ", posterUrl:" + this.h + ", actionUrl:" + this.a + ", icon:" + this.d + ", error:" + this.c + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.d);
        parcel.writeString(this.f2482e);
        parcel.writeString(this.f2481b);
        parcel.writeString(this.h);
        parcel.writeString(this.a);
        parcel.writeString(this.c);
    }

    private b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.i = str;
        this.j = str2;
        this.f = str3;
        this.g = str4;
        this.d = str5;
        this.f2482e = str6;
        this.f2481b = str7;
        this.h = str8;
        this.a = str9;
        this.c = str10;
    }

    private b(Parcel parcel) {
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.d = parcel.readString();
        this.f2482e = parcel.readString();
        this.f2481b = parcel.readString();
        this.h = parcel.readString();
        this.a = parcel.readString();
        this.c = parcel.readString();
    }
}
