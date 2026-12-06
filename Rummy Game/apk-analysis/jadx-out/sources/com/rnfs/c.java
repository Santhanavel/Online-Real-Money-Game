package com.rnfs;

import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Downloader.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends AsyncTask<com.rnfs.a, long[], b> {
    private com.rnfs.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f5175b = new AtomicBoolean(false);
    b c;

    /* JADX INFO: compiled from: Downloader.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.d(c.this.a, c.this.c);
                c.this.a.h.a(c.this.c);
            } catch (Exception e2) {
                c cVar = c.this;
                cVar.c.c = e2;
                cVar.a.h.a(c.this.c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0207  */
    /* JADX WARN: Code duplicated, block: B:95:0x0212  */
    /* JADX WARN: Code duplicated, block: B:97:0x0217  */
    /* JADX WARN: Code duplicated, block: B:99:0x021c  */
    public void d(com.rnfs.a aVar, b bVar) throws Exception {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        com.rnfs.a aVar2 = aVar;
        FileOutputStream fileOutputStream = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(aVar2.a.openConnection()));
            try {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = aVar2.c.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection2.setRequestProperty(strNextKey, aVar2.c.getString(strNextKey));
                }
                httpURLConnection2.setConnectTimeout(aVar2.g);
                httpURLConnection2.setReadTimeout(aVar2.f);
                httpURLConnection2.connect();
                int responseCode = httpURLConnection2.getResponseCode();
                long jE = e(httpURLConnection2);
                if (!(responseCode != 200 && (responseCode == 301 || responseCode == 302 || responseCode == 307 || responseCode == 308))) {
                    if (responseCode >= 200) {
                        httpURLConnection = httpURLConnection2;
                        i = responseCode;
                        bufferedInputStream = null;
                        bVar.a = i;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            return;
                        }
                        return;
                    }
                    httpURLConnection = httpURLConnection2;
                    i = responseCode;
                    bufferedInputStream = null;
                    bVar.a = i;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        return;
                    }
                    return;
                }
                String headerField = httpURLConnection2.getHeaderField("Location");
                httpURLConnection2.disconnect();
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(headerField).openConnection()));
                try {
                    httpURLConnection3.setConnectTimeout(5000);
                    httpURLConnection3.connect();
                    int responseCode2 = httpURLConnection3.getResponseCode();
                    jE = e(httpURLConnection3);
                    responseCode = responseCode2;
                    httpURLConnection2 = httpURLConnection3;
                    if (responseCode >= 200 || responseCode >= 300) {
                        httpURLConnection = httpURLConnection2;
                        i = responseCode;
                        bufferedInputStream = null;
                    } else {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                            HashMap map = new HashMap();
                            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                                String key = entry.getKey();
                                String str = entry.getValue().get(0);
                                if (key != null && str != null) {
                                    map.put(key, str);
                                }
                            }
                            if (this.a.i != null) {
                                this.a.i.a(responseCode, jE, map);
                            }
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnection2.getInputStream(), 8192);
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(aVar2.f5172b);
                                try {
                                    byte[] bArr = new byte[8192];
                                    boolean z = this.a.j != null;
                                    long j = 0;
                                    long j2 = 0;
                                    double d = 0.0d;
                                    while (true) {
                                        int i6 = bufferedInputStream2.read(bArr);
                                        if (i6 == -1) {
                                            httpURLConnection = httpURLConnection2;
                                            i = responseCode;
                                            bufferedInputStream = bufferedInputStream2;
                                            fileOutputStream2.flush();
                                            bVar.f5174b = j2;
                                            fileOutputStream = fileOutputStream2;
                                            break;
                                        }
                                        if (this.f5175b.get()) {
                                            throw new Exception("Download has been aborted");
                                        }
                                        bufferedInputStream = bufferedInputStream2;
                                        j2 += (long) i6;
                                        try {
                                            if (z) {
                                                try {
                                                    if (aVar2.d > 0) {
                                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                                        if (jCurrentTimeMillis - j > aVar2.d) {
                                                            publishProgress(new long[]{jE, j2});
                                                            j = jCurrentTimeMillis;
                                                        }
                                                        httpURLConnection = httpURLConnection2;
                                                        i3 = responseCode;
                                                        i4 = i6;
                                                        i5 = 0;
                                                    } else {
                                                        i2 = i6;
                                                        if (aVar2.f5173e <= 0.0f) {
                                                            publishProgress(new long[]{jE, j2});
                                                            httpURLConnection = httpURLConnection2;
                                                            i3 = responseCode;
                                                        } else {
                                                            httpURLConnection = httpURLConnection2;
                                                            i3 = responseCode;
                                                            double dRound = Math.round((j2 * 100.0d) / jE);
                                                            if (dRound % ((double) aVar2.f5173e) == 0.0d && (dRound != d || j2 == jE)) {
                                                                Log.d("Downloader", "EMIT: " + String.valueOf(dRound) + ", TOTAL:" + String.valueOf(j2));
                                                                publishProgress(new long[]{jE, j2});
                                                                d = dRound;
                                                            }
                                                        }
                                                    }
                                                    fileOutputStream2.write(bArr, i5, i4);
                                                    aVar2 = aVar;
                                                    httpURLConnection2 = httpURLConnection;
                                                    bufferedInputStream2 = bufferedInputStream;
                                                    responseCode = i3;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    httpURLConnection = httpURLConnection2;
                                                }
                                            } else {
                                                i3 = responseCode;
                                                i2 = i6;
                                                httpURLConnection = httpURLConnection2;
                                            }
                                            fileOutputStream2.write(bArr, i5, i4);
                                            aVar2 = aVar;
                                            httpURLConnection2 = httpURLConnection;
                                            bufferedInputStream2 = bufferedInputStream;
                                            responseCode = i3;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        i4 = i2;
                                        i5 = 0;
                                        fileOutputStream = fileOutputStream2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    httpURLConnection = httpURLConnection2;
                                    bufferedInputStream = bufferedInputStream2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                httpURLConnection = httpURLConnection2;
                                bufferedInputStream = bufferedInputStream2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            httpURLConnection = httpURLConnection2;
                            bufferedInputStream = null;
                        }
                    }
                    try {
                        bVar.a = i;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            return;
                        }
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    bufferedInputStream = null;
                    httpURLConnection = httpURLConnection3;
                }
            } catch (Throwable th8) {
                th = th8;
                bufferedInputStream = null;
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        throw th;
    }

    private long e(HttpURLConnection httpURLConnection) {
        return Build.VERSION.SDK_INT >= 24 ? httpURLConnection.getContentLengthLong() : httpURLConnection.getContentLength();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b doInBackground(com.rnfs.a... aVarArr) {
        this.a = aVarArr[0];
        this.c = new b();
        new Thread(new a()).start();
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(long[]... jArr) {
        super.onProgressUpdate(jArr);
        com.rnfs.a.b bVar = this.a.j;
        if (bVar != null) {
            bVar.a(jArr[0][0], jArr[0][1]);
        }
    }

    protected void g() {
        this.f5175b.set(true);
    }
}
