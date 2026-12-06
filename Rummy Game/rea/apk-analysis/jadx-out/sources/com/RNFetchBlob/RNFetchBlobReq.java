package com.RNFetchBlob;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.TlsVersion;
import okhttp3.a0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g;
import okhttp3.g0;
import okhttp3.l;
import okhttp3.m;
import okhttp3.w;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public class RNFetchBlobReq extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static HashMap<String, okhttp3.f> f1966t = new HashMap<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static HashMap<String, Long> f1967u = new HashMap<>();
    static HashMap<String, RNFetchBlobProgressConfig> v = new HashMap<>();
    static HashMap<String, RNFetchBlobProgressConfig> w = new HashMap<>();
    static l x = new l();
    com.RNFetchBlob.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f1968b;
    String c;
    String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f1969e;
    String f;
    ReadableArray g;
    ReadableMap h;
    Callback i;
    long j;
    long k;
    com.RNFetchBlob.a l;
    RequestType m;
    ResponseType n;
    WritableMap p;
    c0 s;
    ResponseFormat o = ResponseFormat.Auto;
    boolean q = false;
    ArrayList<String> r = new ArrayList<>();

    enum RequestType {
        Form,
        SingleFile,
        AsIs,
        WithoutBody,
        Others
    }

    enum ResponseFormat {
        Auto,
        UTF8,
        BASE64
    }

    enum ResponseType {
        KeepInMemory,
        FileStorage
    }

    class a implements y {
        a() {
        }

        @Override // okhttp3.y
        public f0 a(y.a aVar) throws IOException {
            RNFetchBlobReq.this.r.add(aVar.H().l().toString());
            return aVar.a(aVar.H());
        }
    }

    class b implements y {
        final /* synthetic */ d0 a;

        b(d0 d0Var) {
            this.a = d0Var;
        }

        @Override // okhttp3.y
        public f0 a(y.a aVar) throws IOException {
            try {
                f0 f0VarA = aVar.a(this.a);
                int i = d.f1971b[RNFetchBlobReq.this.n.ordinal()];
                g0 aVar2 = (i == 1 || i != 2) ? new com.RNFetchBlob.g.a(RNFetchBlob.RCTContext, RNFetchBlobReq.this.f1968b, f0VarA.a(), RNFetchBlobReq.this.a.k.booleanValue()) : new com.RNFetchBlob.g.b(RNFetchBlob.RCTContext, RNFetchBlobReq.this.f1968b, f0VarA.a(), RNFetchBlobReq.this.f, RNFetchBlobReq.this.a.i.booleanValue());
                f0.a aVarE = f0VarA.E();
                aVarE.b(aVar2);
                return aVarE.c();
            } catch (SocketException unused) {
                RNFetchBlobReq.this.q = true;
                return aVar.a(aVar.H());
            } catch (SocketTimeoutException unused2) {
                RNFetchBlobReq.this.q = true;
                return aVar.a(aVar.H());
            } catch (Exception unused3) {
                return aVar.a(aVar.H());
            }
        }
    }

    class c implements g {
        c() {
        }

        @Override // okhttp3.g
        public void c(okhttp3.f fVar, f0 f0Var) throws IOException {
            ReadableMap readableMap = RNFetchBlobReq.this.a.d;
            if (readableMap != null) {
                String string = readableMap.hasKey("title") ? RNFetchBlobReq.this.a.d.getString("title") : "";
                String string2 = readableMap.hasKey("description") ? readableMap.getString("description") : "";
                String string3 = readableMap.hasKey("mime") ? readableMap.getString("mime") : "text/plain";
                boolean z = readableMap.hasKey("mediaScannable") ? readableMap.getBoolean("mediaScannable") : false;
                boolean z2 = readableMap.hasKey("notification") ? readableMap.getBoolean("notification") : false;
                DownloadManager downloadManager = (DownloadManager) RNFetchBlob.RCTContext.getSystemService("download");
                RNFetchBlobReq rNFetchBlobReq = RNFetchBlobReq.this;
                downloadManager.addCompletedDownload(string, string2, z, string3, rNFetchBlobReq.f, rNFetchBlobReq.j, z2);
            }
            RNFetchBlobReq.this.d(f0Var);
        }

        @Override // okhttp3.g
        public void d(okhttp3.f fVar, IOException iOException) {
            RNFetchBlobReq.c(RNFetchBlobReq.this.f1968b);
            RNFetchBlobReq rNFetchBlobReq = RNFetchBlobReq.this;
            if (rNFetchBlobReq.p == null) {
                rNFetchBlobReq.p = Arguments.createMap();
            }
            if (iOException.getClass().equals(SocketTimeoutException.class)) {
                RNFetchBlobReq.this.p.putBoolean("timeout", true);
                RNFetchBlobReq.this.i.invoke("The request timed out.", null, null);
            } else {
                RNFetchBlobReq.this.i.invoke(iOException.getLocalizedMessage(), null, null);
            }
            RNFetchBlobReq.this.m();
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1971b;

        static {
            int[] iArr = new int[ResponseType.values().length];
            f1971b = iArr;
            try {
                iArr[ResponseType.KeepInMemory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1971b[ResponseType.FileStorage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[RequestType.values().length];
            a = iArr2;
            try {
                iArr2[RequestType.SingleFile.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RequestType.AsIs.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RequestType.Form.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RequestType.WithoutBody.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public RNFetchBlobReq(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, ReadableArray readableArray, c0 c0Var, Callback callback) {
        this.c = str2.toUpperCase();
        com.RNFetchBlob.b bVar = new com.RNFetchBlob.b(readableMap);
        this.a = bVar;
        this.f1968b = str;
        this.d = str3;
        this.h = readableMap2;
        this.i = callback;
        this.f1969e = str4;
        this.g = readableArray;
        this.s = c0Var;
        if (bVar.a.booleanValue() || this.a.f1975b != null) {
            this.n = ResponseType.FileStorage;
        } else {
            this.n = ResponseType.KeepInMemory;
        }
        if (str4 != null) {
            this.m = RequestType.SingleFile;
        } else if (readableArray != null) {
            this.m = RequestType.Form;
        } else {
            this.m = RequestType.WithoutBody;
        }
    }

    public static void c(String str) {
        if (f1966t.containsKey(str)) {
            f1966t.get(str).cancel();
            f1966t.remove(str);
        }
        if (f1967u.containsKey(str)) {
            ((DownloadManager) RNFetchBlob.RCTContext.getApplicationContext().getSystemService("download")).remove(f1967u.get(str).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00d7 A[Catch: IOException -> 0x014a, TRY_LEAVE, TryCatch #0 {IOException -> 0x014a, blocks: (B:19:0x008e, B:21:0x0098, B:22:0x00b4, B:24:0x00bb, B:25:0x00bf, B:26:0x00d7, B:29:0x00ef, B:31:0x0101, B:33:0x011f, B:35:0x0125, B:36:0x0138), top: B:41:0x008e, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ef A[Catch: IOException -> 0x014a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x014a, blocks: (B:19:0x008e, B:21:0x0098, B:22:0x00b4, B:24:0x00bb, B:25:0x00bf, B:26:0x00d7, B:29:0x00ef, B:31:0x0101, B:33:0x011f, B:35:0x0125, B:36:0x0138), top: B:41:0x008e, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void d(f0 f0Var) {
        byte[] bArrB;
        CharsetEncoder charsetEncoderNewEncoder;
        boolean zL = l(f0Var);
        e(k(f0Var, zL));
        int i = d.f1971b[this.n.ordinal()];
        if (i != 1) {
            if (i != 2) {
                try {
                    this.i.invoke(null, "utf8", new String(f0Var.a().b(), "UTF-8"));
                } catch (IOException unused) {
                    this.i.invoke("RNFetchBlob failed to encode response data to UTF8 string.", null);
                }
            } else {
                g0 g0VarA = f0Var.a();
                try {
                    g0VarA.b();
                } catch (Exception unused2) {
                }
                com.RNFetchBlob.g.b bVar = (com.RNFetchBlob.g.b) g0VarA;
                if (bVar == null || bVar.s()) {
                    String strReplace = this.f.replace("?append=true", "");
                    this.f = strReplace;
                    this.i.invoke(null, "path", strReplace);
                } else {
                    this.i.invoke("Download interrupted.", null);
                }
            }
        } else if (zL) {
            try {
                if (this.a.h.booleanValue()) {
                    String strN = com.RNFetchBlob.d.n(this.f1968b);
                    InputStream inputStreamA = f0Var.a().a();
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(strN));
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i2 = inputStreamA.read(bArr);
                        if (i2 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    }
                    inputStreamA.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    this.i.invoke(null, "path", strN);
                } else {
                    bArrB = f0Var.a().b();
                    charsetEncoderNewEncoder = Charset.forName("UTF-8").newEncoder();
                    if (this.o == ResponseFormat.BASE64) {
                        this.i.invoke(null, "base64", Base64.encodeToString(bArrB, 2));
                        return;
                    }
                    try {
                        charsetEncoderNewEncoder.encode(ByteBuffer.wrap(bArrB).asCharBuffer());
                        this.i.invoke(null, "utf8", new String(bArrB));
                    } catch (CharacterCodingException unused3) {
                        if (this.o == ResponseFormat.UTF8) {
                            this.i.invoke(null, "utf8", new String(bArrB));
                        } else {
                            this.i.invoke(null, "base64", Base64.encodeToString(bArrB, 2));
                        }
                    }
                }
            } catch (IOException unused4) {
                this.i.invoke("RNFetchBlob failed to encode response data to BASE64 string.", null);
            }
        } else {
            bArrB = f0Var.a().b();
            charsetEncoderNewEncoder = Charset.forName("UTF-8").newEncoder();
            if (this.o == ResponseFormat.BASE64) {
                this.i.invoke(null, "base64", Base64.encodeToString(bArrB, 2));
                return;
            } else {
                charsetEncoderNewEncoder.encode(ByteBuffer.wrap(bArrB).asCharBuffer());
                this.i.invoke(null, "utf8", new String(bArrB));
            }
        }
        f0Var.a().close();
        m();
    }

    private void e(WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) RNFetchBlob.RCTContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobState", writableMap);
    }

    public static c0.a f(c0.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 16 && i <= 19) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                    throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                }
                X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
                SSLContext sSLContext = SSLContext.getInstance("SSL");
                sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
                aVar.W(sSLContext.getSocketFactory(), x509TrustManager);
                m.a aVar2 = new m.a(m.g);
                aVar2.f(TlsVersion.TLS_1_2);
                m mVarA = aVar2.a();
                ArrayList arrayList = new ArrayList();
                arrayList.add(mVarA);
                arrayList.add(m.h);
                arrayList.add(m.i);
                aVar.g(arrayList);
            } catch (Exception e2) {
                p1.b.d.d.a.j("OkHttpClientProvider", "Error while enabling TLS 1.2", e2);
            }
        }
        return aVar;
    }

    private String g(HashMap<String, String> map, String str) {
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = map.get(str.toLowerCase());
        return str3 == null ? "" : str3;
    }

    private String h(w wVar, String str) {
        String strA = wVar.a(str);
        if (strA != null) {
            return strA;
        }
        return wVar.a(str.toLowerCase()) == null ? "" : wVar.a(str.toLowerCase());
    }

    public static RNFetchBlobProgressConfig i(String str) {
        if (v.containsKey(str)) {
            return v.get(str);
        }
        return null;
    }

    public static RNFetchBlobProgressConfig j(String str) {
        if (w.containsKey(str)) {
            return w.get(str);
        }
        return null;
    }

    private WritableMap k(f0 f0Var, boolean z) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("status", f0Var.g());
        writableMapCreateMap.putString("state", "2");
        writableMapCreateMap.putString("taskId", this.f1968b);
        writableMapCreateMap.putBoolean("timeout", this.q);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        for (int i = 0; i < f0Var.x().size(); i++) {
            writableMapCreateMap2.putString(f0Var.x().b(i), f0Var.x().h(i));
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<String> it = this.r.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next());
        }
        writableMapCreateMap.putArray("redirects", writableArrayCreateArray);
        writableMapCreateMap.putMap("headers", writableMapCreateMap2);
        w wVarX = f0Var.x();
        if (z) {
            writableMapCreateMap.putString("respType", "blob");
        } else if (h(wVarX, "content-type").equalsIgnoreCase("text/")) {
            writableMapCreateMap.putString("respType", "text");
        } else if (h(wVarX, "content-type").contains("application/json")) {
            writableMapCreateMap.putString("respType", "json");
        } else {
            writableMapCreateMap.putString("respType", "");
        }
        return writableMapCreateMap;
    }

    private boolean l(f0 f0Var) {
        boolean z;
        String strH = h(f0Var.x(), "Content-Type");
        boolean z2 = !strH.equalsIgnoreCase("text/");
        boolean z3 = !strH.equalsIgnoreCase("application/json");
        if (this.a.m == null) {
            z = false;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= this.a.m.size()) {
                z = false;
                break;
            }
            if (strH.toLowerCase().contains(this.a.m.getString(i).toLowerCase())) {
                z = true;
                break;
            }
            i++;
        }
        return !(z3 || z2) || z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (f1966t.containsKey(this.f1968b)) {
            f1966t.remove(this.f1968b);
        }
        if (f1967u.containsKey(this.f1968b)) {
            f1967u.remove(this.f1968b);
        }
        if (w.containsKey(this.f1968b)) {
            w.remove(this.f1968b);
        }
        if (v.containsKey(this.f1968b)) {
            v.remove(this.f1968b);
        }
        com.RNFetchBlob.a aVar = this.l;
        if (aVar != null) {
            aVar.j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f9  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String string;
        Cursor cursorQuery;
        if ("android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            Context applicationContext = RNFetchBlob.RCTContext.getApplicationContext();
            if (intent.getExtras().getLong("extra_download_id") == this.k) {
                m();
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(this.k);
                DownloadManager downloadManager = (DownloadManager) applicationContext.getSystemService("download");
                downloadManager.query(query);
                Cursor cursorQuery2 = downloadManager.query(query);
                if (cursorQuery2 == null) {
                    this.i.invoke("Download manager failed to download from  " + this.d + ". Query was unsuccessful ", null, null);
                    return;
                }
                try {
                    if (cursorQuery2.moveToFirst()) {
                        int i = cursorQuery2.getInt(cursorQuery2.getColumnIndex("status"));
                        if (i == 16) {
                            this.i.invoke("Download manager failed to download from  " + this.d + ". Status Code = " + i, null, null);
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                                return;
                            }
                            return;
                        }
                        String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndex("local_uri"));
                        if (string2 == null || !this.a.d.hasKey("mime") || !this.a.d.getString("mime").contains("image") || (cursorQuery = applicationContext.getContentResolver().query(Uri.parse(string2), new String[]{"_data"}, null, null, null)) == null) {
                            string = null;
                        } else {
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(0);
                            cursorQuery.close();
                        }
                    } else {
                        string = null;
                    }
                    if (cursorQuery2 != null) {
                        cursorQuery2.close();
                    }
                    if (!this.a.d.hasKey("path")) {
                        if (string == null) {
                            this.i.invoke("Download manager could not resolve downloaded file path.", "path", null);
                            return;
                        } else {
                            this.i.invoke(null, "path", string);
                            return;
                        }
                    }
                    try {
                        String string3 = this.a.d.getString("path");
                        if (!new File(string3).exists()) {
                            throw new Exception("Download manager download failed, the file does not downloaded to destination.");
                        }
                        this.i.invoke(null, "path", string3);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.i.invoke(e2.getLocalizedMessage(), null);
                    }
                } catch (Throwable th) {
                    if (cursorQuery2 != null) {
                        cursorQuery2.close();
                    }
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        boolean z;
        ReadableMap readableMap = this.a.d;
        if (readableMap != null && readableMap.hasKey("useDownloadManager") && this.a.d.getBoolean("useDownloadManager")) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(this.d));
            if (this.a.d.hasKey("notification") && this.a.d.getBoolean("notification")) {
                request.setNotificationVisibility(1);
            } else {
                request.setNotificationVisibility(2);
            }
            if (this.a.d.hasKey("title")) {
                request.setTitle(this.a.d.getString("title"));
            }
            if (this.a.d.hasKey("description")) {
                request.setDescription(this.a.d.getString("description"));
            }
            if (this.a.d.hasKey("path")) {
                request.setDestinationUri(Uri.parse("file://" + this.a.d.getString("path")));
            }
            if (this.a.d.hasKey("mime")) {
                request.setMimeType(this.a.d.getString("mime"));
            }
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = this.h.keySetIterator();
            if (this.a.d.hasKey("mediaScannable") && this.a.d.hasKey("mediaScannable")) {
                request.allowScanningByMediaScanner();
            }
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                request.addRequestHeader(strNextKey, this.h.getString(strNextKey));
            }
            Context applicationContext = RNFetchBlob.RCTContext.getApplicationContext();
            long jEnqueue = ((DownloadManager) applicationContext.getSystemService("download")).enqueue(request);
            this.k = jEnqueue;
            f1967u.put(this.f1968b, Long.valueOf(jEnqueue));
            applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            return;
        }
        String strB = this.f1968b;
        if (this.a.c.isEmpty()) {
            str = "";
        } else {
            str = "." + this.a.c;
        }
        String str2 = this.a.g;
        if (str2 != null) {
            strB = f.b(str2);
            if (strB == null) {
                strB = this.f1968b;
            }
            File file = new File(com.RNFetchBlob.d.n(strB) + str);
            if (file.exists()) {
                this.i.invoke(null, "path", file.getAbsolutePath());
                return;
            }
        }
        com.RNFetchBlob.b bVar = this.a;
        String str3 = bVar.f1975b;
        if (str3 != null) {
            this.f = str3;
        } else if (bVar.a.booleanValue()) {
            this.f = com.RNFetchBlob.d.n(strB) + str;
        }
        try {
            c0.a aVarC = this.a.f1976e.booleanValue() ? f.c(this.s) : this.s.y();
            if (this.a.f.booleanValue()) {
                if (Build.VERSION.SDK_INT >= 21) {
                    ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
                    ReactApplicationContext reactApplicationContext2 = RNFetchBlob.RCTContext;
                    ConnectivityManager connectivityManager = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
                    Network[] allNetworks = connectivityManager.getAllNetworks();
                    int length = allNetworks.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = false;
                            break;
                        }
                        Network network = allNetworks[i];
                        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                        if (networkCapabilities != null && networkInfo != null && networkInfo.isConnected() && networkCapabilities.hasTransport(1)) {
                            aVarC.S(Proxy.NO_PROXY);
                            aVarC.V(network.getSocketFactory());
                            z = true;
                            break;
                        }
                        i++;
                    }
                    if (!z) {
                        this.i.invoke("No available WiFi connections.", null, null);
                        m();
                        return;
                    }
                } else {
                    f.a("RNFetchBlob: wifiOnly was set, but SDK < 21. wifiOnly was ignored.");
                }
            }
            d0.a aVar = new d0.a();
            try {
                aVar.m(new URL(this.d));
            } catch (MalformedURLException e2) {
                e2.printStackTrace();
            }
            HashMap<String, String> map = new HashMap<>();
            if (this.h != null) {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = this.h.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                    String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                    String string = this.h.getString(strNextKey2);
                    if (!strNextKey2.equalsIgnoreCase("RNFB-Response")) {
                        aVar.e(strNextKey2.toLowerCase(), string);
                        map.put(strNextKey2.toLowerCase(), string);
                    } else if (string.equalsIgnoreCase("base64")) {
                        this.o = ResponseFormat.BASE64;
                    } else if (string.equalsIgnoreCase("utf8")) {
                        this.o = ResponseFormat.UTF8;
                    }
                }
            }
            if (this.c.equalsIgnoreCase("post") || this.c.equalsIgnoreCase("put") || this.c.equalsIgnoreCase("patch")) {
                String lowerCase = g(map, "Content-Type").toLowerCase();
                if (this.g != null) {
                    this.m = RequestType.Form;
                } else if (lowerCase.isEmpty()) {
                    if (!lowerCase.equalsIgnoreCase("")) {
                        aVar.e("Content-Type", "application/octet-stream");
                    }
                    this.m = RequestType.SingleFile;
                }
                if (this.f1969e != null) {
                    if (this.f1969e.startsWith("RNFetchBlob-file://") || this.f1969e.startsWith("RNFetchBlob-content://")) {
                        this.m = RequestType.SingleFile;
                    } else if (lowerCase.toLowerCase().contains(";base64") || lowerCase.toLowerCase().startsWith("application/octet")) {
                        String strReplace = lowerCase.replace(";base64", "").replace(";BASE64", "");
                        if (map.containsKey("content-type")) {
                            map.put("content-type", strReplace);
                        }
                        if (map.containsKey("Content-Type")) {
                            map.put("Content-Type", strReplace);
                        }
                        this.m = RequestType.SingleFile;
                    } else {
                        this.m = RequestType.AsIs;
                    }
                }
            } else {
                this.m = RequestType.WithoutBody;
            }
            boolean zEqualsIgnoreCase = g(map, "Transfer-Encoding").equalsIgnoreCase("chunked");
            int i2 = d.a[this.m.ordinal()];
            if (i2 == 1) {
                com.RNFetchBlob.a aVar2 = new com.RNFetchBlob.a(this.f1968b);
                aVar2.i(zEqualsIgnoreCase);
                aVar2.t(this.m);
                aVar2.r(this.f1969e);
                aVar2.s(a0.g(g(map, "content-type")));
                this.l = aVar2;
                aVar.g(this.c, aVar2);
            } else if (i2 == 2) {
                com.RNFetchBlob.a aVar3 = new com.RNFetchBlob.a(this.f1968b);
                aVar3.i(zEqualsIgnoreCase);
                aVar3.t(this.m);
                aVar3.r(this.f1969e);
                aVar3.s(a0.g(g(map, "content-type")));
                this.l = aVar3;
                aVar.g(this.c, aVar3);
            } else if (i2 == 3) {
                String str4 = "RNFetchBlob-" + this.f1968b;
                com.RNFetchBlob.a aVar4 = new com.RNFetchBlob.a(this.f1968b);
                aVar4.i(zEqualsIgnoreCase);
                aVar4.t(this.m);
                aVar4.q(this.g);
                aVar4.s(a0.g("multipart/form-data; boundary=" + str4));
                this.l = aVar4;
                aVar.g(this.c, aVar4);
            } else if (i2 == 4) {
                if (this.c.equalsIgnoreCase("post") || this.c.equalsIgnoreCase("put") || this.c.equalsIgnoreCase("patch")) {
                    aVar.g(this.c, e0.e(null, new byte[0]));
                } else {
                    aVar.g(this.c, null);
                }
            }
            d0 d0VarB = aVar.b();
            aVarC.b(new a());
            aVarC.a(new b(d0VarB));
            if (this.a.j >= 0) {
                aVarC.e(this.a.j, TimeUnit.MILLISECONDS);
                aVarC.T(this.a.j, TimeUnit.MILLISECONDS);
            }
            aVarC.f(x);
            aVarC.U(false);
            aVarC.j(this.a.l.booleanValue());
            aVarC.k(this.a.l.booleanValue());
            aVarC.U(true);
            f(aVarC);
            okhttp3.f fVarA = aVarC.c().a(d0VarB);
            f1966t.put(this.f1968b, fVarA);
            FirebasePerfOkHttpClient.enqueue(fVarA, new c());
        } catch (Exception e3) {
            e3.printStackTrace();
            m();
            this.i.invoke("RNFetchBlob request error: " + e3.getMessage() + e3.getCause());
        }
    }
}
