package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.datatransport.backend.cct.BuildConfig;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.cct.internal.j;
import com.google.android.datatransport.cct.internal.k;
import com.google.android.datatransport.cct.internal.m;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.f;
import com.google.android.datatransport.runtime.backends.l;
import com.google.android.datatransport.runtime.i;
import com.google.firebase.encoders.EncodingException;
import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: CctTransportBackend.java */
/* JADX INFO: loaded from: classes2.dex */
final class d implements l {
    private final com.google.firebase.encoders.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f3276b;
    private final Context c;
    final URL d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.a0.a f3277e;
    private final com.google.android.datatransport.runtime.a0.a f;
    private final int g;

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class a {
        final URL a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j f3278b;
        final String c;

        a(URL url, j jVar, String str) {
            this.a = url;
            this.f3278b = jVar;
            this.c = str;
        }

        a a(URL url) {
            return new a(url, this.f3278b, this.c);
        }
    }

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class b {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final URL f3279b;
        final long c;

        b(int i, URL url, long j) {
            this.a = i;
            this.f3279b = url;
            this.c = j;
        }
    }

    d(Context context, com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, int i) {
        this.a = j.b();
        this.c = context;
        this.f3276b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = m(c.c);
        this.f3277e = aVar2;
        this.f = aVar;
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b c(a aVar) throws IOException {
        com.google.android.datatransport.runtime.x.a.f("CctTransportBackend", "Making request to: %s", aVar.a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", BuildConfig.VERSION_NAME));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.a.a(aVar.f3278b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    com.google.android.datatransport.runtime.x.a.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    com.google.android.datatransport.runtime.x.a.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    com.google.android.datatransport.runtime.x.a.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamL = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, m.b(new BufferedReader(new InputStreamReader(inputStreamL))).c());
                            if (inputStreamL != null) {
                                inputStreamL.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamL != null) {
                                try {
                                    inputStreamL.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (EncodingException e2) {
            e = e2;
            com.google.android.datatransport.runtime.x.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(LogSeverity.WARNING_VALUE, null, 0L);
        } catch (ConnectException e3) {
            e = e3;
            com.google.android.datatransport.runtime.x.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(LogSeverity.ERROR_VALUE, null, 0L);
        } catch (UnknownHostException e4) {
            e = e4;
            com.google.android.datatransport.runtime.x.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(LogSeverity.ERROR_VALUE, null, 0L);
        } catch (IOException e5) {
            e = e5;
            com.google.android.datatransport.runtime.x.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(LogSeverity.WARNING_VALUE, null, 0L);
        }
    }

    private static int d(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int e(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    private static int f(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            com.google.android.datatransport.runtime.x.a.d("CctTransportBackend", "Unable to find version code for package", e2);
            return -1;
        }
    }

    private j g(f fVar) {
        k.a aVarJ;
        HashMap map = new HashMap();
        for (com.google.android.datatransport.runtime.j jVar : fVar.b()) {
            String strJ = jVar.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(jVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(jVar);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            com.google.android.datatransport.runtime.j jVar2 = (com.google.android.datatransport.runtime.j) ((List) entry.getValue()).get(0);
            com.google.android.datatransport.cct.internal.l.a aVarA = com.google.android.datatransport.cct.internal.l.a();
            aVarA.f(QosTier.DEFAULT);
            aVarA.g(this.f.a());
            aVarA.h(this.f3277e.a());
            ClientInfo.a aVarA2 = ClientInfo.a();
            aVarA2.c(ClientInfo.ClientType.ANDROID_FIREBASE);
            com.google.android.datatransport.cct.internal.a.AbstractC0213a abstractC0213aA = com.google.android.datatransport.cct.internal.a.a();
            abstractC0213aA.m(Integer.valueOf(jVar2.g("sdk-version")));
            abstractC0213aA.j(jVar2.b("model"));
            abstractC0213aA.f(jVar2.b("hardware"));
            abstractC0213aA.d(jVar2.b("device"));
            abstractC0213aA.l(jVar2.b("product"));
            abstractC0213aA.k(jVar2.b("os-uild"));
            abstractC0213aA.h(jVar2.b("manufacturer"));
            abstractC0213aA.e(jVar2.b("fingerprint"));
            abstractC0213aA.c(jVar2.b("country"));
            abstractC0213aA.g(jVar2.b("locale"));
            abstractC0213aA.i(jVar2.b("mcc_mnc"));
            abstractC0213aA.b(jVar2.b("application_build"));
            aVarA2.b(abstractC0213aA.a());
            aVarA.b(aVarA2.a());
            try {
                aVarA.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarA.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (com.google.android.datatransport.runtime.j jVar3 : (List) entry.getValue()) {
                i iVarE = jVar3.e();
                com.google.android.datatransport.b bVarB = iVarE.b();
                if (bVarB.equals(com.google.android.datatransport.b.b("proto"))) {
                    aVarJ = k.j(iVarE.a());
                } else if (bVarB.equals(com.google.android.datatransport.b.b("json"))) {
                    aVarJ = k.i(new String(iVarE.a(), Charset.forName("UTF-8")));
                } else {
                    com.google.android.datatransport.runtime.x.a.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", bVarB);
                }
                aVarJ.c(jVar3.f());
                aVarJ.d(jVar3.k());
                aVarJ.h(jVar3.h("tz-offset"));
                NetworkConnectionInfo.a aVarA3 = NetworkConnectionInfo.a();
                aVarA3.c(NetworkConnectionInfo.NetworkType.forNumber(jVar3.g("net-type")));
                aVarA3.b(NetworkConnectionInfo.MobileSubtype.forNumber(jVar3.g("mobile-subtype")));
                aVarJ.e(aVarA3.a());
                if (jVar3.d() != null) {
                    aVarJ.b(jVar3.d());
                }
                arrayList3.add(aVarJ.a());
            }
            aVarA.c(arrayList3);
            arrayList2.add(aVarA.a());
        }
        return j.a(arrayList2);
    }

    private static TelephonyManager h(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long i() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
    }

    static /* synthetic */ a k(a aVar, b bVar) {
        URL url = bVar.f3279b;
        if (url == null) {
            return null;
        }
        com.google.android.datatransport.runtime.x.a.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f3279b);
    }

    private static InputStream l(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException("Invalid url: " + str, e2);
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.l
    public BackendResponse a(f fVar) {
        j jVarG = g(fVar);
        URL urlM = this.d;
        String strD = null;
        if (fVar.c() != null) {
            try {
                c cVarC = c.c(fVar.c());
                strD = cVarC.d() != null ? cVarC.d() : null;
                if (cVarC.e() != null) {
                    urlM = m(cVarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.a();
            }
        }
        try {
            b bVar = (b) com.google.android.datatransport.runtime.y.b.a(5, new a(urlM, jVarG, strD), new com.google.android.datatransport.runtime.y.a() { // from class: com.google.android.datatransport.cct.a
                @Override // com.google.android.datatransport.runtime.y.a
                public final Object apply(Object obj) {
                    return this.a.c((d.a) obj);
                }
            }, new com.google.android.datatransport.runtime.y.c() { // from class: com.google.android.datatransport.cct.b
                @Override // com.google.android.datatransport.runtime.y.c
                public final Object a(Object obj, Object obj2) {
                    return d.k((d.a) obj, (d.b) obj2);
                }
            });
            if (bVar.a == 200) {
                return BackendResponse.e(bVar.c);
            }
            if (bVar.a < 500 && bVar.a != 404) {
                return bVar.a == 400 ? BackendResponse.d() : BackendResponse.a();
            }
            return BackendResponse.f();
        } catch (IOException e2) {
            com.google.android.datatransport.runtime.x.a.d("CctTransportBackend", "Could not make request to the backend", e2);
            return BackendResponse.f();
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.l
    public com.google.android.datatransport.runtime.j b(com.google.android.datatransport.runtime.j jVar) {
        NetworkInfo activeNetworkInfo = this.f3276b.getActiveNetworkInfo();
        com.google.android.datatransport.runtime.j.a aVarL = jVar.l();
        aVarL.a("sdk-version", Build.VERSION.SDK_INT);
        aVarL.c("model", Build.MODEL);
        aVarL.c("hardware", Build.HARDWARE);
        aVarL.c("device", Build.DEVICE);
        aVarL.c("product", Build.PRODUCT);
        aVarL.c("os-uild", Build.ID);
        aVarL.c("manufacturer", Build.MANUFACTURER);
        aVarL.c("fingerprint", Build.FINGERPRINT);
        aVarL.b("tz-offset", i());
        aVarL.a("net-type", e(activeNetworkInfo));
        aVarL.a("mobile-subtype", d(activeNetworkInfo));
        aVarL.c("country", Locale.getDefault().getCountry());
        aVarL.c("locale", Locale.getDefault().getLanguage());
        aVarL.c("mcc_mnc", h(this.c).getSimOperator());
        aVarL.c("application_build", Integer.toString(f(this.c)));
        return aVarL.d();
    }

    d(Context context, com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2) {
        this(context, aVar, aVar2, 40000);
    }
}
