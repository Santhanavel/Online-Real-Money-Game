package defpackage;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.gameskraft.rummyculture.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.util.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 implements k0 {
    private static final String c = "a0";
    private final HttpResponse a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f815b;

    public a0(HttpResponse httpResponse) {
        this.a = httpResponse;
    }

    private String d(HttpEntity httpEntity) throws Throwable {
        InputStream content;
        try {
            content = httpEntity.getContent();
            try {
                if (j(httpEntity)) {
                    content = new GZIPInputStream(content);
                }
                if (httpEntity.getContentLength() > 2147483647L) {
                    throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");
                }
                String contentCharSet = EntityUtils.getContentCharSet(httpEntity);
                if (contentCharSet == null) {
                    contentCharSet = "UTF-8";
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = content.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                String str = new String(byteArrayOutputStream.toByteArray(), contentCharSet);
                if (content != null) {
                    content.close();
                }
                return str;
            } catch (Throwable th) {
                th = th;
                if (content != null) {
                    content.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            content = null;
        }
    }

    private boolean j(HttpEntity httpEntity) {
        Header contentEncoding = httpEntity.getContentEncoding();
        if (contentEncoding != null) {
            for (HeaderElement headerElement : contentEncoding.getElements()) {
                if (headerElement.getName().equalsIgnoreCase("gzip")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean k(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        return statusCode >= 500 && statusCode <= 599;
    }

    public int a() throws AuthError {
        try {
            return this.a.getStatusLine().getStatusCode();
        } catch (NullPointerException e2) {
            throw new AuthError("StatusLine is null", e2, AuthError.ERROR_TYPE.ERROR_COM);
        }
    }

    protected long b(JSONObject jSONObject) {
        long j;
        long j2 = 0;
        try {
            if (!jSONObject.has("token_expires_in")) {
                if (jSONObject.has("expires_in")) {
                    j = jSONObject.getLong("expires_in");
                } else {
                    q1.j(c, "Unable to find expiration time in JSON response, AccessToken will not expire locally");
                }
                return j2 * 1000;
            }
            j = jSONObject.getLong("token_expires_in");
            j2 = j;
        } catch (JSONException unused) {
            q1.h(c, "Unable to parse expiration time in JSON response, AccessToken will not expire locally");
        }
        return j2 * 1000;
    }

    public abstract String c();

    protected HttpResponse e() {
        return this.a;
    }

    protected JSONObject f() throws JSONException, IOException {
        this.f815b = d(this.a.getEntity()).trim();
        q1.b(c, "Entity Extracted", "entity=" + this.f815b);
        JSONObject jSONObject = new JSONObject(this.f815b);
        JSONObject jSONObjectG = g(jSONObject);
        i(jSONObject);
        return jSONObjectG;
    }

    protected JSONObject g(JSONObject jSONObject) throws JSONException {
        return jSONObject.getJSONObject("response");
    }

    public void h() throws AuthError {
        String str = "";
        try {
            try {
                try {
                    if (k(this.a)) {
                        str = "500 error (status=" + a() + ")";
                    }
                    JSONObject jSONObjectF = f();
                    n(jSONObjectF);
                    m(jSONObjectF);
                    l(jSONObjectF);
                    try {
                        this.a.getEntity().getContent().close();
                    } catch (IOException e2) {
                        q1.h(c, "IOException closing response " + e2.toString());
                    } catch (IllegalStateException e3) {
                        q1.i(c, "IllegalStateException closing response " + e3.toString());
                    }
                } catch (IOException e4) {
                    q1.h(c, "Exception accessing " + str + " response:" + e4.toString());
                    throw new AuthError(e4.getMessage(), e4, AuthError.ERROR_TYPE.ERROR_COM);
                }
            } catch (ParseException e5) {
                q1.h(c, "Exception parsing " + str + " response:" + e5.toString());
                throw new AuthError(e5.getMessage(), e5, AuthError.ERROR_TYPE.ERROR_PARSE);
            } catch (JSONException e6) {
                if (this.f815b != null && this.f815b.contains("!DOCTYPE html")) {
                    q1.h(c, "Server sending back default error page - BAD request");
                    throw new AuthError("Server sending back default error page - BAD request", e6, AuthError.ERROR_TYPE.ERROR_JSON);
                }
                q1.j(c, "JSON exception parsing " + str + " response:" + e6.toString());
                String str2 = c;
                StringBuilder sb = new StringBuilder();
                sb.append("JSON exception html = ");
                sb.append(this.f815b);
                q1.j(str2, sb.toString());
                throw new AuthError(e6.getMessage(), e6, AuthError.ERROR_TYPE.ERROR_JSON);
            }
        } catch (Throwable th) {
            try {
                this.a.getEntity().getContent().close();
            } catch (IOException e7) {
                q1.h(c, "IOException closing response " + e7.toString());
            } catch (IllegalStateException e8) {
                q1.i(c, "IllegalStateException closing response " + e8.toString());
            }
            throw th;
        }
    }

    protected void i(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("request_id");
            q1.b(c, "ExchangeRepsonse", "requestId=" + string);
        } catch (JSONException unused) {
            q1.j(c, "No RequestId in JSON response");
        }
    }

    protected void l(JSONObject jSONObject) throws AuthError {
        JSONException e2;
        String string;
        ParseException e3;
        try {
            string = jSONObject.getString("force_update");
            if (string != null) {
                try {
                    if (string.equals(BuildConfig.DISABLE_CONSOLE)) {
                        String strC = c();
                        q1.h(c, "Force update requested ver:" + strC);
                        throw new AuthError("Server denied request, requested Force Update ver:" + strC, null, AuthError.ERROR_TYPE.ERROR_FORCE_UPDATE);
                    }
                } catch (ParseException e4) {
                    e3 = e4;
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    q1.h(c, "JSON parsing exception force update parsing response:" + e3.toString());
                    throw new AuthError(e3.getMessage(), e3, AuthError.ERROR_TYPE.ERROR_PARSE);
                } catch (JSONException e5) {
                    e2 = e5;
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    q1.h(c, "JSON exception parsing force update response:" + e2.toString());
                    throw new AuthError(e2.getMessage(), e2, AuthError.ERROR_TYPE.ERROR_JSON);
                }
            }
        } catch (ParseException e6) {
            e3 = e6;
            string = null;
        } catch (JSONException e7) {
            e2 = e7;
            string = null;
        }
    }

    protected abstract void m(JSONObject jSONObject) throws JSONException, AuthError, IOException;

    protected abstract void n(JSONObject jSONObject) throws JSONException, AuthError;
}
