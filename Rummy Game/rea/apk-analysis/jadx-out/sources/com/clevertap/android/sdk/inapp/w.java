package com.clevertap.android.sdk.inapp;

import android.os.Parcel;
import android.os.Parcelable;
import com.clevertap.android.sdk.d0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTInAppNotificationMedia.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements Parcelable {
    public static final Parcelable.Creator<w> CREATOR = new a();
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2536b;
    private String c;
    private String d;

    /* JADX INFO: compiled from: CTInAppNotificationMedia.java */
    class a implements Parcelable.Creator<w> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w createFromParcel(Parcel parcel) {
            return new w(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public w[] newArray(int i) {
            return new w[i];
        }
    }

    /* synthetic */ w(Parcel parcel, a aVar) {
        this(parcel);
    }

    String a() {
        return this.f2536b;
    }

    String b() {
        return this.c;
    }

    String c() {
        return this.d;
    }

    public int d() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    w e(JSONObject jSONObject, int i) {
        this.a = i;
        try {
            this.c = jSONObject.has("content_type") ? jSONObject.getString("content_type") : "";
            String string = jSONObject.has(PaymentConstants.URL) ? jSONObject.getString(PaymentConstants.URL) : "";
            if (!string.isEmpty()) {
                if (this.c.startsWith("image")) {
                    this.d = string;
                    if (jSONObject.has("key")) {
                        this.f2536b = UUID.randomUUID().toString() + jSONObject.getString("key");
                    } else {
                        this.f2536b = UUID.randomUUID().toString();
                    }
                } else {
                    this.d = string;
                }
            }
        } catch (JSONException e2) {
            d0.n("Error parsing Media JSONObject - " + e2.getLocalizedMessage());
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this;
    }

    boolean f() {
        String strB = b();
        return (strB == null || this.d == null || !strB.startsWith("audio")) ? false : true;
    }

    boolean g() {
        String strB = b();
        return (strB == null || this.d == null || !strB.equals("image/gif")) ? false : true;
    }

    boolean h() {
        String strB = b();
        return (strB == null || this.d == null || !strB.startsWith("image") || strB.equals("image/gif")) ? false : true;
    }

    boolean i() {
        String strB = b();
        return (strB == null || this.d == null || !strB.startsWith("video")) ? false : true;
    }

    void j(String str) {
        this.d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.d);
        parcel.writeString(this.c);
        parcel.writeString(this.f2536b);
        parcel.writeInt(this.a);
    }

    w() {
    }

    private w(Parcel parcel) {
        this.d = parcel.readString();
        this.c = parcel.readString();
        this.f2536b = parcel.readString();
        this.a = parcel.readInt();
    }
}
