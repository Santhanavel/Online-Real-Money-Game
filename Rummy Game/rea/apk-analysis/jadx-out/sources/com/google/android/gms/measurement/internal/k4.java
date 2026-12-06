package com.google.android.gms.measurement.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k4 implements Runnable {
    private final URL a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3930b;
    private final h4 c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f3931e;
    final /* synthetic */ l4 f;

    public k4(l4 l4Var, String str, URL url, byte[] bArr, Map map, h4 h4Var) {
        this.f = l4Var;
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.k(url);
        com.google.android.gms.common.internal.r.k(h4Var);
        this.a = url;
        this.f3930b = bArr;
        this.c = h4Var;
        this.d = str;
        this.f3931e = map;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0143  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:82:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00fe: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:45:0x00fc */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0104: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:47:0x0101 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException e2;
        Map map2;
        int i;
        j4 j4Var;
        n5 n5VarA;
        IOException iOException;
        int i2;
        Map map3;
        Map map4;
        InputStream inputStream;
        this.f.g();
        OutputStream outputStream = null;
        try {
            l4 l4Var = this.f;
            URLConnection uRLConnectionOpenConnection = this.a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            l4Var.a.z();
            httpURLConnection.setConnectTimeout(60000);
            l4Var.a.z();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map5 = this.f3931e;
                if (map5 != null) {
                    for (Map.Entry entry : map5.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (this.f3930b != null) {
                    byte[] bArrO = this.f.f3901b.e0().O(this.f3930b);
                    c4 c4VarV = this.f.a.b().v();
                    int length = bArrO.length;
                    c4VarV.b("Uploading data. size", Integer.valueOf(length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    try {
                        outputStream2.write(bArrO);
                        outputStream2.close();
                    } catch (IOException e3) {
                        e2 = e3;
                        map2 = null;
                        outputStream = outputStream2;
                        iOException = e2;
                        i2 = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e4) {
                                this.f.a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", f4.z(this.d), e4);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n5VarA = this.f.a.a();
                        j4Var = new j4(this.d, this.c, i2, iOException, null, map2, null);
                        n5VarA.z(j4Var);
                    } catch (Throwable th2) {
                        th = th2;
                        map = null;
                        outputStream = outputStream2;
                        i = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e5) {
                                this.f.a.b().r().c("Error closing HTTP compressed POST connection output stream. appId", f4.z(this.d), e5);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f.a.a().z(new j4(this.d, this.c, i, null, null, map, null));
                        throw th;
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i3 = inputStream.read(bArr);
                                    if (i3 <= 0) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i3);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                n5VarA = this.f.a.a();
                                j4Var = new j4(this.d, this.c, responseCode, null, byteArray, headerFields, null);
                            } catch (Throwable th3) {
                                th = th3;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                    } catch (IOException e6) {
                        map2 = null;
                        iOException = e6;
                        i2 = responseCode;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n5VarA = this.f.a.a();
                        j4Var = new j4(this.d, this.c, i2, iOException, null, map2, null);
                    } catch (Throwable th5) {
                        th = th5;
                        map = null;
                        i = responseCode;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f.a.a().z(new j4(this.d, this.c, i, null, null, map, null));
                        throw th;
                    }
                } catch (IOException e7) {
                    iOException = e7;
                    i2 = responseCode;
                    map2 = map4;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    n5VarA = this.f.a.a();
                    j4Var = new j4(this.d, this.c, i2, iOException, null, map2, null);
                } catch (Throwable th6) {
                    th = th6;
                    i = responseCode;
                    map = map3;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.f.a.a().z(new j4(this.d, this.c, i, null, null, map, null));
                    throw th;
                }
            } catch (IOException e8) {
                map2 = null;
                iOException = e8;
                i2 = 0;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                n5VarA = this.f.a.a();
                j4Var = new j4(this.d, this.c, i2, iOException, null, map2, null);
                n5VarA.z(j4Var);
            } catch (Throwable th7) {
                map = null;
                th = th7;
            }
            n5VarA.z(j4Var);
        } catch (IOException e9) {
            e2 = e9;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            map = null;
        }
    }
}
