package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Base64;
import com.appsflyer.AFLogger;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    bo AFInAppEventParameterName;
    String AFInAppEventType;
    String AFKeystoreWrapper;
    String valueOf;
    private byte[] values;

    public k() {
    }

    public static Map<String, Object> AFInAppEventParameterName(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objAFInAppEventParameterName = jSONObject.get(next);
            if (objAFInAppEventParameterName instanceof JSONArray) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONArray) objAFInAppEventParameterName);
            } else if (objAFInAppEventParameterName instanceof JSONObject) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONObject) objAFInAppEventParameterName);
            }
            map.put(next, objAFInAppEventParameterName);
        }
        return map;
    }

    static ci AFInAppEventType(Context context) {
        if (context instanceof Activity) {
            return ci.activity;
        }
        return context instanceof Application ? ci.application : ci.other;
    }

    public static JSONObject valueOf(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), valueOf(entry.getValue()));
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public final byte[] AFKeystoreWrapper() {
        return this.values;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            String str = this.valueOf;
            if (str == null ? kVar.valueOf != null : !str.equals(kVar.valueOf)) {
                return false;
            }
            if (!Arrays.equals(this.values, kVar.values)) {
                return false;
            }
            String str2 = this.AFKeystoreWrapper;
            if (str2 == null ? kVar.AFKeystoreWrapper != null : !str2.equals(kVar.AFKeystoreWrapper)) {
                return false;
            }
            String str3 = this.AFInAppEventType;
            if (str3 == null ? kVar.AFInAppEventType != null : !str3.equals(kVar.AFInAppEventType)) {
                return false;
            }
            if (this.AFInAppEventParameterName == kVar.AFInAppEventParameterName) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.valueOf;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + Arrays.hashCode(this.values)) * 31;
        String str2 = this.AFKeystoreWrapper;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.AFInAppEventType;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        bo boVar = this.AFInAppEventParameterName;
        return iHashCode3 + (boVar != null ? boVar.hashCode() : 0);
    }

    private k(String str, byte[] bArr, String str2, bo boVar) {
        this.AFKeystoreWrapper = str;
        this.values = bArr;
        this.valueOf = str2;
        this.AFInAppEventParameterName = boVar;
    }

    private static Object valueOf(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(valueOf(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < length; i++) {
                    jSONArray2.put(valueOf(Array.get(obj, i)));
                }
                return jSONArray2;
            }
            if (obj instanceof Map) {
                return valueOf((Map<String, ?>) obj);
            }
            return ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) ? obj : obj.toString();
        } catch (Exception unused) {
            return JSONObject.NULL;
        }
    }

    @Deprecated
    public k(String str, byte[] bArr, String str2) {
        this(str, bArr, str2, null);
    }

    public k(char[] cArr) {
        Scanner scanner = new Scanner(new String(cArr));
        int i = 0;
        int i2 = 0;
        while (scanner.hasNextLine()) {
            String strNextLine = scanner.nextLine();
            if (strNextLine.startsWith("url=")) {
                this.AFKeystoreWrapper = strNextLine.substring(4).trim();
            } else if (strNextLine.startsWith("version=")) {
                this.valueOf = strNextLine.substring(8).trim();
                Matcher matcher = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)(?:-((?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*)(?:\\.(?:0|[1-9]\\d*|\\d*[a-zA-Z-][0-9a-zA-Z-]*))*))?(?:\\+([0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*))?$").matcher(this.valueOf);
                if (matcher.matches()) {
                    i = Integer.parseInt(matcher.group(1));
                    i2 = Integer.parseInt(matcher.group(2));
                }
            } else if (strNextLine.startsWith("data=")) {
                String strTrim = strNextLine.substring(5).trim();
                this.values = (i > 4 || i2 >= 11) ? Base64.decode(strTrim, 2) : strTrim.getBytes();
            } else if (strNextLine.startsWith("type=")) {
                String strTrim2 = strNextLine.substring(5).trim();
                try {
                    this.AFInAppEventParameterName = bo.valueOf(strTrim2);
                } catch (Exception e2) {
                    AFLogger.afErrorLog("CACHE: Unknown task type: ".concat(String.valueOf(strTrim2)), e2);
                }
            }
        }
        scanner.close();
    }

    private static List<Object> AFInAppEventParameterName(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objAFInAppEventParameterName = jSONArray.get(i);
            if (objAFInAppEventParameterName instanceof JSONArray) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONArray) objAFInAppEventParameterName);
            } else if (objAFInAppEventParameterName instanceof JSONObject) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONObject) objAFInAppEventParameterName);
            }
            arrayList.add(objAFInAppEventParameterName);
        }
        return arrayList;
    }
}
