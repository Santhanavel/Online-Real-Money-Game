package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.os.Build;
import com.mixpanel.android.BuildConfig;
import com.mixpanel.android.util.RemoteService;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DecideChecker.java */
/* JADX INFO: loaded from: classes2.dex */
class c {
    private final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5050b;
    private final Map<String, d> c = new HashMap();
    private final m d;

    /* JADX INFO: compiled from: DecideChecker.java */
    static class a {
        public boolean a = false;
    }

    /* JADX INFO: compiled from: DecideChecker.java */
    static class b extends Exception {
        public b(String str, JSONException jSONException) {
            super(str, jSONException);
        }
    }

    static {
        new JSONArray();
    }

    public c(Context context, f fVar) {
        this.f5050b = context;
        this.a = fVar;
        this.d = m.f(context);
    }

    private static byte[] b(RemoteService remoteService, Context context, String str) throws RemoteService.ServiceUnavailableException {
        f fVarL = f.l(context);
        if (!remoteService.b(context, fVarL.o())) {
            return null;
        }
        try {
            return remoteService.a(str, null, fVarL.q());
        } catch (FileNotFoundException e2) {
            com.mixpanel.android.util.c.j("MixpanelAPI.DChecker", "Cannot get " + str + ", file not found.", e2);
            return null;
        } catch (OutOfMemoryError e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.DChecker", "Out of memory when getting to " + str + ".", e3);
            return null;
        } catch (MalformedURLException e4) {
            com.mixpanel.android.util.c.d("MixpanelAPI.DChecker", "Cannot interpret " + str + " as a URL.", e4);
            return null;
        } catch (IOException e5) {
            com.mixpanel.android.util.c.j("MixpanelAPI.DChecker", "Cannot get " + str + ".", e5);
            return null;
        }
    }

    private String d(String str, String str2, RemoteService remoteService) throws RemoteService.ServiceUnavailableException {
        try {
            String strEncode = URLEncoder.encode(str, "utf-8");
            String strEncode2 = str2 != null ? URLEncoder.encode(str2, "utf-8") : null;
            StringBuilder sb = new StringBuilder();
            sb.append("?version=1&lib=android&token=");
            sb.append(strEncode);
            if (strEncode2 != null) {
                sb.append("&distinct_id=");
                sb.append(strEncode2);
            }
            sb.append("&properties=");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("$android_lib_version", BuildConfig.MIXPANEL_VERSION);
                jSONObject.putOpt("$android_app_version", this.d.b());
                jSONObject.putOpt("$android_version", Build.VERSION.RELEASE);
                jSONObject.putOpt("$android_app_release", this.d.a());
                jSONObject.putOpt("$android_device_model", Build.MODEL);
                sb.append(URLEncoder.encode(jSONObject.toString(), "utf-8"));
            } catch (Exception e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.DChecker", "Exception constructing properties JSON", e2.getCause());
            }
            String str3 = this.a.c() + sb.toString();
            com.mixpanel.android.util.c.i("MixpanelAPI.DChecker", "Querying decide server, url: " + str3);
            byte[] bArrB = b(remoteService, this.f5050b, str3);
            if (bArrB == null) {
                return null;
            }
            try {
                return new String(bArrB, "UTF-8");
            } catch (UnsupportedEncodingException e3) {
                throw new RuntimeException("UTF not supported on this platform?", e3);
            }
        } catch (UnsupportedEncodingException e4) {
            throw new RuntimeException("Mixpanel library requires utf-8 string encoding to be available", e4);
        }
    }

    static a e(String str) throws b {
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("automatic_events")) {
                try {
                    aVar.a = jSONObject.getBoolean("automatic_events");
                } catch (JSONException unused) {
                    com.mixpanel.android.util.c.c("MixpanelAPI.DChecker", "Mixpanel endpoint returned a non boolean value for automatic events: " + jSONObject);
                }
            }
            return aVar;
        } catch (JSONException e2) {
            throw new b("Mixpanel endpoint returned unparsable result:\n" + str, e2);
        }
    }

    private a f(String str, String str2, RemoteService remoteService) throws RemoteService.ServiceUnavailableException, b {
        String strD = d(str, str2, remoteService);
        com.mixpanel.android.util.c.i("MixpanelAPI.DChecker", "Mixpanel decide server response was:\n" + strD);
        if (strD != null) {
            return e(strD);
        }
        return null;
    }

    public void a(d dVar) {
        this.c.put(dVar.b(), dVar);
    }

    public d c(String str) {
        return this.c.get(str);
    }

    public void g(String str, RemoteService remoteService) throws RemoteService.ServiceUnavailableException {
        d dVar = this.c.get(str);
        if (dVar != null) {
            try {
                a aVarF = f(dVar.b(), dVar.a(), remoteService);
                if (aVarF != null) {
                    dVar.d(aVarF.a);
                }
            } catch (b e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.DChecker", e2.getMessage(), e2);
            }
        }
    }
}
