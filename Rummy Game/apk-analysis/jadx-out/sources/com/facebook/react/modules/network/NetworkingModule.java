package com.facebook.react.modules.network;

import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import f2.q;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.a0;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.p;
import okhttp3.w;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = NetworkingModule.NAME)
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String TAG = "NetworkingModule";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static e customClientBuilder;
    private final c0 mClient;
    private final com.facebook.react.modules.network.c mCookieHandler;
    private final com.facebook.react.modules.network.a mCookieJarContainer;
    private final String mDefaultUserAgent;
    private final List<f> mRequestBodyHandlers;
    private final Set<Integer> mRequestIds;
    private final List<g> mResponseHandlers;
    private boolean mShuttingDown;
    private final List<h> mUriHandlers;

    class a implements y {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceEventManagerModule.RCTDeviceEventEmitter f3076b;
        final /* synthetic */ int c;

        /* JADX INFO: renamed from: com.facebook.react.modules.network.NetworkingModule$a$a, reason: collision with other inner class name */
        class C0194a implements com.facebook.react.modules.network.h {
            long a = System.nanoTime();

            C0194a() {
            }

            @Override // com.facebook.react.modules.network.h
            public void a(long j, long j2, boolean z) {
                long jNanoTime = System.nanoTime();
                if ((z || NetworkingModule.shouldDispatch(jNanoTime, this.a)) && !a.this.a.equals("text")) {
                    a aVar = a.this;
                    n.c(aVar.f3076b, aVar.c, j, j2);
                    this.a = jNanoTime;
                }
            }
        }

        a(NetworkingModule networkingModule, String str, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, int i) {
            this.a = str;
            this.f3076b = rCTDeviceEventEmitter;
            this.c = i;
        }

        @Override // okhttp3.y
        public f0 a(y.a aVar) throws IOException {
            f0 f0VarA = aVar.a(aVar.H());
            j jVar = new j(f0VarA.a(), new C0194a());
            f0.a aVarE = f0VarA.E();
            aVarE.b(jVar);
            return aVarE.c();
        }
    }

    class b implements okhttp3.g {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceEventManagerModule.RCTDeviceEventEmitter f3078b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        b(int i, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, String str, boolean z) {
            this.a = i;
            this.f3078b = rCTDeviceEventEmitter;
            this.c = str;
            this.d = z;
        }

        @Override // okhttp3.g
        public void c(okhttp3.f fVar, f0 f0Var) throws IOException {
            if (NetworkingModule.this.mShuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.a);
            n.h(this.f3078b, this.a, f0Var.g(), NetworkingModule.translateHeaders(f0Var.x()), f0Var.J().l().toString());
            try {
                g0 g0VarA = f0Var.a();
                if ("gzip".equalsIgnoreCase(f0Var.p("Content-Encoding")) && g0VarA != null) {
                    f2.n nVar = new f2.n(g0VarA.m());
                    String strP = f0Var.p("Content-Type");
                    g0VarA = g0.l(strP != null ? a0.g(strP) : null, -1L, q.d(nVar));
                }
                for (g gVar : NetworkingModule.this.mResponseHandlers) {
                    if (gVar.b(this.c)) {
                        n.a(this.f3078b, this.a, gVar.a(g0VarA));
                        n.g(this.f3078b, this.a);
                        return;
                    }
                }
                if (this.d && this.c.equals("text")) {
                    NetworkingModule.this.readWithProgress(this.f3078b, this.a, g0VarA);
                    n.g(this.f3078b, this.a);
                    return;
                }
                String strP2 = "";
                if (this.c.equals("text")) {
                    try {
                        strP2 = g0VarA.p();
                    } catch (IOException e2) {
                        if (!f0Var.J().h().equalsIgnoreCase("HEAD")) {
                            n.f(this.f3078b, this.a, e2.getMessage(), e2);
                        }
                    }
                } else if (this.c.equals(NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                    strP2 = Base64.encodeToString(g0VarA.b(), 2);
                }
                n.b(this.f3078b, this.a, strP2);
                n.g(this.f3078b, this.a);
            } catch (IOException e3) {
                n.f(this.f3078b, this.a, e3.getMessage(), e3);
            }
        }

        @Override // okhttp3.g
        public void d(okhttp3.f fVar, IOException iOException) {
            String message;
            if (NetworkingModule.this.mShuttingDown) {
                return;
            }
            NetworkingModule.this.removeRequest(this.a);
            if (iOException.getMessage() != null) {
                message = iOException.getMessage();
            } else {
                message = "Error while executing request: " + iOException.getClass().getSimpleName();
            }
            n.f(this.f3078b, this.a, message, iOException);
        }
    }

    class c implements com.facebook.react.modules.network.h {
        long a = System.nanoTime();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceEventManagerModule.RCTDeviceEventEmitter f3080b;
        final /* synthetic */ int c;

        c(NetworkingModule networkingModule, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, int i) {
            this.f3080b = rCTDeviceEventEmitter;
            this.c = i;
        }

        @Override // com.facebook.react.modules.network.h
        public void a(long j, long j2, boolean z) {
            long jNanoTime = System.nanoTime();
            if (z || NetworkingModule.shouldDispatch(jNanoTime, this.a)) {
                n.d(this.f3080b, this.c, j, j2);
                this.a = jNanoTime;
            }
        }
    }

    class d extends GuardedAsyncTask<Void, Void> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ReactContext reactContext, int i) {
            super(reactContext);
            this.a = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.react.bridge.GuardedAsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void doInBackgroundGuarded(Void... voidArr) {
            com.facebook.react.common.g.a.a(NetworkingModule.this.mClient, Integer.valueOf(this.a));
        }
    }

    public interface e {
        void a(c0.a aVar);
    }

    public interface f {
        boolean a(ReadableMap readableMap);

        e0 b(ReadableMap readableMap, String str);
    }

    public interface g {
        WritableMap a(g0 g0Var) throws IOException;

        boolean b(String str);
    }

    public interface h {
        WritableMap a(Uri uri) throws IOException;

        boolean b(Uri uri, String str);
    }

    NetworkingModule(ReactApplicationContext reactApplicationContext, String str, c0 c0Var, List<com.facebook.react.modules.network.e> list) {
        super(reactApplicationContext);
        this.mRequestBodyHandlers = new ArrayList();
        this.mUriHandlers = new ArrayList();
        this.mResponseHandlers = new ArrayList();
        if (list != null) {
            c0.a aVarY = c0Var.y();
            Iterator<com.facebook.react.modules.network.e> it = list.iterator();
            while (it.hasNext()) {
                aVarY.b(it.next().create());
            }
            c0Var = aVarY.c();
        }
        this.mClient = c0Var;
        this.mCookieHandler = new com.facebook.react.modules.network.c(reactApplicationContext);
        this.mCookieJarContainer = (com.facebook.react.modules.network.a) this.mClient.m();
        this.mShuttingDown = false;
        this.mDefaultUserAgent = str;
        this.mRequestIds = new HashSet();
    }

    private synchronized void addRequest(int i) {
        this.mRequestIds.add(Integer.valueOf(i));
    }

    private static void applyCustomBuilder(c0.a aVar) {
        e eVar = customClientBuilder;
        if (eVar != null) {
            eVar.a(aVar);
        }
    }

    private synchronized void cancelAllRequests() {
        Iterator<Integer> it = this.mRequestIds.iterator();
        while (it.hasNext()) {
            cancelRequest(it.next().intValue());
        }
        this.mRequestIds.clear();
    }

    private void cancelRequest(int i) {
        new d(getReactApplicationContext(), i).execute(new Void[0]);
    }

    private b0.a constructMultipartBody(ReadableArray readableArray, String str, int i) {
        a0 a0VarG;
        DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter("constructMultipartBody");
        b0.a aVar = new b0.a();
        aVar.d(a0.g(str));
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap map = readableArray.getMap(i2);
            w wVarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (wVarExtractHeaders == null) {
                n.f(eventEmitter, i, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strA = wVarExtractHeaders.a(CONTENT_TYPE_HEADER_NAME);
            if (strA != null) {
                a0VarG = a0.g(strA);
                w.a aVarD = wVarExtractHeaders.d();
                aVarD.g(CONTENT_TYPE_HEADER_NAME);
                wVarExtractHeaders = aVarD.d();
            } else {
                a0VarG = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING)) {
                aVar.a(wVarExtractHeaders, e0.c(a0VarG, map.getString(REQUEST_BODY_KEY_STRING)));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI)) {
                n.f(eventEmitter, i, "Unrecognized FormData part.", null);
            } else {
                if (a0VarG == null) {
                    n.f(eventEmitter, i, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string = map.getString(REQUEST_BODY_KEY_URI);
                InputStream inputStreamF = m.f(getReactApplicationContext(), string);
                if (inputStreamF == null) {
                    n.f(eventEmitter, i, "Could not retrieve file for uri " + string, null);
                    return null;
                }
                aVar.a(wVarExtractHeaders, m.a(a0VarG, inputStreamF));
            }
        }
        return aVar;
    }

    private w extractHeaders(ReadableArray readableArray, ReadableMap readableMap) {
        String str;
        if (readableArray == null) {
            return null;
        }
        w.a aVar = new w.a();
        int size = readableArray.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ReadableArray array = readableArray.getArray(i);
            if (array != null && array.size() == 2) {
                String strA = com.facebook.react.modules.network.d.a(array.getString(0));
                String strB = com.facebook.react.modules.network.d.b(array.getString(1));
                if (strA != null && strB != null) {
                    aVar.a(strA, strB);
                }
            }
            return null;
        }
        if (aVar.e(USER_AGENT_HEADER_NAME) == null && (str = this.mDefaultUserAgent) != null) {
            aVar.a(USER_AGENT_HEADER_NAME, str);
        }
        if (readableMap != null && readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
            z = true;
        }
        if (!z) {
            aVar.g(CONTENT_ENCODING_HEADER_NAME);
        }
        return aVar.d();
    }

    private DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter(String str) {
        if (getReactApplicationContextIfActiveOrWarn() != null) {
            return (DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readWithProgress(DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, int i, g0 g0Var) throws IOException {
        long jD;
        k kVar;
        InputStream inputStreamA;
        byte[] bArr;
        long jF = -1;
        try {
            try {
                j jVar = (j) g0Var;
                jD = jVar.D();
                try {
                    jF = jVar.f();
                    while (true) {
                        int i2 = inputStreamA.read(bArr);
                        if (i2 == -1) {
                            inputStreamA.close();
                            return;
                        }
                        n.e(rCTDeviceEventEmitter, i, kVar.a(bArr, i2), jD, jF);
                    }
                } catch (ClassCastException unused) {
                }
            } catch (ClassCastException unused2) {
                jD = -1;
            }
            bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
        } catch (Throwable th) {
            inputStreamA.close();
            throw th;
        }
        kVar = new k(g0Var.g() == null ? com.facebook.react.common.e.a : g0Var.g().c(com.facebook.react.common.e.a));
        inputStreamA = g0Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeRequest(int i) {
        this.mRequestIds.remove(Integer.valueOf(i));
    }

    public static void setCustomClientBuilder(e eVar) {
        customClientBuilder = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldDispatch(long j, long j2) {
        return j2 + 100000000 < j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WritableMap translateHeaders(w wVar) {
        Bundle bundle = new Bundle();
        for (int i = 0; i < wVar.size(); i++) {
            String strB = wVar.b(i);
            if (bundle.containsKey(strB)) {
                bundle.putString(strB, bundle.getString(strB) + ", " + wVar.h(i));
            } else {
                bundle.putString(strB, wVar.h(i));
            }
        }
        return Arguments.fromBundle(bundle);
    }

    private e0 wrapRequestBodyWithProgressEmitter(e0 e0Var, DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter, int i) {
        if (e0Var == null) {
            return null;
        }
        return m.c(e0Var, new c(this, rCTDeviceEventEmitter, i));
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double d3) {
        int i = (int) d3;
        cancelRequest(i);
        removeRequest(i);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String str) {
    }

    public void addRequestBodyHandler(f fVar) {
        this.mRequestBodyHandlers.add(fVar);
    }

    public void addResponseHandler(g gVar) {
        this.mResponseHandlers.add(gVar);
    }

    public void addUriHandler(h hVar) {
        this.mUriHandlers.add(hVar);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) throws Exception {
        this.mCookieHandler.f(callback);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        this.mCookieJarContainer.d(new z(this.mCookieHandler));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.mShuttingDown = true;
        cancelAllRequests();
        this.mCookieHandler.h();
        this.mCookieJarContainer.b();
        this.mRequestBodyHandlers.clear();
        this.mResponseHandlers.clear();
        this.mUriHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double d3) {
    }

    public void removeRequestBodyHandler(f fVar) {
        this.mRequestBodyHandlers.remove(fVar);
    }

    public void removeResponseHandler(g gVar) {
        this.mResponseHandlers.remove(gVar);
    }

    public void removeUriHandler(h hVar) {
        this.mUriHandlers.remove(hVar);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String str, String str2, double d3, ReadableArray readableArray, ReadableMap readableMap, String str3, boolean z, double d4, boolean z2) {
        int i = (int) d3;
        try {
            sendRequestInternal(str, str2, i, readableArray, readableMap, str3, z, (int) d4, z2);
        } catch (Throwable th) {
            p1.b.d.d.a.j(TAG, "Failed to send url request: " + str2, th);
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter("sendRequest error");
            if (eventEmitter != null) {
                n.f(eventEmitter, i, th.getMessage(), th);
            }
        }
    }

    public void sendRequestInternal(String str, String str2, int i, ReadableArray readableArray, ReadableMap readableMap, String str3, boolean z, int i2, boolean z2) {
        f next;
        e0 e0VarE;
        DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter("sendRequestInternal");
        try {
            Uri uri = Uri.parse(str2);
            for (h hVar : this.mUriHandlers) {
                if (hVar.b(uri, str3)) {
                    n.a(eventEmitter, i, hVar.a(uri));
                    n.g(eventEmitter, i);
                    return;
                }
            }
            try {
                d0.a aVar = new d0.a();
                aVar.l(str2);
                if (i != 0) {
                    aVar.k(Integer.valueOf(i));
                }
                c0.a aVarY = this.mClient.y();
                applyCustomBuilder(aVarY);
                if (!z2) {
                    aVarY.h(p.a);
                }
                if (z) {
                    aVarY.b(new a(this, str3, eventEmitter, i));
                }
                if (i2 != this.mClient.j()) {
                    aVarY.e(i2, TimeUnit.MILLISECONDS);
                }
                c0 c0VarC = aVarY.c();
                w wVarExtractHeaders = extractHeaders(readableArray, readableMap);
                if (wVarExtractHeaders == null) {
                    n.f(eventEmitter, i, "Unrecognized headers format", null);
                    return;
                }
                String strA = wVarExtractHeaders.a(CONTENT_TYPE_HEADER_NAME);
                String strA2 = wVarExtractHeaders.a(CONTENT_ENCODING_HEADER_NAME);
                aVar.f(wVarExtractHeaders);
                if (readableMap == null) {
                    next = null;
                    break;
                }
                Iterator<f> it = this.mRequestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!next.a(readableMap));
                if (readableMap == null || str.toLowerCase().equals("get") || str.toLowerCase().equals("head")) {
                    e0VarE = m.e(str);
                } else if (next != null) {
                    e0VarE = next.b(readableMap, strA);
                } else if (readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
                    if (strA == null) {
                        n.f(eventEmitter, i, "Payload is set but no content-type header specified", null);
                        return;
                    }
                    String string = readableMap.getString(REQUEST_BODY_KEY_STRING);
                    a0 a0VarG = a0.g(strA);
                    if (m.g(strA2)) {
                        e0VarE = m.b(a0VarG, string);
                        if (e0VarE == null) {
                            n.f(eventEmitter, i, "Failed to gzip request body", null);
                            return;
                        }
                    } else {
                        Charset charsetC = com.facebook.react.common.e.a;
                        if (a0VarG != null) {
                            charsetC = a0VarG.c(charsetC);
                        }
                        e0VarE = e0.e(a0VarG, string.getBytes(charsetC));
                    }
                } else if (readableMap.hasKey(REQUEST_BODY_KEY_BASE64)) {
                    if (strA == null) {
                        n.f(eventEmitter, i, "Payload is set but no content-type header specified", null);
                        return;
                    }
                    e0VarE = e0.d(a0.g(strA), f2.i.c(readableMap.getString(REQUEST_BODY_KEY_BASE64)));
                } else if (readableMap.hasKey(REQUEST_BODY_KEY_URI)) {
                    if (strA == null) {
                        n.f(eventEmitter, i, "Payload is set but no content-type header specified", null);
                        return;
                    }
                    String string2 = readableMap.getString(REQUEST_BODY_KEY_URI);
                    InputStream inputStreamF = m.f(getReactApplicationContext(), string2);
                    if (inputStreamF == null) {
                        n.f(eventEmitter, i, "Could not retrieve file for uri " + string2, null);
                        return;
                    }
                    e0VarE = m.a(a0.g(strA), inputStreamF);
                } else if (readableMap.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                    if (strA == null) {
                        strA = "multipart/form-data";
                    }
                    b0.a aVarConstructMultipartBody = constructMultipartBody(readableMap.getArray(REQUEST_BODY_KEY_FORMDATA), strA, i);
                    if (aVarConstructMultipartBody == null) {
                        return;
                    } else {
                        e0VarE = aVarConstructMultipartBody.c();
                    }
                } else {
                    e0VarE = m.e(str);
                }
                aVar.g(str, wrapRequestBodyWithProgressEmitter(e0VarE, eventEmitter, i));
                addRequest(i);
                FirebasePerfOkHttpClient.enqueue(c0VarC.a(aVar.b()), new b(i, eventEmitter, str3, z));
            } catch (Exception e2) {
                n.f(eventEmitter, i, e2.getMessage(), null);
            }
        } catch (IOException e3) {
            n.f(eventEmitter, i, e3.getMessage(), e3);
        }
    }

    NetworkingModule(ReactApplicationContext reactApplicationContext, String str, c0 c0Var) {
        this(reactApplicationContext, str, c0Var, null);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, null, com.facebook.react.modules.network.g.b(reactApplicationContext), null);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, List<com.facebook.react.modules.network.e> list) {
        this(reactApplicationContext, null, com.facebook.react.modules.network.g.b(reactApplicationContext), list);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str) {
        this(reactApplicationContext, str, com.facebook.react.modules.network.g.b(reactApplicationContext), null);
    }
}
