package com.google.firebase.perf.network;

import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: compiled from: InstrumentApacheHttpResponseHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class f<T> implements ResponseHandler<T> {
    private final ResponseHandler<? extends T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.util.f f4857b;
    private final com.google.firebase.perf.metrics.d c;

    public f(ResponseHandler<? extends T> responseHandler, com.google.firebase.perf.util.f fVar, com.google.firebase.perf.metrics.d dVar) {
        this.a = responseHandler;
        this.f4857b = fVar;
        this.c = dVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public T handleResponse(HttpResponse httpResponse) throws IOException {
        this.c.r(this.f4857b.b());
        this.c.k(httpResponse.getStatusLine().getStatusCode());
        Long lA = h.a(httpResponse);
        if (lA != null) {
            this.c.p(lA.longValue());
        }
        String strB = h.b(httpResponse);
        if (strB != null) {
            this.c.o(strB);
        }
        this.c.b();
        return this.a.handleResponse(httpResponse);
    }
}
