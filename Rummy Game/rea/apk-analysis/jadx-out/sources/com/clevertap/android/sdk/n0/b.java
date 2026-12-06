package com.clevertap.android.sdk.n0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.clevertap.android.sdk.b0;
import com.clevertap.android.sdk.d;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.events.EventGroup;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.j;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.o0.e;
import com.clevertap.android.sdk.o0.f;
import com.clevertap.android.sdk.o0.g;
import com.clevertap.android.sdk.o0.h;
import com.clevertap.android.sdk.o0.i;
import com.clevertap.android.sdk.o0.k;
import com.clevertap.android.sdk.o0.l;
import com.clevertap.android.sdk.o0.m;
import com.clevertap.android.sdk.r;
import com.clevertap.android.sdk.s;
import com.clevertap.android.sdk.u;
import com.clevertap.android.sdk.validation.Validator;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.clevertap.android.sdk.n0.a {
    private static SSLSocketFactory n;
    private static SSLContext o;
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.clevertap.android.sdk.o0.c f2588b;
    private final n c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f2589e;
    private final s f;
    private final com.clevertap.android.sdk.db.a h;
    private final u i;
    private final d0 j;
    private final com.clevertap.android.sdk.validation.d l;
    private int g = 0;
    private int k = 0;
    private int m = 0;

    /* JADX INFO: compiled from: NetworkManager.java */
    class a implements Callable<Void> {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            b.this.h.a(this.a);
            return null;
        }
    }

    public b(Context context, n nVar, u uVar, s sVar, com.clevertap.android.sdk.validation.d dVar, r rVar, com.clevertap.android.sdk.db.a aVar, d dVar2, j jVar, Validator validator, b0 b0Var) {
        this.d = context;
        this.c = nVar;
        this.i = uVar;
        this.a = dVar2;
        this.j = nVar.m();
        this.f = sVar;
        this.l = dVar;
        this.f2589e = rVar;
        this.h = aVar;
        C(new com.clevertap.android.sdk.o0.b(context, nVar, uVar, this, b0Var, new com.clevertap.android.sdk.o0.j(new l(new com.clevertap.android.sdk.o0.a(new f(new k(new com.clevertap.android.sdk.o0.n(new g(new h(new m(new i(new e(), nVar, dVar2), nVar, sVar, rVar), nVar, rVar), nVar, dVar2, rVar), context, nVar, aVar, dVar2, rVar), nVar, jVar, dVar2, rVar), nVar), nVar, this, validator, rVar), nVar, uVar, this), nVar, rVar, false)));
    }

    private void I(Context context, boolean z) {
        if (!z) {
            g0.o(context, g0.t(this.c, "comms_mtd"), 0);
            return;
        }
        g0.o(context, g0.t(this.c, "comms_mtd"), (int) (System.currentTimeMillis() / 1000));
        D(context, null);
        com.clevertap.android.sdk.task.a.a(this.c).c().d("CommsManager#setMuted", new a(context));
    }

    private JSONObject g() {
        try {
            String strR = r();
            if (strR == null) {
                return null;
            }
            Map<String, ?> all = (!g0.h(this.d, strR).getAll().isEmpty() ? g0.h(this.d, strR) : y(strR, q())).getAll();
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                Object value = it.next().getValue();
                if ((value instanceof Number) && ((Number) value).intValue() == -1) {
                    it.remove();
                }
            }
            JSONObject jSONObject = new JSONObject(all);
            this.j.s(this.c.d(), "Fetched ARP for namespace key: " + strR + " values: " + all.toString());
            return jSONObject;
        } catch (Throwable th) {
            this.j.t(this.c.d(), "Failed to construct ARP object", th);
            return null;
        }
    }

    private long n() {
        return g0.f(this.d, this.c, "comms_i", 0, "IJ");
    }

    private long o() {
        return g0.f(this.d, this.c, "comms_j", 0, "IJ");
    }

    private String q() {
        String strD = this.c.d();
        if (strD == null) {
            return null;
        }
        this.j.s(this.c.d(), "Old ARP Key = ARP:" + strD);
        return "ARP:" + strD;
    }

    private static SSLSocketFactory s(SSLContext sSLContext) {
        if (sSLContext == null) {
            return null;
        }
        if (n == null) {
            try {
                n = sSLContext.getSocketFactory();
                d0.a("Pinning SSL session to DigiCertGlobalRoot CA certificate");
            } catch (Throwable th) {
                d0.d("Issue in pinning SSL,", th);
            }
        }
        return n;
    }

    private static synchronized SSLContext t() {
        if (o == null) {
            o = new c().a();
        }
        return o;
    }

    public static boolean x(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable unused) {
            return true;
        }
    }

    private SharedPreferences y(String str, String str2) {
        SharedPreferences sharedPreferencesH = g0.h(this.d, str2);
        SharedPreferences sharedPreferencesH2 = g0.h(this.d, str);
        SharedPreferences.Editor editorEdit = sharedPreferencesH2.edit();
        for (Map.Entry<String, ?> entry : sharedPreferencesH.getAll().entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Number) {
                editorEdit.putInt(entry.getKey(), ((Number) value).intValue());
            } else if (value instanceof String) {
                String str3 = (String) value;
                if (str3.length() < 100) {
                    editorEdit.putString(entry.getKey(), str3);
                } else {
                    this.j.s(this.c.d(), "ARP update for key " + entry.getKey() + " rejected (string value too long)");
                }
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(entry.getKey(), ((Boolean) value).booleanValue());
            } else {
                this.j.s(this.c.d(), "ARP update for key " + entry.getKey() + " rejected (invalid data type)");
            }
        }
        this.j.s(this.c.d(), "Completed ARP update for namespace key: " + str + "");
        g0.l(editorEdit);
        sharedPreferencesH.edit().clear().apply();
        return sharedPreferencesH2;
    }

    boolean A(Context context, HttpsURLConnection httpsURLConnection) {
        String headerField = httpsURLConnection.getHeaderField("X-WZRK-MUTE");
        if (headerField != null && headerField.trim().length() > 0) {
            if (headerField.equals("true")) {
                I(context, true);
                return false;
            }
            I(context, false);
        }
        String headerField2 = httpsURLConnection.getHeaderField("X-WZRK-RD");
        d0.n("Getting domain from header - " + headerField2);
        if (headerField2 != null && headerField2.trim().length() != 0) {
            String headerField3 = httpsURLConnection.getHeaderField("X-WZRK-SPIKY-RD");
            d0.n("Getting spiky domain from header - " + headerField3);
            I(context, false);
            D(context, headerField2);
            d0.n("Setting spiky domain from header as -" + headerField3);
            if (headerField3 == null) {
                K(context, headerField2);
            } else {
                K(context, headerField3);
            }
        }
        return true;
    }

    boolean B(Context context, EventGroup eventGroup, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return false;
        }
        if (this.i.z() == null) {
            this.j.f(this.c.d(), "CleverTap Id not finalized, unable to send queue");
            return false;
        }
        HttpsURLConnection httpsURLConnection = null;
        try {
            String strL = l(false, eventGroup);
            if (strL == null) {
                this.j.f(this.c.d(), "Problem configuring queue endpoint, unable to send queue");
                return false;
            }
            HttpsURLConnection httpsURLConnectionF = f(strL);
            try {
                String strW = w(context, jSONArray);
                if (strW == null) {
                    this.j.f(this.c.d(), "Problem configuring queue request, unable to send queue");
                    if (httpsURLConnectionF != null) {
                        try {
                            httpsURLConnectionF.getInputStream().close();
                            httpsURLConnectionF.disconnect();
                        } catch (Throwable unused) {
                        }
                    }
                    return false;
                }
                this.j.f(this.c.d(), "Send queue contains " + jSONArray.length() + " items: " + strW);
                this.j.f(this.c.d(), "Sending queue to: " + strL);
                httpsURLConnectionF.setDoOutput(true);
                httpsURLConnectionF.getOutputStream().write(strW.getBytes("UTF-8"));
                int responseCode = httpsURLConnectionF.getResponseCode();
                if (responseCode != 200) {
                    throw new IOException("Response code is not 200. It is " + responseCode);
                }
                String headerField = httpsURLConnectionF.getHeaderField("X-WZRK-RD");
                if (headerField != null && headerField.trim().length() > 0 && u(headerField)) {
                    D(context, headerField);
                    this.j.f(this.c.d(), "The domain has changed to " + headerField + ". The request will be retried shortly.");
                    if (httpsURLConnectionF != null) {
                        try {
                            httpsURLConnectionF.getInputStream().close();
                            httpsURLConnectionF.disconnect();
                        } catch (Throwable unused2) {
                        }
                    }
                    return false;
                }
                if (A(context, httpsURLConnectionF)) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnectionF.getInputStream(), "utf-8"));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    h().a(null, sb.toString(), this.d);
                }
                H(i());
                E(i());
                this.j.f(this.c.d(), "Queue sent successfully");
                this.m = 0;
                this.k = 0;
                if (httpsURLConnectionF != null) {
                    try {
                        httpsURLConnectionF.getInputStream().close();
                        httpsURLConnectionF.disconnect();
                    } catch (Throwable unused3) {
                    }
                }
                return true;
            } catch (Throwable th) {
                th = th;
                httpsURLConnection = httpsURLConnectionF;
                try {
                    this.j.g(this.c.d(), "An exception occurred while sending the queue, will retry: ", th);
                    this.m++;
                    this.k++;
                    this.a.c().a(context);
                    return false;
                } finally {
                    if (httpsURLConnection != null) {
                        try {
                            httpsURLConnection.getInputStream().close();
                            httpsURLConnection.disconnect();
                        } catch (Throwable unused4) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    void C(com.clevertap.android.sdk.o0.c cVar) {
        this.f2588b = cVar;
    }

    void D(Context context, String str) {
        this.j.s(this.c.d(), "Setting domain to " + str);
        g0.q(context, g0.t(this.c, "comms_dmn"), str);
    }

    void E(int i) {
        if (m() > 0) {
            return;
        }
        g0.o(this.d, g0.t(this.c, "comms_first_ts"), i);
    }

    @SuppressLint({"CommitPrefEdits"})
    public void F(Context context, long j) {
        SharedPreferences.Editor editorEdit = g0.h(context, "IJ").edit();
        editorEdit.putLong(g0.t(this.c, "comms_i"), j);
        g0.l(editorEdit);
    }

    @SuppressLint({"CommitPrefEdits"})
    public void G(Context context, long j) {
        SharedPreferences.Editor editorEdit = g0.h(context, "IJ").edit();
        editorEdit.putLong(g0.t(this.c, "comms_j"), j);
        g0.l(editorEdit);
    }

    void H(int i) {
        g0.o(this.d, g0.t(this.c, "comms_last_ts"), i);
    }

    void J(int i) {
        this.m = i;
    }

    void K(Context context, String str) {
        this.j.s(this.c.d(), "Setting spiky domain to " + str);
        g0.q(context, g0.t(this.c, "comms_dmn_spiky"), str);
    }

    @Override // com.clevertap.android.sdk.n0.a
    public void a(Context context, EventGroup eventGroup) {
        this.c.m().s(this.c.d(), "Somebody has invoked me to send the queue to CleverTap servers");
        com.clevertap.android.sdk.db.c cVarB = null;
        boolean zB = true;
        while (zB) {
            cVarB = this.h.b(context, 50, cVarB, eventGroup);
            if (cVarB == null || cVarB.d().booleanValue()) {
                this.c.m().s(this.c.d(), "No events in the queue, failing");
                return;
            }
            JSONArray jSONArrayA = cVarB.a();
            if (jSONArrayA == null || jSONArrayA.length() <= 0) {
                this.c.m().s(this.c.d(), "No events in the queue, failing");
                return;
            }
            zB = B(context, eventGroup, jSONArrayA);
        }
    }

    @Override // com.clevertap.android.sdk.n0.a
    public int b() {
        this.j.f(this.c.d(), "Network retry #" + this.k);
        if (this.k < 10) {
            this.j.f(this.c.d(), "Failure count is " + this.k + ". Setting delay frequency to 1s");
            return RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
        }
        if (this.c.e() == null) {
            this.j.f(this.c.d(), "Setting delay frequency to 1s");
            return RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
        }
        int iNextInt = ((new SecureRandom().nextInt(10) + 1) * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA) + 0;
        if (iNextInt < 600000) {
            this.j.f(this.c.d(), "Setting delay frequency to " + iNextInt);
            return iNextInt;
        }
        this.j.f(this.c.d(), "Setting delay frequency to " + RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
        return RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
    }

    @Override // com.clevertap.android.sdk.n0.a
    public void c(EventGroup eventGroup, Runnable runnable) {
        this.m = 0;
        D(this.d, null);
        z(this.d, eventGroup, runnable);
    }

    @Override // com.clevertap.android.sdk.n0.a
    public boolean d(EventGroup eventGroup) {
        return k(eventGroup) == null || this.m > 5;
    }

    HttpsURLConnection f(String str) throws IOException {
        SSLContext sSLContextT;
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        httpsURLConnection.setRequestProperty("X-CleverTap-Account-ID", this.c.d());
        httpsURLConnection.setRequestProperty("X-CleverTap-Token", this.c.f());
        httpsURLConnection.setInstanceFollowRedirects(false);
        if (this.c.v() && (sSLContextT = t()) != null) {
            httpsURLConnection.setSSLSocketFactory(s(sSLContextT));
        }
        return httpsURLConnection;
    }

    com.clevertap.android.sdk.o0.c h() {
        return this.f2588b;
    }

    int i() {
        return this.g;
    }

    String j(boolean z, EventGroup eventGroup) {
        String strK = k(eventGroup);
        boolean z2 = strK == null || strK.trim().length() == 0;
        if (z2 && !z) {
            return null;
        }
        if (z2) {
            return "wzrkt.com/hello";
        }
        return strK + "/a1";
    }

    String k(EventGroup eventGroup) {
        try {
            String strE = this.c.e();
            if (strE != null && strE.trim().length() > 0) {
                J(0);
                if (!eventGroup.equals(EventGroup.PUSH_NOTIFICATION_VIEWED)) {
                    return strE.trim().toLowerCase() + ".wzrkt.com";
                }
                return strE.trim().toLowerCase() + eventGroup.httpResource + ".wzrkt.com";
            }
        } catch (Throwable unused) {
        }
        return eventGroup.equals(EventGroup.PUSH_NOTIFICATION_VIEWED) ? g0.k(this.d, this.c, "comms_dmn_spiky", null) : g0.k(this.d, this.c, "comms_dmn", null);
    }

    String l(boolean z, EventGroup eventGroup) {
        String strJ = j(z, eventGroup);
        if (strJ == null) {
            this.j.s(this.c.d(), "Unable to configure endpoint, domain is null");
            return null;
        }
        String strD = this.c.d();
        if (strD == null) {
            this.j.s(this.c.d(), "Unable to configure endpoint, accountID is null");
            return null;
        }
        String str = ("https://" + strJ + "?os=Android&t=" + this.i.N()) + "&z=" + strD;
        if (d(eventGroup)) {
            return str;
        }
        this.g = (int) (System.currentTimeMillis() / 1000);
        return str + "&ts=" + i();
    }

    int m() {
        return g0.d(this.d, this.c, "comms_first_ts", 0);
    }

    int p() {
        return g0.d(this.d, this.c, "comms_last_ts", 0);
    }

    public String r() {
        String strD = this.c.d();
        if (strD == null) {
            return null;
        }
        this.j.s(this.c.d(), "New ARP Key = ARP:" + strD + Constants.COLON_SEPARATOR + this.i.z());
        return "ARP:" + strD + Constants.COLON_SEPARATOR + this.i.z();
    }

    boolean u(String str) {
        return !str.equals(g0.k(this.d, this.c, "comms_dmn", null));
    }

    public void v() {
        this.m++;
    }

    String w(Context context, JSONArray jSONArray) {
        try {
            JSONObject jSONObject = new JSONObject();
            String strZ = this.i.z();
            if (strZ == null || strZ.equals("")) {
                this.j.s(this.c.d(), "CRITICAL: Couldn't finalise on a device ID! Using error device ID instead!");
            } else {
                jSONObject.put("g", strZ);
            }
            jSONObject.put("type", "meta");
            jSONObject.put("af", this.i.p());
            long jN = n();
            if (jN > 0) {
                jSONObject.put("_i", jN);
            }
            long jO = o();
            if (jO > 0) {
                jSONObject.put("_j", jO);
            }
            String strD = this.c.d();
            String strF = this.c.f();
            if (strD != null && strF != null) {
                jSONObject.put("id", strD);
                jSONObject.put("tk", strF);
                jSONObject.put("l_ts", p());
                jSONObject.put("f_ts", m());
                jSONObject.put("ct_pi", com.clevertap.android.sdk.m0.c.a(this.d, this.c, this.i, this.l).b().toString());
                jSONObject.put("ddnd", (this.i.K() && this.f2589e.i().J()) ? false : true);
                if (this.f.x()) {
                    jSONObject.put("bk", 1);
                    this.f.J(false);
                }
                jSONObject.put("rtl", com.clevertap.android.sdk.p0.a.d(this.h.c(this.d)));
                if (!this.f.B()) {
                    jSONObject.put("rct", this.f.p());
                    jSONObject.put("ait", this.f.f());
                }
                jSONObject.put("frs", this.f.z());
                this.f.P(false);
                try {
                    JSONObject jSONObjectG = g();
                    if (jSONObjectG != null && jSONObjectG.length() > 0) {
                        jSONObject.put("arp", jSONObjectG);
                    }
                } catch (Throwable th) {
                    this.j.t(this.c.d(), "Failed to attach ARP", th);
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    String strR = this.f.r();
                    if (strR != null) {
                        jSONObject2.put("us", strR);
                    }
                    String strO = this.f.o();
                    if (strO != null) {
                        jSONObject2.put("um", strO);
                    }
                    String strG = this.f.g();
                    if (strG != null) {
                        jSONObject2.put("uc", strG);
                    }
                    if (jSONObject2.length() > 0) {
                        jSONObject.put("ref", jSONObject2);
                    }
                } catch (Throwable th2) {
                    this.j.t(this.c.d(), "Failed to attach ref", th2);
                }
                JSONObject jSONObjectS = this.f.s();
                if (jSONObjectS != null && jSONObjectS.length() > 0) {
                    jSONObject.put("wzrk_ref", jSONObjectS);
                }
                if (this.f2589e.h() != null) {
                    d0.n("Attaching InAppFC to Header");
                    this.f2589e.h().c(context, jSONObject);
                } else {
                    this.j.s(this.c.d(), "controllerManager.getInAppFCManager() is NULL, not Attaching InAppFC to Header");
                }
                return "[" + jSONObject.toString() + ", " + jSONArray.toString().substring(1);
            }
            this.j.f(this.c.d(), "Account ID/token not found, unable to configure queue request");
            return null;
        } catch (Throwable th3) {
            this.j.t(this.c.d(), "CommsManager: Failed to attach header", th3);
            return jSONArray.toString();
        }
    }

    void z(Context context, EventGroup eventGroup, Runnable runnable) {
        InputStream inputStream;
        String strL = l(true, eventGroup);
        if (strL == null) {
            this.j.s(this.c.d(), "Unable to perform handshake, endpoint is null");
        }
        this.j.s(this.c.d(), "Performing handshake with " + strL);
        HttpsURLConnection httpsURLConnectionF = null;
        try {
            try {
                httpsURLConnectionF = f(strL);
                int responseCode = httpsURLConnectionF.getResponseCode();
                if (responseCode == 200) {
                    this.j.s(this.c.d(), "Received success from handshake :)");
                    if (A(context, httpsURLConnectionF)) {
                        this.j.s(this.c.d(), "We are not muted");
                        runnable.run();
                    }
                    if (httpsURLConnectionF != null) {
                        inputStream = httpsURLConnectionF.getInputStream();
                        inputStream.close();
                        httpsURLConnectionF.disconnect();
                        return;
                    }
                    return;
                }
                this.j.s(this.c.d(), "Invalid HTTP status code received for handshake - " + responseCode);
                if (httpsURLConnectionF != null) {
                    try {
                        httpsURLConnectionF.getInputStream().close();
                        httpsURLConnectionF.disconnect();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    this.j.t(this.c.d(), "Failed to perform handshake!", th);
                    if (0 == 0) {
                    } else {
                        inputStream = httpsURLConnectionF.getInputStream();
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            httpsURLConnectionF.getInputStream().close();
                            httpsURLConnectionF.disconnect();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
