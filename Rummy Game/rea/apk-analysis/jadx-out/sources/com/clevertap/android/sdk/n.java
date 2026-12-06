package com.clevertap.android.sdk;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: compiled from: CleverTapInstanceConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new a();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2586b;
    private String c;
    private ArrayList<String> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2587e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private boolean j;
    private boolean k;
    private String l;
    private boolean m;
    private d0 n;
    private String o;
    private boolean p;
    private String[] q;
    private boolean r;
    private boolean s;

    /* JADX INFO: compiled from: CleverTapInstanceConfig.java */
    class a implements Parcelable.Creator<n> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n createFromParcel(Parcel parcel) {
            return new n(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n[] newArray(int i) {
            return new n[i];
        }
    }

    /* synthetic */ n(Parcel parcel, a aVar) {
        this(parcel);
    }

    protected static n a(Context context, String str, String str2, String str3) {
        return new n(context, str, str2, str3, true);
    }

    protected static n b(String str) {
        try {
            return new n(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private String i(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = Constants.COLON_SEPARATOR + str;
        }
        sb.append(str2);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.a);
        sb.append("]");
        return sb.toString();
    }

    void A() {
        this.h = true;
    }

    String B() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accountId", d());
            jSONObject.put("accountToken", f());
            jSONObject.put("accountRegion", e());
            jSONObject.put("fcmSenderId", k());
            jSONObject.put("analyticsOnly", o());
            jSONObject.put("isDefaultInstance", s());
            jSONObject.put("useGoogleAdId", w());
            jSONObject.put("disableAppLaunchedEvent", t());
            jSONObject.put("personalization", u());
            jSONObject.put("debugLevel", h());
            jSONObject.put("createdPostAppLaunch", r());
            jSONObject.put("sslPinning", v());
            jSONObject.put("backgroundSync", p());
            jSONObject.put("getEnableCustomCleverTapId", j());
            jSONObject.put("packageName", n());
            jSONObject.put("beta", q());
            jSONObject.put("allowedPushTypes", com.clevertap.android.sdk.p0.a.i(this.d));
            return jSONObject.toString();
        } catch (Throwable th) {
            d0.q("Unable to convert config to JSON : ", th.getCause());
            return null;
        }
    }

    public void c(boolean z) {
        this.p = z;
    }

    public String d() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f2586b;
    }

    public String f() {
        return this.c;
    }

    public ArrayList<String> g() {
        return this.d;
    }

    public int h() {
        return this.i;
    }

    public boolean j() {
        return this.k;
    }

    public String k() {
        return this.l;
    }

    public String[] l() {
        return this.q;
    }

    public d0 m() {
        if (this.n == null) {
            this.n = new d0(this.i);
        }
        return this.n;
    }

    public String n() {
        return this.o;
    }

    public boolean o() {
        return this.f2587e;
    }

    public boolean p() {
        return this.f;
    }

    public boolean q() {
        return this.g;
    }

    public boolean r() {
        return this.h;
    }

    public boolean s() {
        return this.m;
    }

    boolean t() {
        return this.j;
    }

    boolean u() {
        return this.p;
    }

    public boolean v() {
        return this.r;
    }

    boolean w() {
        return this.s;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.c);
        parcel.writeString(this.f2586b);
        parcel.writeByte(this.f2587e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.i);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeString(this.l);
        parcel.writeString(this.o);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeList(this.d);
        parcel.writeStringArray(this.q);
    }

    public void y(String str, String str2) {
        this.n.s(i(str), str2);
    }

    public void z(String str, String str2, Throwable th) {
        this.n.t(i(str), str2, th);
    }

    n(n nVar) {
        this.d = com.clevertap.android.sdk.pushnotification.j.b();
        this.q = q.d;
        this.a = nVar.a;
        this.c = nVar.c;
        this.f2586b = nVar.f2586b;
        this.m = nVar.m;
        this.f2587e = nVar.f2587e;
        this.p = nVar.p;
        this.i = nVar.i;
        this.n = nVar.n;
        this.s = nVar.s;
        this.j = nVar.j;
        this.h = nVar.h;
        this.r = nVar.r;
        this.f = nVar.f;
        this.k = nVar.k;
        this.l = nVar.l;
        this.o = nVar.o;
        this.g = nVar.g;
        this.d = nVar.d;
        this.q = nVar.q;
    }

    private n(Context context, String str, String str2, String str3, boolean z) {
        this.d = com.clevertap.android.sdk.pushnotification.j.b();
        this.q = q.d;
        this.a = str;
        this.c = str2;
        this.f2586b = str3;
        this.m = z;
        this.f2587e = false;
        this.p = true;
        int iIntValue = CleverTapAPI.LogLevel.INFO.intValue();
        this.i = iIntValue;
        this.n = new d0(iIntValue);
        this.h = false;
        e0 e0VarH = e0.h(context);
        this.s = e0VarH.t();
        this.j = e0VarH.o();
        this.r = e0VarH.q();
        this.f = e0VarH.p();
        this.l = e0VarH.g();
        this.o = e0VarH.k();
        this.k = e0VarH.s();
        this.g = e0VarH.b();
        if (this.m) {
            this.q = e0VarH.l();
            y("ON_USER_LOGIN", "Setting Profile Keys from Manifest: " + Arrays.toString(this.q));
        }
    }

    private n(String str) throws Throwable {
        this.d = com.clevertap.android.sdk.pushnotification.j.b();
        this.q = q.d;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("accountId")) {
                this.a = jSONObject.getString("accountId");
            }
            if (jSONObject.has("accountToken")) {
                this.c = jSONObject.getString("accountToken");
            }
            if (jSONObject.has("accountRegion")) {
                this.f2586b = jSONObject.getString("accountRegion");
            }
            if (jSONObject.has("analyticsOnly")) {
                this.f2587e = jSONObject.getBoolean("analyticsOnly");
            }
            if (jSONObject.has("isDefaultInstance")) {
                this.m = jSONObject.getBoolean("isDefaultInstance");
            }
            if (jSONObject.has("useGoogleAdId")) {
                this.s = jSONObject.getBoolean("useGoogleAdId");
            }
            if (jSONObject.has("disableAppLaunchedEvent")) {
                this.j = jSONObject.getBoolean("disableAppLaunchedEvent");
            }
            if (jSONObject.has("personalization")) {
                this.p = jSONObject.getBoolean("personalization");
            }
            if (jSONObject.has("debugLevel")) {
                this.i = jSONObject.getInt("debugLevel");
            }
            this.n = new d0(this.i);
            if (jSONObject.has("packageName")) {
                this.o = jSONObject.getString("packageName");
            }
            if (jSONObject.has("createdPostAppLaunch")) {
                this.h = jSONObject.getBoolean("createdPostAppLaunch");
            }
            if (jSONObject.has("sslPinning")) {
                this.r = jSONObject.getBoolean("sslPinning");
            }
            if (jSONObject.has("backgroundSync")) {
                this.f = jSONObject.getBoolean("backgroundSync");
            }
            if (jSONObject.has("getEnableCustomCleverTapId")) {
                this.k = jSONObject.getBoolean("getEnableCustomCleverTapId");
            }
            if (jSONObject.has("fcmSenderId")) {
                this.l = jSONObject.getString("fcmSenderId");
            }
            if (jSONObject.has("beta")) {
                this.g = jSONObject.getBoolean("beta");
            }
            if (jSONObject.has("allowedPushTypes")) {
                this.d = com.clevertap.android.sdk.p0.a.l(jSONObject.getJSONArray("allowedPushTypes"));
            }
            if (jSONObject.has("identityTypes")) {
                this.q = (String[]) com.clevertap.android.sdk.p0.a.h(jSONObject.getJSONArray("identityTypes"));
            }
        } catch (Throwable th) {
            d0.q("Error constructing CleverTapInstanceConfig from JSON: " + str + ": ", th.getCause());
            throw th;
        }
    }

    private n(Parcel parcel) {
        this.d = com.clevertap.android.sdk.pushnotification.j.b();
        this.q = q.d;
        this.a = parcel.readString();
        this.c = parcel.readString();
        this.f2586b = parcel.readString();
        this.f2587e = parcel.readByte() != 0;
        this.m = parcel.readByte() != 0;
        this.s = parcel.readByte() != 0;
        this.j = parcel.readByte() != 0;
        this.p = parcel.readByte() != 0;
        this.i = parcel.readInt();
        this.h = parcel.readByte() != 0;
        this.r = parcel.readByte() != 0;
        this.f = parcel.readByte() != 0;
        this.k = parcel.readByte() != 0;
        this.l = parcel.readString();
        this.o = parcel.readString();
        this.n = new d0(this.i);
        this.g = parcel.readByte() != 0;
        ArrayList<String> arrayList = new ArrayList<>();
        this.d = arrayList;
        parcel.readList(arrayList, String.class.getClassLoader());
        this.q = parcel.createStringArray();
    }
}
