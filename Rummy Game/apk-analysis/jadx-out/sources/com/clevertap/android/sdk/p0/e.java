package com.clevertap.android.sdk.p0;

import android.net.Uri;
import android.net.UrlQuerySanitizer;
import android.os.Bundle;
import com.clevertap.android.sdk.d0;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: compiled from: UriHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static Bundle a(String str, boolean z) {
        if (str == null) {
            return new Bundle();
        }
        Bundle bundle = new Bundle();
        try {
            UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
            urlQuerySanitizer.setAllowUnregisteredParamaters(true);
            urlQuerySanitizer.setUnregisteredParameterValueSanitizer(UrlQuerySanitizer.getAllButNulLegal());
            urlQuerySanitizer.parseUrl(str);
            for (String str2 : urlQuerySanitizer.getParameterSet()) {
                String strE = e(str2, urlQuerySanitizer, false);
                if (strE != null) {
                    if (z || str2.equals("wzrk_c2a")) {
                        bundle.putString(str2, strE);
                    } else {
                        bundle.putString(str2, URLDecoder.decode(strE, "UTF-8"));
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    public static JSONObject b(Uri uri) {
        JSONObject jSONObject = new JSONObject();
        try {
            UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
            urlQuerySanitizer.setAllowUnregisteredParamaters(true);
            urlQuerySanitizer.parseUrl(uri.toString());
            String strC = c("source", urlQuerySanitizer);
            String strC2 = c("medium", urlQuerySanitizer);
            String strC3 = c("campaign", urlQuerySanitizer);
            jSONObject.put("us", strC);
            jSONObject.put("um", strC2);
            jSONObject.put("uc", strC3);
            String strF = f("medium", urlQuerySanitizer);
            if (strF != null && strF.matches("^email$|^social$|^search$")) {
                jSONObject.put("wm", strF);
            }
            d0.a("Referrer data: " + jSONObject.toString(4));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private static String c(String str, UrlQuerySanitizer urlQuerySanitizer) {
        String strD = d(str, urlQuerySanitizer);
        if (strD == null && (strD = f(str, urlQuerySanitizer)) == null) {
            return null;
        }
        return strD;
    }

    private static String d(String str, UrlQuerySanitizer urlQuerySanitizer) {
        return e("utm_" + str, urlQuerySanitizer, true);
    }

    private static String e(String str, UrlQuerySanitizer urlQuerySanitizer, boolean z) {
        if (str != null && urlQuerySanitizer != null) {
            try {
                String value = urlQuerySanitizer.getValue(str);
                if (value == null) {
                    return null;
                }
                return (!z || value.length() <= 120) ? value : value.substring(0, 120);
            } catch (Throwable th) {
                d0.q("Couldn't parse the URI", th);
            }
        }
        return null;
    }

    private static String f(String str, UrlQuerySanitizer urlQuerySanitizer) {
        return e("wzrk_" + str, urlQuerySanitizer, true);
    }
}
