package com.clevertap.android.sdk.displayunits.c;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.displayunits.CTDisplayUnitType;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CleverTapDisplayUnit.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0144a();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<b> f2479b;
    private HashMap<String, String> c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f2480e;
    private CTDisplayUnitType f;
    private String g;

    /* JADX INFO: renamed from: com.clevertap.android.sdk.displayunits.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CleverTapDisplayUnit.java */
    class C0144a implements Parcelable.Creator<a> {
        C0144a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    /* synthetic */ a(Parcel parcel, C0144a c0144a) {
        this(parcel);
    }

    public static a f(JSONObject jSONObject) {
        try {
            String string = jSONObject.has("wzrk_id") ? jSONObject.getString("wzrk_id") : "0_0";
            CTDisplayUnitType cTDisplayUnitTypeType = jSONObject.has("type") ? CTDisplayUnitType.type(jSONObject.getString("type")) : null;
            String string2 = jSONObject.has("bg") ? jSONObject.getString("bg") : "";
            JSONArray jSONArray = jSONObject.has("content") ? jSONObject.getJSONArray("content") : null;
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    b bVarB = b.b(jSONArray.getJSONObject(i));
                    if (TextUtils.isEmpty(bVarB.a())) {
                        arrayList.add(bVarB);
                    }
                }
            }
            return new a(jSONObject, string, cTDisplayUnitTypeType, string2, arrayList, jSONObject.has("custom_kv") ? jSONObject.getJSONObject("custom_kv") : null, null);
        } catch (Exception e2) {
            d0.b("DisplayUnit : ", "Unable to init CleverTapDisplayUnit with JSON - " + e2.getLocalizedMessage());
            return new a(null, "", null, null, null, null, "Error Creating Display Unit from JSON : " + e2.getLocalizedMessage());
        }
    }

    public String a() {
        return this.d;
    }

    public JSONObject b() {
        return this.f2480e;
    }

    HashMap<String, String> c(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    HashMap<String, String> map = null;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObject.getString(next);
                        if (!TextUtils.isEmpty(next)) {
                            if (map == null) {
                                map = new HashMap<>();
                            }
                            map.put(next, string);
                        }
                    }
                    return map;
                }
            } catch (Exception e2) {
                d0.b("DisplayUnit : ", "Error in getting Key Value Pairs " + e2.getLocalizedMessage());
            }
        }
        return null;
    }

    public String d() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONObject e() {
        try {
            if (this.f2480e == null) {
                return null;
            }
            Iterator<String> itKeys = this.f2480e.keys();
            JSONObject jSONObject = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next.startsWith("wzrk_")) {
                    jSONObject.put(next, this.f2480e.get(next));
                }
            }
            return jSONObject;
        } catch (Exception e2) {
            d0.b("DisplayUnit : ", "Error in getting WiZRK fields " + e2.getLocalizedMessage());
            return null;
        }
    }

    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(" Unit id- ");
            sb.append(this.g);
            sb.append(", Type- ");
            sb.append(this.f != null ? this.f.toString() : null);
            sb.append(", bgColor- ");
            sb.append(this.a);
            if (this.f2479b != null && !this.f2479b.isEmpty()) {
                for (int i = 0; i < this.f2479b.size(); i++) {
                    b bVar = this.f2479b.get(i);
                    if (bVar != null) {
                        sb.append(", Content Item:");
                        sb.append(i);
                        sb.append(" ");
                        sb.append(bVar.toString());
                        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    }
                }
            }
            if (this.c != null) {
                sb.append(", Custom KV:");
                sb.append(this.c);
            }
            sb.append(", JSON -");
            sb.append(this.f2480e);
            sb.append(", Error-");
            sb.append(this.d);
            sb.append(" ]");
            return sb.toString();
        } catch (Exception e2) {
            d0.b("DisplayUnit : ", "Exception in toString:" + e2);
            return super.toString();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.g);
        parcel.writeValue(this.f);
        parcel.writeString(this.a);
        if (this.f2479b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeList(this.f2479b);
        }
        parcel.writeMap(this.c);
        if (this.f2480e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.f2480e.toString());
        }
        parcel.writeString(this.d);
    }

    private a(JSONObject jSONObject, String str, CTDisplayUnitType cTDisplayUnitType, String str2, ArrayList<b> arrayList, JSONObject jSONObject2, String str3) {
        this.f2480e = jSONObject;
        this.g = str;
        this.f = cTDisplayUnitType;
        this.a = str2;
        this.f2479b = arrayList;
        this.c = c(jSONObject2);
        this.d = str3;
    }

    private a(Parcel parcel) {
        try {
            this.g = parcel.readString();
            this.f = (CTDisplayUnitType) parcel.readValue(CTDisplayUnitType.class.getClassLoader());
            this.a = parcel.readString();
            JSONObject jSONObject = null;
            if (parcel.readByte() == 1) {
                ArrayList<b> arrayList = new ArrayList<>();
                this.f2479b = arrayList;
                parcel.readList(arrayList, b.class.getClassLoader());
            } else {
                this.f2479b = null;
            }
            this.c = parcel.readHashMap(null);
            if (parcel.readByte() != 0) {
                jSONObject = new JSONObject(parcel.readString());
            }
            this.f2480e = jSONObject;
            this.d = parcel.readString();
        } catch (Exception e2) {
            String str = "Error Creating Display Unit from parcel : " + e2.getLocalizedMessage();
            this.d = str;
            d0.b("DisplayUnit : ", str);
        }
    }
}
