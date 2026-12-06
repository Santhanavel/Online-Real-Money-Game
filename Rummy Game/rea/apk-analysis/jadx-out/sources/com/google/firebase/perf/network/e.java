package com.google.firebase.perf.network;

import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: InstrURLConnectionBase.java */
/* JADX INFO: loaded from: classes2.dex */
class e {
    private static final com.google.firebase.perf.g.a f = com.google.firebase.perf.g.a.e();
    private final HttpURLConnection a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.metrics.d f4855b;
    private long c = -1;
    private long d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.perf.util.f f4856e;

    public e(HttpURLConnection httpURLConnection, com.google.firebase.perf.util.f fVar, com.google.firebase.perf.metrics.d dVar) {
        this.a = httpURLConnection;
        this.f4855b = dVar;
        this.f4856e = fVar;
        dVar.t(httpURLConnection.getURL().toString());
    }

    private void a0() {
        if (this.c == -1) {
            this.f4856e.e();
            long jD = this.f4856e.d();
            this.c = jD;
            this.f4855b.n(jD);
        }
        String strF = F();
        if (strF != null) {
            this.f4855b.j(strF);
        } else if (o()) {
            this.f4855b.j("POST");
        } else {
            this.f4855b.j("GET");
        }
    }

    public boolean A() {
        return this.a.getInstanceFollowRedirects();
    }

    public long B() {
        a0();
        return this.a.getLastModified();
    }

    public OutputStream C() throws IOException {
        try {
            OutputStream outputStream = this.a.getOutputStream();
            return outputStream != null ? new b(outputStream, this.f4855b, this.f4856e) : outputStream;
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public Permission D() throws IOException {
        try {
            return this.a.getPermission();
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public int E() {
        return this.a.getReadTimeout();
    }

    public String F() {
        return this.a.getRequestMethod();
    }

    public Map<String, List<String>> G() {
        return this.a.getRequestProperties();
    }

    public String H(String str) {
        return this.a.getRequestProperty(str);
    }

    public int I() throws IOException {
        a0();
        if (this.d == -1) {
            long jB = this.f4856e.b();
            this.d = jB;
            this.f4855b.s(jB);
        }
        try {
            int responseCode = this.a.getResponseCode();
            this.f4855b.k(responseCode);
            return responseCode;
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public String J() throws IOException {
        a0();
        if (this.d == -1) {
            long jB = this.f4856e.b();
            this.d = jB;
            this.f4855b.s(jB);
        }
        try {
            String responseMessage = this.a.getResponseMessage();
            this.f4855b.k(this.a.getResponseCode());
            return responseMessage;
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public URL K() {
        return this.a.getURL();
    }

    public boolean L() {
        return this.a.getUseCaches();
    }

    public void M(boolean z) {
        this.a.setAllowUserInteraction(z);
    }

    public void N(int i) {
        this.a.setChunkedStreamingMode(i);
    }

    public void O(int i) {
        this.a.setConnectTimeout(i);
    }

    public void P(boolean z) {
        this.a.setDefaultUseCaches(z);
    }

    public void Q(boolean z) {
        this.a.setDoInput(z);
    }

    public void R(boolean z) {
        this.a.setDoOutput(z);
    }

    public void S(int i) {
        this.a.setFixedLengthStreamingMode(i);
    }

    public void T(long j) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.a.setFixedLengthStreamingMode(j);
        }
    }

    public void U(long j) {
        this.a.setIfModifiedSince(j);
    }

    public void V(boolean z) {
        this.a.setInstanceFollowRedirects(z);
    }

    public void W(int i) {
        this.a.setReadTimeout(i);
    }

    public void X(String str) throws ProtocolException {
        this.a.setRequestMethod(str);
    }

    public void Y(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f4855b.u(str2);
        }
        this.a.setRequestProperty(str, str2);
    }

    public void Z(boolean z) {
        this.a.setUseCaches(z);
    }

    public void a(String str, String str2) {
        this.a.addRequestProperty(str, str2);
    }

    public void b() throws IOException {
        if (this.c == -1) {
            this.f4856e.e();
            long jD = this.f4856e.d();
            this.c = jD;
            this.f4855b.n(jD);
        }
        try {
            this.a.connect();
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public boolean b0() {
        return this.a.usingProxy();
    }

    public void c() {
        this.f4855b.r(this.f4856e.b());
        this.f4855b.b();
        this.a.disconnect();
    }

    public boolean d() {
        return this.a.getAllowUserInteraction();
    }

    public int e() {
        return this.a.getConnectTimeout();
    }

    public boolean equals(Object obj) {
        return this.a.equals(obj);
    }

    public Object f() throws IOException {
        a0();
        this.f4855b.k(this.a.getResponseCode());
        try {
            Object content = this.a.getContent();
            if (content instanceof InputStream) {
                this.f4855b.o(this.a.getContentType());
                return new a((InputStream) content, this.f4855b, this.f4856e);
            }
            this.f4855b.o(this.a.getContentType());
            this.f4855b.p(this.a.getContentLength());
            this.f4855b.r(this.f4856e.b());
            this.f4855b.b();
            return content;
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public Object g(Class[] clsArr) throws IOException {
        a0();
        this.f4855b.k(this.a.getResponseCode());
        try {
            Object content = this.a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f4855b.o(this.a.getContentType());
                return new a((InputStream) content, this.f4855b, this.f4856e);
            }
            this.f4855b.o(this.a.getContentType());
            this.f4855b.p(this.a.getContentLength());
            this.f4855b.r(this.f4856e.b());
            this.f4855b.b();
            return content;
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }

    public String h() {
        a0();
        return this.a.getContentEncoding();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public int i() {
        a0();
        return this.a.getContentLength();
    }

    public long j() {
        a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.a.getContentLengthLong();
        }
        return 0L;
    }

    public String k() {
        a0();
        return this.a.getContentType();
    }

    public long l() {
        a0();
        return this.a.getDate();
    }

    public boolean m() {
        return this.a.getDefaultUseCaches();
    }

    public boolean n() {
        return this.a.getDoInput();
    }

    public boolean o() {
        return this.a.getDoOutput();
    }

    public InputStream p() {
        a0();
        try {
            this.f4855b.k(this.a.getResponseCode());
        } catch (IOException unused) {
            f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.a.getErrorStream();
        return errorStream != null ? new a(errorStream, this.f4855b, this.f4856e) : errorStream;
    }

    public long q() {
        a0();
        return this.a.getExpiration();
    }

    public String r(int i) {
        a0();
        return this.a.getHeaderField(i);
    }

    public String s(String str) {
        a0();
        return this.a.getHeaderField(str);
    }

    public long t(String str, long j) {
        a0();
        return this.a.getHeaderFieldDate(str, j);
    }

    public String toString() {
        return this.a.toString();
    }

    public int u(String str, int i) {
        a0();
        return this.a.getHeaderFieldInt(str, i);
    }

    public String v(int i) {
        a0();
        return this.a.getHeaderFieldKey(i);
    }

    public long w(String str, long j) {
        a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.a.getHeaderFieldLong(str, j);
        }
        return 0L;
    }

    public Map<String, List<String>> x() {
        a0();
        return this.a.getHeaderFields();
    }

    public long y() {
        return this.a.getIfModifiedSince();
    }

    public InputStream z() throws IOException {
        a0();
        this.f4855b.k(this.a.getResponseCode());
        this.f4855b.o(this.a.getContentType());
        try {
            InputStream inputStream = this.a.getInputStream();
            return inputStream != null ? new a(inputStream, this.f4855b, this.f4856e) : inputStream;
        } catch (IOException e2) {
            this.f4855b.r(this.f4856e.b());
            h.d(this.f4855b);
            throw e2;
        }
    }
}
