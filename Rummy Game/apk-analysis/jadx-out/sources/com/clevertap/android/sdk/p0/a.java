package com.clevertap.android.sdk.p0;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.db.DBAdapter;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.inbox.i;
import com.clevertap.android.sdk.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTJsonConverter.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static JSONObject a(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String string = bundle.getString("wzrk_adunit");
        d0.n("Received Display Unit via push payload: " + string);
        JSONArray jSONArray = new JSONArray();
        jSONObject.put("adUnit_notifs", jSONArray);
        jSONArray.put(new JSONObject(string));
        return jSONObject;
    }

    public static JSONObject b(u uVar, Location location, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Build", uVar.s() + "");
        jSONObject.put("Version", uVar.P());
        jSONObject.put("OS Version", uVar.M());
        jSONObject.put("SDK Version", uVar.N());
        if (location != null) {
            jSONObject.put("Latitude", location.getLatitude());
            jSONObject.put("Longitude", location.getLongitude());
        }
        if (uVar.E() != null) {
            String str = "GoogleAdID";
            if (z2) {
                str = "mt_GoogleAdID";
            }
            jSONObject.put(str, uVar.E());
            jSONObject.put("GoogleAdIDLimit", uVar.U());
        }
        try {
            jSONObject.put("Make", uVar.H());
            jSONObject.put("Model", uVar.I());
            jSONObject.put("Carrier", uVar.t());
            jSONObject.put("useIP", z);
            jSONObject.put("OS", uVar.L());
            jSONObject.put("wdt", uVar.Q());
            jSONObject.put("hgt", uVar.F());
            jSONObject.put("dpi", uVar.x());
            jSONObject.put("dt", u.B(uVar.v()));
            if (Build.VERSION.SDK_INT >= 28) {
                jSONObject.put("abckt", uVar.n());
            }
            if (uVar.G() != null) {
                jSONObject.put("lib", uVar.G());
            }
            if (!TextUtils.isEmpty(e0.h(uVar.v()).g())) {
                jSONObject.put("fcmsid", true);
            }
            String strW = uVar.w();
            if (strW != null && !strW.equals("")) {
                jSONObject.put("cc", strW);
            }
            if (z) {
                Boolean boolV = uVar.V();
                if (boolV != null) {
                    jSONObject.put("wifi", boolV);
                }
                Boolean boolS = uVar.S();
                if (boolS != null) {
                    jSONObject.put("BluetoothEnabled", boolS);
                }
                String strR = uVar.r();
                if (strR != null) {
                    jSONObject.put("BluetoothVersion", strR);
                }
                String strJ = uVar.J();
                if (strJ != null) {
                    jSONObject.put("Radio", strJ);
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static JSONObject c(com.clevertap.android.sdk.validation.b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("c", bVar.a());
            jSONObject.put("d", bVar.b());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static JSONArray d(DBAdapter dBAdapter) {
        String[] strArrA = dBAdapter.A();
        JSONArray jSONArray = new JSONArray();
        for (String str : strArrA) {
            d0.n("RTL IDs -" + str);
            jSONArray.put(str);
        }
        return jSONArray;
    }

    public static JSONObject e(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                JSONObject jSONObjectE = e((Bundle) obj);
                Iterator<String> itKeys = jSONObjectE.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectE.get(next));
                }
            } else if (str.startsWith("wzrk_")) {
                jSONObject.put(str, bundle.get(str));
            }
        }
        return jSONObject;
    }

    public static JSONObject f(com.clevertap.android.sdk.inapp.u uVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectS = uVar.s();
        Iterator<String> itKeys = jSONObjectS.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.startsWith("wzrk_")) {
                jSONObject.put(next, jSONObjectS.get(next));
            }
        }
        return jSONObject;
    }

    public static JSONObject g(i iVar) {
        return iVar.j();
    }

    public static <T> Object[] h(JSONArray jSONArray) {
        Object[] objArr = new Object[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                objArr[i] = jSONArray.get(i);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return objArr;
    }

    public static JSONArray i(List<?> list) {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj != null) {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public static JSONObject j(String str, d0 d0Var, String str2) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                d0Var.s(str2, "Error reading guid cache: " + th.toString());
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    public static String k(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList<?> l(JSONArray jSONArray) {
        ArrayList<?> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(jSONArray.get(i));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }
}
