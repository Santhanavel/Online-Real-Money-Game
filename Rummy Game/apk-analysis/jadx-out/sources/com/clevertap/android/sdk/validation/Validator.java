package com.clevertap.android.sdk.validation;

import com.clevertap.android.sdk.d0;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Validator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f2656b = {".", Constants.COLON_SEPARATOR, "$", "'", "\"", "\\"};
    private static final String[] c = {".", Constants.COLON_SEPARATOR, "$", "'", "\"", "\\"};
    private static final String[] d = {"'", "\"", "\\"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f2657e = {"Stayed", "Notification Clicked", "Notification Viewed", "UTM Visited", "Notification Sent", "App Launched", "wzrk_d", "App Uninstalled", "Notification Bounced", "Geocluster Entered", "Geocluster Exited"};
    private ArrayList<String> a;

    private enum RestrictedMultiValueFields {
        Name,
        Email,
        Education,
        Married,
        DOB,
        Gender,
        Phone,
        Age,
        FBID,
        GPID,
        Birthday
    }

    public enum ValidationContext {
        Profile,
        Event
    }

    private b a(String str, JSONArray jSONArray, JSONArray jSONArray2, boolean z, b bVar) {
        if (jSONArray == null) {
            bVar.f(null);
            return bVar;
        }
        if (jSONArray2 == null) {
            bVar.f(jSONArray);
            return bVar;
        }
        JSONArray jSONArray3 = new JSONArray();
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        int length2 = jSONArray2.length();
        BitSet bitSet = z ? null : new BitSet(length + length2);
        int iK = k(jSONArray2, hashSet, bitSet, length);
        int iK2 = (z || hashSet.size() >= 100) ? 0 : k(jSONArray, hashSet, bitSet, 0);
        for (int i = iK2; i < length; i++) {
            if (z) {
                try {
                    String str2 = (String) jSONArray.get(i);
                    if (!hashSet.contains(str2)) {
                        jSONArray3.put(str2);
                    }
                } catch (Throwable unused) {
                }
            } else if (!bitSet.get(i)) {
                jSONArray3.put(jSONArray.get(i));
            }
        }
        if (!z && jSONArray3.length() < 100) {
            for (int i2 = iK; i2 < length2; i2++) {
                try {
                    if (!bitSet.get(i2 + length)) {
                        jSONArray3.put(jSONArray2.get(i2));
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        if (iK > 0 || iK2 > 0) {
            b bVarB = c.b(521, 12, str, "100");
            bVar.d(bVarB.a());
            bVar.e(bVarB.b());
        }
        bVar.f(jSONArray3);
        return bVar;
    }

    private ArrayList<String> g() {
        return this.a;
    }

    private int k(JSONArray jSONArray, Set<String> set, BitSet bitSet, int i) {
        if (jSONArray == null) {
            return 0;
        }
        for (int length = jSONArray.length() - 1; length >= 0; length--) {
            try {
                Object obj = jSONArray.get(length);
                String string = obj != null ? obj.toString() : null;
                if (bitSet == null) {
                    if (string != null) {
                        set.add(string);
                    }
                } else if (string == null || set.contains(string)) {
                    bitSet.set(length + i, true);
                } else {
                    set.add(string);
                    if (set.size() == 100) {
                        return length;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public b b(String str) {
        b bVar = new b();
        String strTrim = str.trim();
        for (String str2 : f2656b) {
            strTrim = strTrim.replace(str2, "");
        }
        if (strTrim.length() > 512) {
            strTrim = strTrim.substring(0, 511);
            b bVarB = c.b(510, 11, strTrim.trim(), "512");
            bVar.e(bVarB.b());
            bVar.d(bVarB.a());
        }
        bVar.f(strTrim.trim());
        return bVar;
    }

    public b c(String str) {
        b bVarE = e(str);
        String str2 = (String) bVarE.c();
        try {
            if (RestrictedMultiValueFields.valueOf(str2) != null) {
                b bVarB = c.b(523, 24, str2);
                bVarE.e(bVarB.b());
                bVarE.d(bVarB.a());
                bVarE.f(null);
            }
        } catch (Throwable unused) {
        }
        return bVarE;
    }

    public b d(String str) {
        b bVar = new b();
        String lowerCase = str.trim().toLowerCase();
        for (String str2 : d) {
            lowerCase = lowerCase.replace(str2, "");
        }
        try {
            if (lowerCase.length() > 512) {
                lowerCase = lowerCase.substring(0, 511);
                b bVarB = c.b(521, 11, lowerCase, "512");
                bVar.e(bVarB.b());
                bVar.d(bVarB.a());
            }
        } catch (Exception unused) {
        }
        bVar.f(lowerCase);
        return bVar;
    }

    public b e(String str) {
        b bVar = new b();
        String strTrim = str.trim();
        for (String str2 : c) {
            strTrim = strTrim.replace(str2, "");
        }
        if (strTrim.length() > 120) {
            strTrim = strTrim.substring(0, 119);
            b bVarB = c.b(520, 11, strTrim.trim(), "120");
            bVar.e(bVarB.b());
            bVar.d(bVarB.a());
        }
        bVar.f(strTrim.trim());
        return bVar;
    }

    public b f(Object obj, ValidationContext validationContext) throws IllegalArgumentException {
        b bVar = new b();
        if ((obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Boolean) || (obj instanceof Double) || (obj instanceof Long)) {
            bVar.f(obj);
            return bVar;
        }
        if ((obj instanceof String) || (obj instanceof Character)) {
            String strTrim = (obj instanceof Character ? String.valueOf(obj) : (String) obj).trim();
            for (String str : d) {
                strTrim = strTrim.replace(str, "");
            }
            try {
                if (strTrim.length() > 512) {
                    strTrim = strTrim.substring(0, 511);
                    b bVarB = c.b(521, 11, strTrim.trim(), "512");
                    bVar.e(bVarB.b());
                    bVar.d(bVarB.a());
                }
            } catch (Exception unused) {
            }
            bVar.f(strTrim.trim());
            return bVar;
        }
        if (obj instanceof Date) {
            bVar.f("$D_" + (((Date) obj).getTime() / 1000));
            return bVar;
        }
        boolean z = obj instanceof String[];
        if ((!z && !(obj instanceof ArrayList)) || !validationContext.equals(ValidationContext.Profile)) {
            throw new IllegalArgumentException("Not a String, Boolean, Long, Integer, Float, Double, or Date");
        }
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        String[] strArr = z ? (String[]) obj : null;
        ArrayList arrayList2 = new ArrayList();
        if (strArr != null) {
            for (String str2 : strArr) {
                try {
                    arrayList2.add(str2);
                } catch (Exception unused2) {
                }
            }
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList2.add((String) it.next());
                } catch (Exception unused3) {
                }
            }
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        if (strArr2.length <= 0 || strArr2.length > 100) {
            b bVarB2 = c.b(521, 13, strArr2.length + "", "100");
            bVar.e(bVarB2.b());
            bVar.d(bVarB2.a());
        } else {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            for (String str3 : strArr2) {
                jSONArray.put(str3);
            }
            try {
                jSONObject.put("$set", jSONArray);
            } catch (JSONException unused4) {
            }
            bVar.f(jSONObject);
        }
        return bVar;
    }

    public b h(String str) {
        b bVar = new b();
        if (str == null) {
            b bVarB = c.b(510, 14, new String[0]);
            bVar.d(bVarB.a());
            bVar.e(bVarB.b());
            return bVar;
        }
        if (g() != null) {
            Iterator<String> it = g().iterator();
            while (it.hasNext()) {
                if (str.equalsIgnoreCase(it.next())) {
                    b bVarB2 = c.b(513, 17, str);
                    bVar.d(bVarB2.a());
                    bVar.e(bVarB2.b());
                    d0.a(str + " s a discarded event name as per CleverTap. Dropping event at SDK level. Check discarded events in CleverTap Dashboard settings.");
                    break;
                }
            }
        }
        return bVar;
    }

    public b i(String str) {
        b bVar = new b();
        if (str == null) {
            b bVarB = c.b(510, 14, new String[0]);
            bVar.d(bVarB.a());
            bVar.e(bVarB.b());
            return bVar;
        }
        for (String str2 : f2657e) {
            if (str.equalsIgnoreCase(str2)) {
                b bVarB2 = c.b(513, 16, str);
                bVar.d(bVarB2.a());
                bVar.e(bVarB2.b());
                d0.n(bVarB2.b());
                return bVar;
            }
        }
        return bVar;
    }

    public b j(JSONArray jSONArray, JSONArray jSONArray2, String str, String str2) {
        b bVar = new b();
        a(str2, jSONArray, jSONArray2, "multiValuePropertyRemoveValues".equals(str), bVar);
        return bVar;
    }

    public void l(ArrayList<String> arrayList) {
        this.a = arrayList;
    }
}
