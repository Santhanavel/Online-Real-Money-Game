package com.google.firebase.crashlytics.internal.settings;

import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.p;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsSpiCall.java */
/* JADX INFO: loaded from: classes2.dex */
class c implements j {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.h.k.b f4648b;
    private final com.google.firebase.crashlytics.h.f c;

    public c(String str, com.google.firebase.crashlytics.h.k.b bVar) {
        this(str, bVar, com.google.firebase.crashlytics.h.f.f());
    }

    private com.google.firebase.crashlytics.h.k.a b(com.google.firebase.crashlytics.h.k.a aVar, i iVar) {
        c(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", iVar.a);
        c(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", PaymentConstants.SubCategory.LifeCycle.ANDROID);
        c(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", p.l());
        c(aVar, "Accept", "application/json");
        c(aVar, "X-CRASHLYTICS-DEVICE-MODEL", iVar.f4655b);
        c(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", iVar.c);
        c(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", iVar.d);
        c(aVar, "X-CRASHLYTICS-INSTALLATION-ID", iVar.f4656e.a());
        return aVar;
    }

    private void c(com.google.firebase.crashlytics.h.k.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e2) {
            this.c.l("Failed to parse settings JSON from " + this.a, e2);
            this.c.k("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> f(i iVar) {
        HashMap map = new HashMap();
        map.put("build_version", iVar.h);
        map.put("display_version", iVar.g);
        map.put("source", Integer.toString(iVar.i));
        String str = iVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.j
    public JSONObject a(i iVar, boolean z) {
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapF = f(iVar);
            com.google.firebase.crashlytics.h.k.a aVarD = d(mapF);
            b(aVarD, iVar);
            this.c.b("Requesting settings from " + this.a);
            this.c.i("Settings query params were: " + mapF);
            return g(aVarD.c());
        } catch (IOException e2) {
            this.c.e("Settings request failed.", e2);
            return null;
        }
    }

    protected com.google.firebase.crashlytics.h.k.a d(Map<String, String> map) {
        com.google.firebase.crashlytics.h.k.a aVarA = this.f4648b.a(this.a, map);
        aVarA.d("User-Agent", "Crashlytics Android SDK/" + p.l());
        aVarA.d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
        return aVarA;
    }

    JSONObject g(com.google.firebase.crashlytics.h.k.c cVar) {
        int iB = cVar.b();
        this.c.i("Settings response code was: " + iB);
        if (h(iB)) {
            return e(cVar.a());
        }
        this.c.d("Settings request failed; (status: " + iB + ") from " + this.a);
        return null;
    }

    boolean h(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    c(String str, com.google.firebase.crashlytics.h.k.b bVar, com.google.firebase.crashlytics.h.f fVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.c = fVar;
        this.f4648b = bVar;
        this.a = str;
    }
}
