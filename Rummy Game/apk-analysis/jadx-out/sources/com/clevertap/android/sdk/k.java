package com.clevertap.android.sdk;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTWebInterface.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    private final WeakReference<CleverTapAPI> a;

    public k(CleverTapAPI cleverTapAPI) {
        this.a = new WeakReference<>(cleverTapAPI);
    }

    @JavascriptInterface
    public void addMultiValueForKey(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
        } else {
            cleverTapAPI.h(str, str2);
        }
    }

    @JavascriptInterface
    public void addMultiValuesForKey(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        if (str == null) {
            d0.n("Key passed to CTWebInterface is null");
            return;
        }
        if (str2 == null) {
            d0.n("values passed to CTWebInterface is null");
            return;
        }
        try {
            cleverTapAPI.i(str, j0.e(new JSONArray(str2)));
        } catch (JSONException e2) {
            d0.n("Unable to parse values from WebView " + e2.getLocalizedMessage());
        }
    }

    @JavascriptInterface
    public void pushChargedEvent(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        if (str == null) {
            d0.n("chargeDetails passed to CTWebInterface is null");
            return;
        }
        try {
            map = j0.f(new JSONObject(str));
        } catch (JSONException e2) {
            d0.n("Unable to parse chargeDetails for Charged Event from WebView " + e2.getLocalizedMessage());
        }
        ArrayList<HashMap<String, Object>> arrayListD = null;
        if (str2 != null) {
            try {
                arrayListD = j0.d(new JSONArray(str2));
            } catch (JSONException e3) {
                d0.n("Unable to parse items for Charged Event from WebView " + e3.getLocalizedMessage());
            }
            cleverTapAPI.J0(map, arrayListD);
        }
    }

    @JavascriptInterface
    public void pushEvent(String str) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
        } else {
            cleverTapAPI.M0(str);
        }
    }

    @JavascriptInterface
    public void pushProfile(String str) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        if (str == null) {
            d0.n("profile passed to CTWebInterface is null");
            return;
        }
        try {
            cleverTapAPI.V0(j0.f(new JSONObject(str)));
        } catch (JSONException e2) {
            d0.n("Unable to parse profile from WebView " + e2.getLocalizedMessage());
        }
    }

    @JavascriptInterface
    public void removeMultiValueForKey(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        if (str == null) {
            d0.n("Key passed to CTWebInterface is null");
        } else if (str2 == null) {
            d0.n("Value passed to CTWebInterface is null");
        } else {
            cleverTapAPI.Y0(str, str2);
        }
    }

    @JavascriptInterface
    public void removeMultiValuesForKey(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        if (str == null) {
            d0.n("Key passed to CTWebInterface is null");
            return;
        }
        if (str2 == null) {
            d0.n("values passed to CTWebInterface is null");
            return;
        }
        try {
            cleverTapAPI.Z0(str, j0.e(new JSONArray(str2)));
        } catch (JSONException e2) {
            d0.n("Unable to parse values from WebView " + e2.getLocalizedMessage());
        }
    }

    @JavascriptInterface
    public void removeValueForKey(String str) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
        } else if (str == null) {
            d0.n("Key passed to CTWebInterface is null");
        } else {
            cleverTapAPI.a1(str);
        }
    }

    @JavascriptInterface
    public void setMultiValueForKey(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        if (str == null) {
            d0.n("Key passed to CTWebInterface is null");
            return;
        }
        if (str2 == null) {
            d0.n("values passed to CTWebInterface is null");
            return;
        }
        try {
            cleverTapAPI.r1(str, j0.e(new JSONArray(str2)));
        } catch (JSONException e2) {
            d0.n("Unable to parse values from WebView " + e2.getLocalizedMessage());
        }
    }

    @JavascriptInterface
    public void pushEvent(String str, String str2) {
        CleverTapAPI cleverTapAPI = this.a.get();
        if (cleverTapAPI == null) {
            d0.a("CleverTap Instance is null.");
            return;
        }
        if (str2 != null) {
            try {
                cleverTapAPI.N0(str, j0.f(new JSONObject(str2)));
                return;
            } catch (JSONException e2) {
                d0.n("Unable to parse eventActions from WebView " + e2.getLocalizedMessage());
                return;
            }
        }
        d0.n("eventActions passed to CTWebInterface is null");
    }
}
