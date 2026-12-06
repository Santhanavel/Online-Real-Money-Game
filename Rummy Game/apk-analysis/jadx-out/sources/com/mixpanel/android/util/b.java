package com.mixpanel.android.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: HttpService.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements RemoteService {
    private static boolean a;

    /* JADX INFO: compiled from: HttpService.java */
    class a implements Runnable {
        a(b bVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InetAddress byName = InetAddress.getByName("api.mixpanel.com");
                InetAddress byName2 = InetAddress.getByName("decide.mixpanel.com");
                boolean unused = b.a = byName.isLoopbackAddress() || byName.isAnyLocalAddress() || byName2.isLoopbackAddress() || byName2.isAnyLocalAddress();
                if (b.a) {
                    c.i("MixpanelAPI.Message", "AdBlocker is enabled. Won't be able to use Mixpanel services.");
                }
            } catch (Exception unused2) {
            }
        }
    }

    private boolean f(d dVar) {
        if (dVar == null) {
            return false;
        }
        try {
            return dVar.a();
        } catch (Exception e2) {
            c.j("MixpanelAPI.Message", "Client State should not throw exception, will assume is not on offline mode", e2);
            return false;
        }
    }

    private static byte[] g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0049 A[Catch: all -> 0x00da, IOException -> 0x00dd, EOFException -> 0x00e3, TryCatch #15 {EOFException -> 0x00e3, IOException -> 0x00dd, all -> 0x00da, blocks: (B:9:0x0033, B:11:0x0037, B:12:0x003d, B:14:0x0049, B:15:0x0056, B:17:0x005c, B:18:0x0074, B:33:0x00be), top: B:125:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x005c A[Catch: all -> 0x00da, IOException -> 0x00dd, EOFException -> 0x00e3, LOOP:1: B:15:0x0056->B:17:0x005c, LOOP_END, TryCatch #15 {EOFException -> 0x00e3, IOException -> 0x00dd, all -> 0x00da, blocks: (B:9:0x0033, B:11:0x0037, B:12:0x003d, B:14:0x0049, B:15:0x0056, B:17:0x005c, B:18:0x0074, B:33:0x00be), top: B:125:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00be A[Catch: all -> 0x00da, IOException -> 0x00dd, EOFException -> 0x00e3, TRY_ENTER, TRY_LEAVE, TryCatch #15 {EOFException -> 0x00e3, IOException -> 0x00dd, all -> 0x00da, blocks: (B:9:0x0033, B:11:0x0037, B:12:0x003d, B:14:0x0049, B:15:0x0056, B:17:0x005c, B:18:0x0074, B:33:0x00be), top: B:125:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8 A[Catch: all -> 0x010f, TryCatch #7 {all -> 0x010f, blocks: (B:56:0x00f0, B:58:0x00f8, B:60:0x0100, B:61:0x010d, B:62:0x010e), top: B:108:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0152  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // com.mixpanel.android.util.RemoteService
    public byte[] a(String str, Map<String, Object> map, SSLSocketFactory sSLSocketFactory) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        OutputStream outputStream;
        ?? bufferedOutputStream;
        ?? r9;
        Uri.Builder builder;
        c.i("MixpanelAPI.Message", "Attempting request to " + str);
        int i = 0;
        HttpURLConnection httpURLConnection2 = null;
         = 0;
         = 0;
        ?? r2 = 0;
        byte[] bArrG = null;
        boolean z = false;
        while (i < 3 && !z) {
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
                if (sSLSocketFactory != null) {
                    try {
                        if (httpURLConnection instanceof HttpsURLConnection) {
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
                        }
                        httpURLConnection.setConnectTimeout(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                        httpURLConnection.setReadTimeout(30000);
                        if (map != null) {
                            builder = new Uri.Builder();
                            for (Map.Entry<String, Object> entry : map.entrySet()) {
                                builder.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                            }
                            String encodedQuery = builder.build().getEncodedQuery();
                            httpURLConnection.setFixedLengthStreamingMode(encodedQuery.getBytes().length);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setRequestMethod("POST");
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                bufferedOutputStream = new BufferedOutputStream(outputStream);
                                try {
                                    bufferedOutputStream.write(encodedQuery.getBytes("UTF-8"));
                                    bufferedOutputStream.flush();
                                    bufferedOutputStream.close();
                                    outputStream.close();
                                    inputStream = httpURLConnection.getInputStream();
                                    try {
                                        bArrG = g(inputStream);
                                        inputStream.close();
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        z = true;
                                    } catch (EOFException unused) {
                                        outputStream = null;
                                        bufferedOutputStream = outputStream;
                                        try {
                                            c.a("MixpanelAPI.Message", "Failure to connect, likely caused by a known issue with Android lib. Retrying.");
                                            i++;
                                            if (bufferedOutputStream != 0) {
                                                try {
                                                    bufferedOutputStream.close();
                                                } catch (IOException unused2) {
                                                }
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException unused3) {
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException unused4) {
                                                }
                                            }
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            r2 = bufferedOutputStream;
                                            if (r2 != 0) {
                                                try {
                                                    r2.close();
                                                } catch (IOException unused5) {
                                                }
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException unused6) {
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException unused7) {
                                                }
                                            }
                                            if (httpURLConnection == null) {
                                                throw th;
                                            }
                                            httpURLConnection.disconnect();
                                            throw th;
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        outputStream = null;
                                        r9 = outputStream;
                                        httpURLConnection2 = httpURLConnection;
                                        bufferedOutputStream = r9;
                                        if (httpURLConnection2 != null) {
                                            try {
                                                if (httpURLConnection2.getResponseCode() >= 500) {
                                                    throw new RemoteService.ServiceUnavailableException("Service Unavailable", httpURLConnection2.getHeaderField("Retry-After"));
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                httpURLConnection = httpURLConnection2;
                                                r2 = bufferedOutputStream;
                                                if (r2 != 0) {
                                                    r2.close();
                                                }
                                                if (outputStream != null) {
                                                    outputStream.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (httpURLConnection == null) {
                                                    throw th;
                                                }
                                                httpURLConnection.disconnect();
                                                throw th;
                                            }
                                        }
                                        throw e;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        outputStream = null;
                                    }
                                } catch (EOFException unused8) {
                                    inputStream = null;
                                    bufferedOutputStream = bufferedOutputStream;
                                    c.a("MixpanelAPI.Message", "Failure to connect, likely caused by a known issue with Android lib. Retrying.");
                                    i++;
                                    if (bufferedOutputStream != 0) {
                                        bufferedOutputStream.close();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    inputStream = null;
                                    r9 = bufferedOutputStream;
                                    httpURLConnection2 = httpURLConnection;
                                    bufferedOutputStream = r9;
                                    if (httpURLConnection2 != null) {
                                        if (httpURLConnection2.getResponseCode() >= 500 && httpURLConnection2.getResponseCode() <= 599) {
                                            throw new RemoteService.ServiceUnavailableException("Service Unavailable", httpURLConnection2.getHeaderField("Retry-After"));
                                        }
                                    }
                                    throw e;
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = null;
                                    r2 = bufferedOutputStream;
                                }
                            } catch (EOFException unused9) {
                                inputStream = null;
                                bufferedOutputStream = 0;
                            } catch (IOException e4) {
                                e = e4;
                                inputStream = null;
                                r9 = 0;
                            } catch (Throwable th5) {
                                th = th5;
                                inputStream = null;
                            }
                        } else {
                            inputStream = httpURLConnection.getInputStream();
                            bArrG = g(inputStream);
                            inputStream.close();
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            z = true;
                        }
                    } catch (EOFException unused10) {
                        inputStream = null;
                        outputStream = inputStream;
                        bufferedOutputStream = outputStream;
                        c.a("MixpanelAPI.Message", "Failure to connect, likely caused by a known issue with Android lib. Retrying.");
                        i++;
                        if (bufferedOutputStream != 0) {
                            bufferedOutputStream.close();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (IOException e5) {
                        e = e5;
                        inputStream = null;
                        outputStream = null;
                        r9 = outputStream;
                        httpURLConnection2 = httpURLConnection;
                        bufferedOutputStream = r9;
                        if (httpURLConnection2 != null) {
                            if (httpURLConnection2.getResponseCode() >= 500) {
                                throw new RemoteService.ServiceUnavailableException("Service Unavailable", httpURLConnection2.getHeaderField("Retry-After"));
                            }
                        }
                        throw e;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = null;
                        outputStream = inputStream;
                    }
                } else {
                    httpURLConnection.setConnectTimeout(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                    httpURLConnection.setReadTimeout(30000);
                    if (map != null) {
                        builder = new Uri.Builder();
                        while (r8.hasNext()) {
                            builder.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                        }
                        String encodedQuery2 = builder.build().getEncodedQuery();
                        httpURLConnection.setFixedLengthStreamingMode(encodedQuery2.getBytes().length);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setRequestMethod("POST");
                        outputStream = httpURLConnection.getOutputStream();
                        bufferedOutputStream = new BufferedOutputStream(outputStream);
                        bufferedOutputStream.write(encodedQuery2.getBytes("UTF-8"));
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        outputStream.close();
                        inputStream = httpURLConnection.getInputStream();
                        bArrG = g(inputStream);
                        inputStream.close();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        z = true;
                    } else {
                        inputStream = httpURLConnection.getInputStream();
                        bArrG = g(inputStream);
                        inputStream.close();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        z = true;
                    }
                }
            } catch (EOFException unused11) {
                httpURLConnection = null;
                inputStream = null;
            } catch (IOException e6) {
                e = e6;
                inputStream = null;
                outputStream = null;
                bufferedOutputStream = 0;
            } catch (Throwable th7) {
                th = th7;
                httpURLConnection = null;
                inputStream = null;
            }
            if (r2 != 0) {
                r2.close();
            }
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnection == null) {
                throw th;
            }
            httpURLConnection.disconnect();
            throw th;
        }
        if (i >= 3) {
            c.i("MixpanelAPI.Message", "Could not connect to Mixpanel service after three retries.");
        }
        return bArrG;
    }

    @Override // com.mixpanel.android.util.RemoteService
    @SuppressLint({"MissingPermission"})
    public boolean b(Context context, d dVar) {
        if (a || f(dVar)) {
            return false;
        }
        boolean z = true;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                c.i("MixpanelAPI.Message", "A default network has not been set so we cannot be certain whether we are offline");
            } else {
                boolean zIsConnectedOrConnecting = activeNetworkInfo.isConnectedOrConnecting();
                StringBuilder sb = new StringBuilder();
                sb.append("ConnectivityManager says we ");
                sb.append(zIsConnectedOrConnecting ? "are" : "are not");
                sb.append(" online");
                c.i("MixpanelAPI.Message", sb.toString());
                z = zIsConnectedOrConnecting;
            }
        } catch (SecurityException unused) {
            c.i("MixpanelAPI.Message", "Don't have permission to check connectivity, will assume we are online");
        }
        return z;
    }

    @Override // com.mixpanel.android.util.RemoteService
    public void c() {
        new Thread(new a(this)).start();
    }
}
