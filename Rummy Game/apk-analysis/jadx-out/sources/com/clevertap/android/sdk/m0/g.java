package com.clevertap.android.sdk.m0;

import android.content.Context;
import android.text.TextUtils;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.u;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoginInfoProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    private final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2585b;
    private final u c;

    public g(Context context, n nVar, u uVar) {
        this.f2585b = context;
        this.a = nVar;
        this.c = uVar;
    }

    private boolean g() {
        boolean zT = this.c.T();
        this.a.y("ON_USER_LOGIN", "isErrorDeviceId:[" + zT + "]");
        return zT;
    }

    public void a(String str, String str2, String str3) {
        if (g() || str == null || str2 == null || str3 == null) {
            return;
        }
        String str4 = str2 + "_" + str3;
        JSONObject jSONObjectC = c();
        try {
            jSONObjectC.put(str4, str);
            j(jSONObjectC);
        } catch (Throwable th) {
            this.a.m().s(this.a.d(), "Error caching guid: " + th.toString());
        }
    }

    public boolean b() {
        boolean z = c().length() > 1;
        this.a.y("ON_USER_LOGIN", "deviceIsMultiUser:[" + z + "]");
        return z;
    }

    public JSONObject c() {
        String strK = g0.k(this.f2585b, this.a, "cachedGUIDsKey", null);
        this.a.y("ON_USER_LOGIN", "getCachedGUIDs:[" + strK + "]");
        return com.clevertap.android.sdk.p0.a.j(strK, this.a.m(), this.a.d());
    }

    public String d() {
        String strK = g0.k(this.f2585b, this.a, "SP_KEY_PROFILE_IDENTITIES", "");
        this.a.y("ON_USER_LOGIN", "getCachedIdentityKeysForAccount:" + strK);
        return strK;
    }

    public String e(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                String string = c().getString(str + "_" + str2);
                this.a.y("ON_USER_LOGIN", "getGUIDForIdentifier:[Key:" + str + ", value:" + string + "]");
                return string;
            } catch (Throwable th) {
                this.a.m().s(this.a.d(), "Error reading guid cache: " + th.toString());
            }
        }
        return null;
    }

    public boolean f() {
        boolean z = c().length() <= 0;
        this.a.y("ON_USER_LOGIN", "isAnonymousDevice:[" + z + "]");
        return z;
    }

    public boolean h() {
        JSONObject jSONObjectC = c();
        boolean z = jSONObjectC != null && jSONObjectC.length() > 0 && TextUtils.isEmpty(d());
        this.a.y("ON_USER_LOGIN", "isLegacyProfileLoggedIn:" + z);
        return z;
    }

    public void i(String str) {
        g0.p(this.f2585b, this.a, "SP_KEY_PROFILE_IDENTITIES", str);
        this.a.y("ON_USER_LOGIN", "saveIdentityKeysForAccount:" + str);
    }

    public void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String string = jSONObject.toString();
            g0.q(this.f2585b, g0.t(this.a, "cachedGUIDsKey"), string);
            this.a.y("ON_USER_LOGIN", "setCachedGUIDs:[" + string + "]");
        } catch (Throwable th) {
            this.a.m().s(this.a.d(), "Error persisting guid cache: " + th.toString());
        }
    }
}
