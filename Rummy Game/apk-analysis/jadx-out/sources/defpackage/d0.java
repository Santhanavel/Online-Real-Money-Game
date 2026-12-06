package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.k0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d0<T extends k0> {
    private static final String k = "d0";
    private static final String l = "LWAAndroidSDK/3.0.1/Android/" + Build.VERSION.RELEASE + "/" + Build.MODEL;
    private HttpClient a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected HttpRequestBase f5580b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5581e;
    private String f;
    private Context i;
    private ag j;
    private int c = -1;
    private final List<Header> h = new ArrayList();
    protected final List<NameValuePair> d = new ArrayList(10);
    private String g = "3.0.1";

    public d0(Context context, ag agVar) {
        this.i = context;
        this.j = agVar;
        this.f5581e = k1.i(context);
        this.f = k1.b(context);
    }

    private static int a(HttpResponse httpResponse) {
        return httpResponse.getStatusLine().getStatusCode();
    }

    private static boolean j(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        return statusCode >= 500 && statusCode < 600;
    }

    private void p() throws AuthError {
        if (this.a == null) {
            this.a = e0.a();
            this.f5580b = g(n());
        }
    }

    private void q() {
        this.a.getParams().setParameter("http.useragent", l);
    }

    private void r() {
        q1.b(k, "Logging Request info.", "UserAgent = " + ((String) this.a.getParams().getParameter("http.useragent")));
        Header[] allHeaders = this.f5580b.getAllHeaders();
        if (allHeaders != null) {
            q1.i(k, "Number of Headers : " + allHeaders.length);
            for (Header header : allHeaders) {
                q1.b(k, "Header used for request: name=" + header.getName(), "val=" + header.getValue());
            }
        } else {
            q1.i(k, "No Headers");
        }
        m();
    }

    private void s() throws AuthError {
        v();
        u();
        t();
    }

    private void t() throws AuthError {
        if (!TextUtils.isEmpty(Build.MANUFACTURER) && !Build.MANUFACTURER.equals("unknown")) {
            this.d.add(new BasicNameValuePair("di.hw.name", Build.MANUFACTURER));
        }
        if (!TextUtils.isEmpty(Build.MODEL) && !Build.MODEL.equals("unknown")) {
            this.d.add(new BasicNameValuePair("di.hw.version", Build.MODEL));
        }
        this.d.add(new BasicNameValuePair("di.os.name", "Android"));
        if (!TextUtils.isEmpty(Build.VERSION.RELEASE) && !Build.VERSION.RELEASE.equals("unknown")) {
            this.d.add(new BasicNameValuePair("di.os.version", Build.VERSION.RELEASE));
        }
        this.d.add(new BasicNameValuePair("di.sdk.version", this.g));
    }

    private void u() throws AuthError {
        this.d.add(new BasicNameValuePair("app_name", this.f5581e));
        if (this.f != null) {
            this.d.add(new BasicNameValuePair(Constants.EXTRA_KEY_APP_VERSION, this.f));
        }
    }

    private void v() {
        List<BasicNameValuePair> listL = l();
        if (listL != null) {
            this.d.addAll(listL);
        }
    }

    private void w() throws AuthError {
        x();
        y();
    }

    private void x() {
        this.h.add(new BasicHeader("Accept-Encoding", "gzip, deflate"));
        this.h.add(new BasicHeader("Accept-Language", "en-us,en;q=0.5"));
        this.h.add(new BasicHeader("Accept", "application/xml,application/xhtml+xml,text/html,application/json;q=0.9,text/plain;q=0.8,image/png,*/*;q=0.5"));
        this.h.add(new BasicHeader("Accept-Charset", "utf-8, iso-8859-1, utf-16, *;q=0.7"));
    }

    private void y() {
        List<Header> listE = e();
        if (listE != null) {
            this.h.addAll(listE);
        }
    }

    public final T b() throws AuthError {
        p();
        q();
        s();
        w();
        try {
            h();
            Iterator<Header> it = this.h.iterator();
            while (it.hasNext()) {
                this.f5580b.addHeader(it.next());
            }
            HttpResponse httpResponseF = null;
            try {
                try {
                    try {
                        q1.i(k, "Request url: " + this.f5580b.getURI());
                        int i = 0;
                        while (i <= 2) {
                            httpResponseF = f();
                            if (!j(httpResponseF)) {
                                break;
                            }
                            if (i != 2) {
                                httpResponseF.getEntity().consumeContent();
                            }
                            String str = k;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Received ");
                            sb.append(a(httpResponseF));
                            sb.append(" error on request attempt ");
                            i++;
                            sb.append(i);
                            sb.append(" of ");
                            sb.append(3);
                            q1.j(str, sb.toString());
                        }
                        HttpClient httpClient = this.a;
                        if (httpClient != null) {
                            httpClient.getConnectionManager().closeIdleConnections(5L, TimeUnit.SECONDS);
                        }
                        if (this.f5580b != null) {
                            try {
                                k();
                            } catch (IOException e2) {
                                q1.h(k, "IOException consuming httppost entity content " + e2.toString());
                            }
                        }
                        return (T) c(httpResponseF);
                    } catch (Throwable th) {
                        HttpClient httpClient2 = this.a;
                        if (httpClient2 != null) {
                            httpClient2.getConnectionManager().closeIdleConnections(5L, TimeUnit.SECONDS);
                        }
                        if (this.f5580b != null) {
                            try {
                                k();
                            } catch (IOException e3) {
                                q1.h(k, "IOException consuming httppost entity content " + e3.toString());
                            }
                        }
                        throw th;
                    }
                } catch (ClientProtocolException e4) {
                    q1.h(k, "Received communication error when executing token request:" + e4.toString());
                    throw new AuthError("Received communication error when executing token request", e4, AuthError.ERROR_TYPE.ERROR_COM);
                }
            } catch (IOException e5) {
                q1.h(k, "Received IO error when executing token request:" + e5.toString());
                throw new AuthError("Received communication error when executing token request", e5, AuthError.ERROR_TYPE.ERROR_IO);
            } catch (IllegalStateException e6) {
                q1.h(k, "Received IllegalStateException error when executing token request:" + e6.toString());
                throw new AuthError("Received communication error when executing token request", e6, AuthError.ERROR_TYPE.ERROR_COM);
            }
        } catch (UnsupportedEncodingException e7) {
            throw new AuthError(e7.getMessage(), e7, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }

    protected abstract T c(HttpResponse httpResponse);

    protected abstract String d();

    protected abstract List<Header> e();

    HttpResponse f() throws IOException {
        if (this.c != -1) {
            HttpParams params = this.f5580b.getParams();
            HttpConnectionParams.setSoTimeout(params, this.c);
            this.f5580b.setParams(params);
        }
        r();
        return this.a.execute(this.f5580b);
    }

    protected HttpRequestBase g(String str) {
        return new HttpPost(str);
    }

    protected void h() throws AuthError, UnsupportedEncodingException {
        ((HttpPost) this.f5580b).setEntity(new UrlEncodedFormEntity(o()));
    }

    protected boolean i() {
        return false;
    }

    protected void k() throws IOException {
        ((HttpPost) this.f5580b).getEntity().consumeContent();
    }

    protected abstract List<BasicNameValuePair> l();

    protected abstract void m();

    String n() throws AuthError {
        String strD = d();
        try {
            k2 k2Var = new k2(this.i, this.j);
            k2Var.f(y.PANDA);
            k2Var.g(i());
            return new URL(k2Var.b() + strD).toString();
        } catch (MalformedURLException e2) {
            throw new AuthError("MalformedURLException", e2, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }

    List<NameValuePair> o() {
        for (NameValuePair nameValuePair : this.d) {
            if (nameValuePair != null) {
                q1.b(k, "Parameter Added to request", "name=" + nameValuePair.getName() + " val=" + nameValuePair.getValue());
            } else {
                q1.h(k, "Parameter Added to request was NULL");
            }
        }
        return this.d;
    }
}
