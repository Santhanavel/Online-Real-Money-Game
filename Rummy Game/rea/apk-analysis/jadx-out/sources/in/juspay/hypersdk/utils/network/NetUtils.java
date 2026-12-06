package in.juspay.hypersdk.utils.network;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import in.juspay.hypersdk.R;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public class NetUtils {
    private static String USER_AGENT;
    private int connectionTimeout;
    private int readTimeout;
    private final boolean sslPinningRequired;
    private SSLSocketFactory sslSocketFactory;

    static {
        String property = System.getProperty("http.agent");
        USER_AGENT = property;
        if (property == null || property.length() == 0) {
            USER_AGENT = "Juspay Express Checkout Android SDK";
        }
    }

    public NetUtils(int i, int i2) {
        this.connectionTimeout = i;
        this.readTimeout = i2;
        this.sslPinningRequired = false;
        this.sslSocketFactory = new JuspaySSLSocketFactory();
    }

    public NetUtils(int i, int i2, boolean z) {
        this.connectionTimeout = i;
        this.readTimeout = i2;
        this.sslPinningRequired = z;
        this.sslSocketFactory = new JuspaySSLSocketFactory();
    }

    public static HttpURLConnection doPut(Context context, URL url, byte[] bArr, Map<String, String> map, NetUtils netUtils) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setRequestMethod("PUT");
        httpURLConnection.setRequestProperty("X-App-Name", context.getString(R.string.godel_app_name));
        if ((httpURLConnection instanceof HttpsURLConnection) && netUtils.getSslSocketFactory() != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(netUtils.getSslSocketFactory());
        }
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.setRequestProperty(str, map.get(str));
            }
        }
        if (bArr != null) {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.flush();
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    @Keep
    public static String generateQueryString(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
        }
        return sb.toString();
    }

    private HttpURLConnection initAndGetConnection(URL url) {
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
        uRLConnection.setDoInput(true);
        uRLConnection.setDoOutput(true);
        uRLConnection.setReadTimeout(this.readTimeout);
        uRLConnection.setConnectTimeout(this.connectionTimeout);
        if ((uRLConnection instanceof HttpsURLConnection) && getSslSocketFactory() != null) {
            ((HttpsURLConnection) uRLConnection).setSSLSocketFactory(getSslSocketFactory());
        }
        uRLConnection.setRequestProperty("User-Agent", USER_AGENT);
        uRLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
        uRLConnection.setRequestProperty("X-Powered-By", "Juspay EC SDK for Android");
        return (HttpURLConnection) uRLConnection;
    }

    public HttpURLConnection deleteUrl(URL url) {
        return doDelete(url, null, "application/x-www-form-urlencoded", null);
    }

    public HttpURLConnection deleteUrl(URL url, Map<String, String> map) {
        return doDelete(url, generateQueryString(map).getBytes(), "application/x-www-form-urlencoded", null);
    }

    public HttpURLConnection deleteUrl(URL url, Map<String, String> map, String str) {
        return doDelete(url, str.getBytes(), "application/x-www-form-urlencoded", map);
    }

    public HttpURLConnection deleteUrl(URL url, Map<String, String> map, Map<String, String> map2) {
        return doDelete(url, generateQueryString(map2).getBytes(), "application/json", map);
    }

    public HttpURLConnection doDelete(URL url, byte[] bArr, String str, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionInitAndGetConnection = initAndGetConnection(url);
        httpURLConnectionInitAndGetConnection.setRequestMethod("DELETE");
        httpURLConnectionInitAndGetConnection.setRequestProperty("Content-Type", str);
        if ((httpURLConnectionInitAndGetConnection instanceof HttpsURLConnection) && getSslSocketFactory() != null) {
            ((HttpsURLConnection) httpURLConnectionInitAndGetConnection).setSSLSocketFactory(getSslSocketFactory());
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                httpURLConnectionInitAndGetConnection.setRequestProperty(str2, map.get(str2));
            }
        }
        if (bArr != null) {
            OutputStream outputStream = httpURLConnectionInitAndGetConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.flush();
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
        httpURLConnectionInitAndGetConnection.connect();
        return httpURLConnectionInitAndGetConnection;
    }

    public HttpURLConnection doGet(String str, Map<String, String> map, Map<String, String> map2) throws ProtocolException {
        String strGenerateQueryString = generateQueryString(map2);
        if (strGenerateQueryString.length() > 0) {
            str = str + "?" + strGenerateQueryString;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod("GET");
        if ((httpURLConnection instanceof HttpsURLConnection) && getSslSocketFactory() != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(getSslSocketFactory());
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                httpURLConnection.setRequestProperty(str2, map.get(str2));
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public HttpURLConnection doHead(String str, Map<String, String> map, Map<String, String> map2) throws ProtocolException {
        String strGenerateQueryString = generateQueryString(map2);
        if (strGenerateQueryString.length() > 0) {
            str = str + "?" + strGenerateQueryString;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod("HEAD");
        if ((httpURLConnection instanceof HttpsURLConnection) && getSslSocketFactory() != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(getSslSocketFactory());
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                httpURLConnection.setRequestProperty(str2, map.get(str2));
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public HttpURLConnection doPost(URL url, byte[] bArr, String str, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionInitAndGetConnection = initAndGetConnection(url);
        httpURLConnectionInitAndGetConnection.setRequestMethod("POST");
        httpURLConnectionInitAndGetConnection.setRequestProperty("Content-Type", str);
        if ((httpURLConnectionInitAndGetConnection instanceof HttpsURLConnection) && getSslSocketFactory() != null) {
            ((HttpsURLConnection) httpURLConnectionInitAndGetConnection).setSSLSocketFactory(getSslSocketFactory());
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                httpURLConnectionInitAndGetConnection.setRequestProperty(str2, map.get(str2));
            }
        }
        if (bArr != null) {
            OutputStream outputStream = httpURLConnectionInitAndGetConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.flush();
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
        httpURLConnectionInitAndGetConnection.connect();
        return httpURLConnectionInitAndGetConnection;
    }

    public byte[] fetchIfModified(String str, Map<String, String> map) throws ProtocolException {
        HttpURLConnection httpURLConnectionDoGet = doGet(str, map, null);
        if (httpURLConnectionDoGet.getResponseCode() == 200) {
            return new JuspayHttpResponse(httpURLConnectionDoGet).responsePayload;
        }
        return null;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public HttpURLConnection postForm(URL url, Map<String, String> map) {
        return doPost(url, generateQueryString(map).getBytes(), "application/x-www-form-urlencoded", null);
    }

    public <T> HttpURLConnection postJson(URL url, T t2) {
        return doPost(url, t2.toString().getBytes(), "application/json", null);
    }

    public HttpURLConnection postUrl(URL url) {
        return doPost(url, null, "application/x-www-form-urlencoded", null);
    }

    public HttpURLConnection postUrl(URL url, Map<String, String> map) {
        return doPost(url, generateQueryString(map).getBytes(), "application/x-www-form-urlencoded", null);
    }

    public HttpURLConnection postUrl(URL url, Map<String, String> map, String str) {
        return doPost(url, str.getBytes(), "application/x-www-form-urlencoded", map);
    }

    public HttpURLConnection postUrl(URL url, Map<String, String> map, Map<String, String> map2) {
        return doPost(url, generateQueryString(map2).getBytes(), "application/json", map);
    }

    public void setConnectionTimeout(int i) {
        this.connectionTimeout = i;
    }

    public void setReadTimeout(int i) {
        this.readTimeout = i;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }
}
