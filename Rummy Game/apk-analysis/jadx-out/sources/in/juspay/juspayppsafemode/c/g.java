package in.juspay.juspayppsafemode.c;

import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static String d;
    public int a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5674b = 10000;
    public SSLSocketFactory c = new a(this);

    public class a extends d {
        public a(g gVar) {
        }
    }

    static {
        String property = System.getProperty("http.agent");
        d = property;
        if (property == null || property.length() == 0) {
            d = "Juspay Safe Mode Android SDK";
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    public final b a(HttpURLConnection httpURLConnection) throws Throwable {
        Map<String, List<String>> headerFields;
        Map<String, List<String>> map;
        IOException iOException;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = -1;
        BufferedInputStream bufferedInputStream = null;
        byteArray = null;
        byte[] byteArray = null;
        bufferedInputStream = null;
        try {
            try {
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                headerFields = httpURLConnection.getHeaderFields();
                try {
                    BufferedInputStream bufferedInputStream2 = ((responseCode < 200 || responseCode >= 300) && responseCode != 302) ? new BufferedInputStream(httpURLConnection.getErrorStream()) : new BufferedInputStream(httpURLConnection.getInputStream());
                    try {
                        String contentEncoding = httpURLConnection.getContentEncoding();
                        if (contentEncoding == null || !contentEncoding.equals("gzip")) {
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int i2 = bufferedInputStream2.read(bArr2, 0, 1024);
                                if (i2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i2);
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        } else {
                            GZIPInputStream gZIPInputStream = new GZIPInputStream(bufferedInputStream2);
                            byte[] bArr3 = new byte[1024];
                            while (true) {
                                try {
                                    int i3 = gZIPInputStream.read(bArr3);
                                    if (i3 < 0) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr3, 0, i3);
                                } catch (Throwable th) {
                                    gZIPInputStream.close();
                                    throw th;
                                }
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            gZIPInputStream.close();
                        }
                        bufferedInputStream2.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        httpURLConnection.disconnect();
                        i = responseCode;
                    } catch (IOException e2) {
                        bArr = byteArray;
                        bufferedInputStream = bufferedInputStream2;
                        map = headerFields;
                        iOException = e2;
                        Log.e("RestClient", "Error while calling the API", iOException);
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        httpURLConnection.disconnect();
                        byteArray = bArr;
                        headerFields = map;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    map = headerFields;
                    iOException = e;
                    bArr = null;
                    Log.e("RestClient", "Error while calling the API", iOException);
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    httpURLConnection.disconnect();
                    byteArray = bArr;
                    headerFields = map;
                    return new b(i, headerFields, byteArray);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e4) {
            e = e4;
            headerFields = null;
        }
        return new b(i, headerFields, byteArray);
    }

    public final HttpURLConnection a(URL url) {
        SSLSocketFactory sSLSocketFactory;
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
        uRLConnection.setDoInput(true);
        uRLConnection.setDoOutput(true);
        uRLConnection.setReadTimeout(this.f5674b);
        uRLConnection.setConnectTimeout(this.a);
        if ((uRLConnection instanceof HttpsURLConnection) && (sSLSocketFactory = this.c) != null) {
            ((HttpsURLConnection) uRLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        uRLConnection.setRequestProperty("User-Agent", d);
        uRLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
        uRLConnection.setRequestProperty("X-Powered-By", "Juspay EC SDK for Android");
        return (HttpURLConnection) uRLConnection;
    }

    public b a(URL url, Map<String, String> map) {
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
        byte[] bytes = sb.toString().getBytes();
        try {
            HttpURLConnection httpURLConnectionA = a(url);
            Log.d("RestClient", "POST:: " + url.toString());
            httpURLConnectionA.setRequestMethod("POST");
            httpURLConnectionA.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            if ((httpURLConnectionA instanceof HttpsURLConnection) && this.c != null) {
                ((HttpsURLConnection) httpURLConnectionA).setSSLSocketFactory(this.c);
            }
            if (bytes != null) {
                OutputStream outputStream = httpURLConnectionA.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
            }
            Log.d("RestClient", "Payload:: " + new String(bytes));
            return a(httpURLConnectionA);
        } catch (Exception unused) {
            return new b(-1, null, null);
        }
    }
}
