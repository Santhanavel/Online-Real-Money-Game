package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfUrlConnection {
    private FirebasePerfUrlConnection() {
    }

    static Object a(com.google.firebase.perf.util.h hVar, k kVar, com.google.firebase.perf.util.f fVar) throws IOException {
        fVar.e();
        long jD = fVar.d();
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            URLConnection uRLConnectionA = hVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, fVar, dVarC).getContent();
            }
            return uRLConnectionA instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionA, fVar, dVarC).getContent() : uRLConnectionA.getContent();
        } catch (IOException e2) {
            dVarC.n(jD);
            dVarC.r(fVar.b());
            dVarC.t(hVar.toString());
            h.d(dVarC);
            throw e2;
        }
    }

    static Object b(com.google.firebase.perf.util.h hVar, Class[] clsArr, k kVar, com.google.firebase.perf.util.f fVar) throws IOException {
        fVar.e();
        long jD = fVar.d();
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            URLConnection uRLConnectionA = hVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, fVar, dVarC).getContent(clsArr);
            }
            return uRLConnectionA instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionA, fVar, dVarC).getContent(clsArr) : uRLConnectionA.getContent(clsArr);
        } catch (IOException e2) {
            dVarC.n(jD);
            dVarC.r(fVar.b());
            dVarC.t(hVar.toString());
            h.d(dVarC);
            throw e2;
        }
    }

    static InputStream c(com.google.firebase.perf.util.h hVar, k kVar, com.google.firebase.perf.util.f fVar) throws IOException {
        fVar.e();
        long jD = fVar.d();
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            URLConnection uRLConnectionA = hVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, fVar, dVarC).getInputStream();
            }
            return uRLConnectionA instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionA, fVar, dVarC).getInputStream() : uRLConnectionA.getInputStream();
        } catch (IOException e2) {
            dVarC.n(jD);
            dVarC.r(fVar.b());
            dVarC.t(hVar.toString());
            h.d(dVarC);
            throw e2;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return a(new com.google.firebase.perf.util.h(url), k.e(), new com.google.firebase.perf.util.f());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new d((HttpsURLConnection) obj, new com.google.firebase.perf.util.f(), com.google.firebase.perf.metrics.d.c(k.e()));
        }
        return obj instanceof HttpURLConnection ? new c((HttpURLConnection) obj, new com.google.firebase.perf.util.f(), com.google.firebase.perf.metrics.d.c(k.e())) : obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return c(new com.google.firebase.perf.util.h(url), k.e(), new com.google.firebase.perf.util.f());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return b(new com.google.firebase.perf.util.h(url), clsArr, k.e(), new com.google.firebase.perf.util.f());
    }
}
