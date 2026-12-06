package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfHttpClient {
    private FirebasePerfHttpClient() {
    }

    static <T> T a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            dVarC.j(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            return (T) httpClient.execute(httpHost, httpRequest, new f(responseHandler, fVar, dVarC));
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    static <T> T b(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            dVarC.j(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            return (T) httpClient.execute(httpHost, httpRequest, new f(responseHandler, fVar, dVarC), httpContext);
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    static <T> T c(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpUriRequest.getURI().toString());
            dVarC.j(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            return (T) httpClient.execute(httpUriRequest, new f(responseHandler, fVar, dVarC));
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    static <T> T d(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpUriRequest.getURI().toString());
            dVarC.j(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            return (T) httpClient.execute(httpUriRequest, new f(responseHandler, fVar, dVarC), httpContext);
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    static HttpResponse e(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            dVarC.j(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            dVarC.r(fVar.b());
            dVarC.k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a(httpResponseExecute);
            if (lA2 != null) {
                dVarC.p(lA2.longValue());
            }
            String strB = h.b(httpResponseExecute);
            if (strB != null) {
                dVarC.o(strB);
            }
            dVarC.b();
            return httpResponseExecute;
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return g(httpClient, httpUriRequest, new com.google.firebase.perf.util.f(), k.e());
    }

    static HttpResponse f(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            dVarC.j(httpRequest.getRequestLine().getMethod());
            Long lA = h.a(httpRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            dVarC.r(fVar.b());
            dVarC.k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a(httpResponseExecute);
            if (lA2 != null) {
                dVarC.p(lA2.longValue());
            }
            String strB = h.b(httpResponseExecute);
            if (strB != null) {
                dVarC.o(strB);
            }
            dVarC.b();
            return httpResponseExecute;
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    static HttpResponse g(HttpClient httpClient, HttpUriRequest httpUriRequest, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpUriRequest.getURI().toString());
            dVarC.j(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            dVarC.r(fVar.b());
            dVarC.k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a(httpResponseExecute);
            if (lA2 != null) {
                dVarC.p(lA2.longValue());
            }
            String strB = h.b(httpResponseExecute);
            if (strB != null) {
                dVarC.o(strB);
            }
            dVarC.b();
            return httpResponseExecute;
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    static HttpResponse h(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, com.google.firebase.perf.util.f fVar, k kVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(kVar);
        try {
            dVarC.t(httpUriRequest.getURI().toString());
            dVarC.j(httpUriRequest.getMethod());
            Long lA = h.a(httpUriRequest);
            if (lA != null) {
                dVarC.m(lA.longValue());
            }
            fVar.e();
            dVarC.n(fVar.d());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            dVarC.r(fVar.b());
            dVarC.k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = h.a(httpResponseExecute);
            if (lA2 != null) {
                dVarC.p(lA2.longValue());
            }
            String strB = h.b(httpResponseExecute);
            if (strB != null) {
                dVarC.o(strB);
            }
            dVarC.b();
            return httpResponseExecute;
        } catch (IOException e2) {
            dVarC.r(fVar.b());
            h.d(dVarC);
            throw e2;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return h(httpClient, httpUriRequest, httpContext, new com.google.firebase.perf.util.f(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) c(httpClient, httpUriRequest, responseHandler, new com.google.firebase.perf.util.f(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) d(httpClient, httpUriRequest, responseHandler, httpContext, new com.google.firebase.perf.util.f(), k.e());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return e(httpClient, httpHost, httpRequest, new com.google.firebase.perf.util.f(), k.e());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return f(httpClient, httpHost, httpRequest, httpContext, new com.google.firebase.perf.util.f(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) a(httpClient, httpHost, httpRequest, responseHandler, new com.google.firebase.perf.util.f(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) b(httpClient, httpHost, httpRequest, responseHandler, httpContext, new com.google.firebase.perf.util.f(), k.e());
    }
}
