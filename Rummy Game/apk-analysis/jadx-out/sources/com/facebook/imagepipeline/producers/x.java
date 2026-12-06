package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends com.facebook.imagepipeline.producers.c<c> {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2950b;
    private final Map<String, String> c;
    private final ExecutorService d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.common.time.b f2951e;

    /* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
    class a implements Runnable {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0.a f2952b;

        a(c cVar, j0.a aVar) {
            this.a = cVar;
            this.f2952b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            x.this.j(this.a, this.f2952b);
        }
    }

    /* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
    class b extends e {
        final /* synthetic */ Future a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0.a f2953b;

        b(x xVar, Future future, j0.a aVar) {
            this.a = future;
            this.f2953b = aVar;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            if (this.a.cancel(false)) {
                this.f2953b.a();
            }
        }
    }

    /* JADX INFO: compiled from: HttpUrlConnectionNetworkFetcher.java */
    public static class c extends w {
        private long f;
        private long g;
        private long h;

        public c(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
            super(lVar, o0Var);
        }
    }

    public x(int i) {
        this(null, null, RealtimeSinceBootClock.get());
        this.a = i;
    }

    private HttpURLConnection g(Uri uri, int i) throws IOException {
        HttpURLConnection httpURLConnectionO = o(uri);
        String str = this.f2950b;
        if (str != null) {
            httpURLConnectionO.setRequestProperty("User-Agent", str);
        }
        Map<String, String> map = this.c;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionO.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        httpURLConnectionO.setConnectTimeout(this.a);
        int responseCode = httpURLConnectionO.getResponseCode();
        if (m(responseCode)) {
            return httpURLConnectionO;
        }
        if (!l(responseCode)) {
            httpURLConnectionO.disconnect();
            throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
        }
        String headerField = httpURLConnectionO.getHeaderField("Location");
        httpURLConnectionO.disconnect();
        Uri uri2 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i <= 0 || uri2 == null || p1.b.d.c.j.a(uri2.getScheme(), scheme)) {
            throw new IOException(i == 0 ? h("URL %s follows too many redirects", uri.toString()) : h("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        return g(uri2, i - 1);
    }

    private static String h(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    private static boolean l(int i) {
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    private static boolean m(int i) {
        return i >= 200 && i < 300;
    }

    static HttpURLConnection o(Uri uri) throws IOException {
        return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(com.facebook.common.util.d.n(uri).openConnection()));
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c e(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        return new c(lVar, o0Var);
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, j0.a aVar) {
        cVar.f = this.f2951e.now();
        cVar.b().f(new b(this, this.d.submit(new a(cVar, aVar)), aVar));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0048  */
    /* JADX WARN: Code duplicated, block: B:39:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[SYNTHETIC] */
    void j(c cVar, j0.a aVar) throws Throwable {
        HttpURLConnection httpURLConnectionG;
        InputStream inputStream = null;
        try {
            httpURLConnectionG = g(cVar.g(), 5);
            try {
                try {
                    cVar.g = this.f2951e.now();
                    if (httpURLConnectionG != null) {
                        inputStream = httpURLConnectionG.getInputStream();
                        aVar.b(inputStream, -1);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (httpURLConnectionG == null) {
                        return;
                    }
                } catch (IOException e2) {
                    e = e2;
                    aVar.onFailure(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (httpURLConnectionG == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                if (httpURLConnectionG != null) {
                    throw th;
                }
                httpURLConnectionG.disconnect();
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            httpURLConnectionG = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionG = null;
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnectionG != null) {
                throw th;
            }
            httpURLConnectionG.disconnect();
            throw th;
        }
        httpURLConnectionG.disconnect();
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Map<String, String> c(c cVar, int i) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(cVar.g - cVar.f));
        map.put("fetch_time", Long.toString(cVar.h - cVar.g));
        map.put("total_time", Long.toString(cVar.h - cVar.f));
        map.put("image_size", Integer.toString(i));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void a(c cVar, int i) {
        cVar.h = this.f2951e.now();
    }

    x(String str, Map<String, String> map, com.facebook.common.time.b bVar) {
        this.d = Executors.newFixedThreadPool(3);
        this.f2951e = bVar;
        this.c = map;
        this.f2950b = str;
    }
}
