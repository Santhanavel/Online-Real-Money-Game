package in.juspay.hypersdk.utils.network;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JuspayHttpResponse {
    private static final String LOG_TAG = "JuspayHttpResponse";
    public final Map<String, List<String>> headers;
    public final int responseCode;
    public final byte[] responsePayload;

    public JuspayHttpResponse(int i, byte[] bArr, Map<String, List<String>> map) {
        this.responseCode = i;
        this.responsePayload = bArr;
        this.headers = map;
    }

    public JuspayHttpResponse(HttpURLConnection httpURLConnection) throws IOException {
        this.responseCode = httpURLConnection.getResponseCode();
        this.headers = httpURLConnection.getHeaderFields();
        int i = this.responseCode;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(((i < 200 || i >= 300) && this.responseCode != 302) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream());
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                String contentEncoding = httpURLConnection.getContentEncoding();
                if (contentEncoding == null || !contentEncoding.equals("gzip")) {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = bufferedInputStream.read(bArr, 0, 1024);
                        if (i2 == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i2);
                        }
                    }
                    this.responsePayload = byteArrayOutputStream.toByteArray();
                } else {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(bufferedInputStream);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i3 = gZIPInputStream.read(bArr2);
                            if (i3 < 0) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr2, 0, i3);
                            }
                            try {
                                throw th;
                            } catch (Throwable th) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        this.responsePayload = byteArrayOutputStream.toByteArray();
                        gZIPInputStream.close();
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable th5) {
                                th3.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    }
                }
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                bufferedInputStream.close();
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th9) {
                    th7.addSuppressed(th9);
                }
                throw th8;
            }
        }
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("responseCode", this.responseCode);
            jSONObject.put("responsePayload", this.responsePayload);
            jSONObject.put("headers", this.headers);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }
}
