package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import app.notifee.core.event.LogEvent;
import com.mixpanel.android.BuildConfig;
import com.mixpanel.android.util.RemoteService;
import com.reactnativecommunity.webview.RNCWebViewManager;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnalyticsMessages.java */
/* JADX INFO: loaded from: classes2.dex */
class a {
    private static final Map<Context, a> d = new HashMap();
    private final i a = d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f5040b;
    protected final com.mixpanel.android.mpmetrics.f c;

    /* JADX INFO: renamed from: com.mixpanel.android.mpmetrics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class C0295a extends e {
        private final String c;
        private final JSONObject d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f5041e;

        public C0295a(String str, JSONObject jSONObject, String str2) {
            this(str, jSONObject, str2, false, new JSONObject());
        }

        public String c() {
            return this.c;
        }

        public JSONObject d() {
            return b();
        }

        public JSONObject e() {
            return this.d;
        }

        public boolean f() {
            return this.f5041e;
        }

        public C0295a(String str, JSONObject jSONObject, String str2, boolean z, JSONObject jSONObject2) {
            super(str2, jSONObject);
            this.c = str;
            this.f5041e = z;
            this.d = jSONObject2;
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5042b;

        public b(String str) {
            this(str, true);
        }

        public boolean b() {
            return this.f5042b;
        }

        protected b(String str, boolean z) {
            super(str);
            this.f5042b = z;
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class c extends e {
        public c(JSONObject jSONObject, String str) {
            super(str, jSONObject);
        }

        public String toString() {
            return b().toString();
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class d {
        private final String a;

        public d(String str) {
            this.a = str;
        }

        public String a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JSONObject f5043b;

        public e(String str, JSONObject jSONObject) {
            super(str);
            if (jSONObject != null && jSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.get(next).toString();
                    } catch (AssertionError e2) {
                        jSONObject.remove(next);
                        com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Removing people profile property from update (see https://github.com/mixpanel/mixpanel-android/issues/567)", e2);
                    } catch (JSONException unused) {
                    }
                }
            }
            this.f5043b = jSONObject;
        }

        public JSONObject b() {
            return this.f5043b;
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class f extends e {
        public f(JSONObject jSONObject, String str) {
            super(str, jSONObject);
        }

        public boolean c() {
            return !b().has("$distinct_id");
        }

        public String toString() {
            return b().toString();
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class g extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5044b;

        public g(String str, String str2) {
            super(str2);
            this.f5044b = str;
        }

        public String b() {
            return this.f5044b;
        }

        public String toString() {
            return this.f5044b;
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    static class h extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, String> f5045b;

        public Map<String, String> b() {
            return this.f5045b;
        }
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    class i {
        private m f;
        private final Object a = new Object();
        private long c = 0;
        private long d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5047e = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f5046b = f();

        /* JADX INFO: renamed from: com.mixpanel.android.mpmetrics.a$i$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnalyticsMessages.java */
        class HandlerC0296a extends Handler {
            private MPDbAdapter a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.mixpanel.android.mpmetrics.c f5048b;
            private final long c;
            private long d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private long f5049e;
            private int f;

            public HandlerC0296a(Looper looper) {
                super(looper);
                this.a = null;
                i.this.f = m.f(a.this.f5040b);
                this.f5048b = a();
                this.c = a.this.c.i();
            }

            private JSONObject b() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mp_lib", PaymentConstants.SubCategory.LifeCycle.ANDROID);
                jSONObject.put("$lib_version", BuildConfig.MIXPANEL_VERSION);
                jSONObject.put("$os", "Android");
                String str = Build.VERSION.RELEASE;
                if (str == null) {
                    str = "UNKNOWN";
                }
                jSONObject.put("$os_version", str);
                String str2 = Build.MANUFACTURER;
                if (str2 == null) {
                    str2 = "UNKNOWN";
                }
                jSONObject.put("$manufacturer", str2);
                String str3 = Build.BRAND;
                if (str3 == null) {
                    str3 = "UNKNOWN";
                }
                jSONObject.put("$brand", str3);
                String str4 = Build.MODEL;
                jSONObject.put("$model", str4 != null ? str4 : "UNKNOWN");
                DisplayMetrics displayMetricsE = i.this.f.e();
                jSONObject.put("$screen_dpi", displayMetricsE.densityDpi);
                jSONObject.put("$screen_height", displayMetricsE.heightPixels);
                jSONObject.put("$screen_width", displayMetricsE.widthPixels);
                String strB = i.this.f.b();
                if (strB != null) {
                    jSONObject.put("$app_version", strB);
                    jSONObject.put("$app_version_string", strB);
                }
                Integer numA = i.this.f.a();
                if (numA != null) {
                    String strValueOf = String.valueOf(numA);
                    jSONObject.put("$app_release", strValueOf);
                    jSONObject.put("$app_build_number", strValueOf);
                }
                Boolean boolValueOf = Boolean.valueOf(i.this.f.g());
                if (boolValueOf != null) {
                    jSONObject.put("$has_nfc", boolValueOf.booleanValue());
                }
                Boolean boolValueOf2 = Boolean.valueOf(i.this.f.h());
                if (boolValueOf2 != null) {
                    jSONObject.put("$has_telephone", boolValueOf2.booleanValue());
                }
                String strD = i.this.f.d();
                if (strD != null && !strD.trim().isEmpty()) {
                    jSONObject.put("$carrier", strD);
                }
                Boolean boolJ = i.this.f.j();
                if (boolJ != null) {
                    jSONObject.put("$wifi", boolJ.booleanValue());
                }
                Boolean boolI = i.this.f.i();
                if (boolI != null) {
                    jSONObject.put("$bluetooth_enabled", boolI);
                }
                String strC = i.this.f.c();
                if (strC != null) {
                    jSONObject.put("$bluetooth_version", strC);
                }
                return jSONObject;
            }

            private JSONObject c(C0295a c0295a) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectD = c0295a.d();
                JSONObject jSONObjectB = b();
                jSONObjectB.put("token", c0295a.a());
                if (jSONObjectD != null) {
                    Iterator<String> itKeys = jSONObjectD.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectB.put(next, jSONObjectD.get(next));
                    }
                }
                jSONObject.put("event", c0295a.c());
                jSONObject.put("properties", jSONObjectB);
                jSONObject.put("$mp_metadata", c0295a.e());
                return jSONObject;
            }

            private void d(MPDbAdapter mPDbAdapter, String str) throws Throwable {
                RemoteService remoteServiceI = a.this.i();
                a aVar = a.this;
                if (!remoteServiceI.b(aVar.f5040b, aVar.c.o())) {
                    a.this.l("Not flushing data to Mixpanel because the device is not connected to the internet.");
                    return;
                }
                e(mPDbAdapter, str, MPDbAdapter.Table.EVENTS, a.this.c.h());
                e(mPDbAdapter, str, MPDbAdapter.Table.PEOPLE, a.this.c.p());
                e(mPDbAdapter, str, MPDbAdapter.Table.GROUPS, a.this.c.k());
            }

            private void e(MPDbAdapter mPDbAdapter, String str, MPDbAdapter.Table table, String str2) throws Throwable {
                RemoteService remoteService;
                MalformedURLException malformedURLException;
                boolean z;
                OutOfMemoryError outOfMemoryError;
                RemoteService remoteServiceI = a.this.i();
                com.mixpanel.android.mpmetrics.d dVarC = this.f5048b.c(str);
                char c = 1;
                char c2 = 0;
                boolean z2 = (dVarC == null || dVarC.c() == null) ? false : true;
                String[] strArrQ = mPDbAdapter.q(table, str, z2);
                Integer numValueOf = strArrQ != null ? Integer.valueOf(strArrQ[2]) : 0;
                while (strArrQ != null && numValueOf.intValue() > 0) {
                    String str3 = strArrQ[c2];
                    String str4 = strArrQ[c];
                    String strC = com.mixpanel.android.util.a.c(str4);
                    HashMap map = new HashMap();
                    map.put(Labels.Device.DATA, strC);
                    if (com.mixpanel.android.mpmetrics.f.r) {
                        map.put(LogEvent.LEVEL_VERBOSE, com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE);
                    }
                    try {
                        try {
                            byte[] bArrA = remoteServiceI.a(str2, map, a.this.c.q());
                            if (bArrA == null) {
                                try {
                                    a.this.l("Response was null, unexpected failure posting to " + str2 + ".");
                                    remoteService = remoteServiceI;
                                    z = false;
                                } catch (OutOfMemoryError e2) {
                                    remoteService = remoteServiceI;
                                    outOfMemoryError = e2;
                                    z = false;
                                    com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Out of memory when posting to " + str2 + ".", outOfMemoryError);
                                } catch (MalformedURLException e3) {
                                    remoteService = remoteServiceI;
                                    malformedURLException = e3;
                                    z = false;
                                    com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Cannot interpret " + str2 + " as a URL.", malformedURLException);
                                }
                            } else {
                                try {
                                    String str5 = new String(bArrA, "UTF-8");
                                    if (this.f > 0) {
                                        this.f = 0;
                                        removeMessages(2, str);
                                    }
                                    a aVar = a.this;
                                    StringBuilder sb = new StringBuilder();
                                    remoteService = remoteServiceI;
                                    try {
                                        sb.append("Successfully posted to ");
                                        sb.append(str2);
                                        sb.append(": \n");
                                        sb.append(str4);
                                        aVar.l(sb.toString());
                                        a.this.l("Response was " + str5);
                                        z = true;
                                    } catch (RemoteService.ServiceUnavailableException e4) {
                                        e = e4;
                                        a.this.m("Cannot post message to " + str2 + ".", e);
                                        this.f5049e = (long) (e.a() * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
                                        z = false;
                                    } catch (IOException e5) {
                                        e = e5;
                                        a.this.m("Cannot post message to " + str2 + ".", e);
                                        z = false;
                                    } catch (OutOfMemoryError e6) {
                                        e = e6;
                                        outOfMemoryError = e;
                                        z = true;
                                        com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Out of memory when posting to " + str2 + ".", outOfMemoryError);
                                    } catch (MalformedURLException e7) {
                                        e = e7;
                                        malformedURLException = e;
                                        z = true;
                                        com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Cannot interpret " + str2 + " as a URL.", malformedURLException);
                                    } catch (SocketTimeoutException e8) {
                                        e = e8;
                                        a.this.m("Cannot post message to " + str2 + ".", e);
                                        z = false;
                                    }
                                } catch (UnsupportedEncodingException e9) {
                                    remoteService = remoteServiceI;
                                    throw new RuntimeException("UTF not supported on this platform?", e9);
                                }
                            }
                        } catch (OutOfMemoryError e10) {
                            e = e10;
                            remoteService = remoteServiceI;
                        } catch (MalformedURLException e11) {
                            e = e11;
                            remoteService = remoteServiceI;
                        }
                    } catch (RemoteService.ServiceUnavailableException e12) {
                        e = e12;
                        remoteService = remoteServiceI;
                    } catch (SocketTimeoutException e13) {
                        e = e13;
                        remoteService = remoteServiceI;
                    } catch (IOException e14) {
                        e = e14;
                        remoteService = remoteServiceI;
                    }
                    if (!z) {
                        removeMessages(2, str);
                        long jMax = Math.max(((long) Math.pow(2.0d, this.f)) * 60000, this.f5049e);
                        this.f5049e = jMax;
                        this.f5049e = Math.min(jMax, 600000L);
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 2;
                        messageObtain.obj = str;
                        sendMessageDelayed(messageObtain, this.f5049e);
                        this.f++;
                        a.this.l("Retrying this batch of events in " + this.f5049e + " ms");
                        return;
                    }
                    a.this.l("Not retrying this batch of events, deleting them from DB.");
                    mPDbAdapter.o(str3, table, str, z2);
                    strArrQ = mPDbAdapter.q(table, str, z2);
                    if (strArrQ != null) {
                        numValueOf = Integer.valueOf(strArrQ[2]);
                    }
                    remoteServiceI = remoteService;
                    c = 1;
                    c2 = 0;
                }
            }

            protected com.mixpanel.android.mpmetrics.c a() {
                a aVar = a.this;
                return new com.mixpanel.android.mpmetrics.c(aVar.f5040b, aVar.c);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                String strA;
                String strA2;
                if (this.a == null) {
                    a aVar = a.this;
                    MPDbAdapter mPDbAdapterN = aVar.n(aVar.f5040b);
                    this.a = mPDbAdapterN;
                    mPDbAdapterN.n(System.currentTimeMillis() - a.this.c.b(), MPDbAdapter.Table.EVENTS);
                    this.a.n(System.currentTimeMillis() - a.this.c.b(), MPDbAdapter.Table.PEOPLE);
                }
                int iT = -3;
                try {
                    if (message.what == 0) {
                        f fVar = (f) message.obj;
                        MPDbAdapter.Table table = fVar.c() ? MPDbAdapter.Table.ANONYMOUS_PEOPLE : MPDbAdapter.Table.PEOPLE;
                        a.this.l("Queuing people record for sending later");
                        a.this.l("    " + fVar.toString());
                        strA = fVar.a();
                        iT = this.a.i(fVar.b(), strA, table, false);
                        if (fVar.c()) {
                            iT = 0;
                        }
                    } else if (message.what == 3) {
                        c cVar = (c) message.obj;
                        a.this.l("Queuing group record for sending later");
                        a.this.l("    " + cVar.toString());
                        strA = cVar.a();
                        iT = this.a.i(cVar.b(), strA, MPDbAdapter.Table.GROUPS, false);
                    } else if (message.what == 1) {
                        C0295a c0295a = (C0295a) message.obj;
                        try {
                            JSONObject jSONObjectC = c(c0295a);
                            a.this.l("Queuing event for sending later");
                            a.this.l("    " + jSONObjectC.toString());
                            strA2 = c0295a.a();
                            try {
                                com.mixpanel.android.mpmetrics.d dVarC = this.f5048b.c(strA2);
                                if (dVarC != null && c0295a.f() && !dVarC.f()) {
                                    return;
                                } else {
                                    iT = this.a.i(jSONObjectC, strA2, MPDbAdapter.Table.EVENTS, c0295a.f());
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Exception tracking event " + c0295a.c(), e);
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            strA2 = null;
                        }
                        strA = strA2;
                    } else if (message.what == 4) {
                        g gVar = (g) message.obj;
                        String strB = gVar.b();
                        strA = gVar.a();
                        iT = this.a.t(strA, strB);
                    } else if (message.what == 7) {
                        strA = ((d) message.obj).a();
                        this.a.k(MPDbAdapter.Table.ANONYMOUS_PEOPLE, strA);
                    } else {
                        if (message.what == 8) {
                            h hVar = (h) message.obj;
                            com.mixpanel.android.util.c.a("MixpanelAPI.Messages", this.a.u(hVar.b(), hVar.a()) + " stored events were updated with new properties.");
                        } else if (message.what == 2) {
                            a.this.l("Flushing queue due to scheduled or forced flush");
                            i.this.h();
                            strA = (String) message.obj;
                            boolean z = message.arg1 == 1;
                            d(this.a, strA);
                            if (z && SystemClock.elapsedRealtime() >= this.d) {
                                try {
                                    this.f5048b.g(strA, a.this.i());
                                } catch (RemoteService.ServiceUnavailableException e4) {
                                    this.d = SystemClock.elapsedRealtime() + ((long) (e4.a() * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
                                }
                            }
                        } else if (message.what == 12) {
                            a.this.l("Installing a check for decide");
                            com.mixpanel.android.mpmetrics.d dVar = (com.mixpanel.android.mpmetrics.d) message.obj;
                            this.f5048b.a(dVar);
                            if (SystemClock.elapsedRealtime() >= this.d) {
                                try {
                                    this.f5048b.g(dVar.b(), a.this.i());
                                } catch (RemoteService.ServiceUnavailableException e5) {
                                    this.d = SystemClock.elapsedRealtime() + ((long) (e5.a() * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
                                }
                            }
                        } else if (message.what == 6) {
                            strA = ((d) message.obj).a();
                            this.a.k(MPDbAdapter.Table.EVENTS, strA);
                            this.a.k(MPDbAdapter.Table.PEOPLE, strA);
                            this.a.k(MPDbAdapter.Table.GROUPS, strA);
                            this.a.k(MPDbAdapter.Table.ANONYMOUS_PEOPLE, strA);
                        } else if (message.what == 5) {
                            com.mixpanel.android.util.c.k("MixpanelAPI.Messages", "Worker received a hard kill. Dumping all events and force-killing. Thread id " + Thread.currentThread().getId());
                            synchronized (i.this.a) {
                                this.a.p();
                                i.this.f5046b = null;
                                Looper.myLooper().quit();
                            }
                        } else {
                            com.mixpanel.android.util.c.c("MixpanelAPI.Messages", "Unexpected message received by Mixpanel worker: " + message);
                        }
                        strA = null;
                    }
                    if ((iT >= a.this.c.a() || iT == -2) && this.f <= 0 && strA != null) {
                        a.this.l("Flushing queue due to bulk upload limit (" + iT + ") for project " + strA);
                        i.this.h();
                        d(this.a, strA);
                        if (SystemClock.elapsedRealtime() >= this.d) {
                            try {
                                this.f5048b.g(strA, a.this.i());
                                return;
                            } catch (RemoteService.ServiceUnavailableException e6) {
                                this.d = SystemClock.elapsedRealtime() + ((long) (e6.a() * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
                                return;
                            }
                        }
                        return;
                    }
                    if (iT <= 0 || hasMessages(2, strA)) {
                        return;
                    }
                    a.this.l("Queue depth " + iT + " - Adding flush in " + this.c);
                    if (this.c >= 0) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 2;
                        messageObtain.obj = strA;
                        messageObtain.arg1 = 1;
                        sendMessageDelayed(messageObtain, this.c);
                    }
                } catch (RuntimeException e7) {
                    com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Worker threw an unhandled exception", e7);
                    synchronized (i.this.a) {
                        i.this.f5046b = null;
                        try {
                            Looper.myLooper().quit();
                            com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Mixpanel will not process any more analytics messages", e7);
                        } catch (Exception e8) {
                            com.mixpanel.android.util.c.d("MixpanelAPI.Messages", "Could not halt looper", e8);
                        }
                    }
                }
            }
        }

        public i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.c;
            long j2 = 1 + j;
            long j3 = this.f5047e;
            if (j3 > 0) {
                long j4 = ((jCurrentTimeMillis - j3) + (this.d * j)) / j2;
                this.d = j4;
                a.this.l("Average send frequency approximately " + (j4 / 1000) + " seconds.");
            }
            this.f5047e = jCurrentTimeMillis;
            this.c = j2;
        }

        protected Handler f() {
            HandlerThread handlerThread = new HandlerThread("com.mixpanel.android.AnalyticsWorker", 10);
            handlerThread.start();
            return new HandlerC0296a(handlerThread.getLooper());
        }

        public void g(Message message) {
            synchronized (this.a) {
                if (this.f5046b == null) {
                    a.this.l("Dead mixpanel worker dropping a message: " + message.what);
                } else {
                    this.f5046b.sendMessage(message);
                }
            }
        }
    }

    a(Context context) {
        this.f5040b = context;
        this.c = g(context);
        i().c();
    }

    public static a h(Context context) {
        a aVar;
        synchronized (d) {
            Context applicationContext = context.getApplicationContext();
            if (d.containsKey(applicationContext)) {
                aVar = d.get(applicationContext);
            } else {
                aVar = new a(applicationContext);
                d.put(applicationContext, aVar);
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        com.mixpanel.android.util.c.i("MixpanelAPI.Messages", str + " (Thread " + Thread.currentThread().getId() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str, Throwable th) {
        com.mixpanel.android.util.c.j("MixpanelAPI.Messages", str + " (Thread " + Thread.currentThread().getId() + ")", th);
    }

    public void c(d dVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.obj = dVar;
        this.a.g(messageObtain);
    }

    protected i d() {
        return new i();
    }

    public void e(d dVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        messageObtain.obj = dVar;
        this.a.g(messageObtain);
    }

    public void f(C0295a c0295a) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = c0295a;
        this.a.g(messageObtain);
    }

    protected com.mixpanel.android.mpmetrics.f g(Context context) {
        return com.mixpanel.android.mpmetrics.f.l(context);
    }

    protected RemoteService i() {
        return new com.mixpanel.android.util.b();
    }

    public void j(c cVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = cVar;
        this.a.g(messageObtain);
    }

    public void k(com.mixpanel.android.mpmetrics.d dVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        messageObtain.obj = dVar;
        this.a.g(messageObtain);
    }

    protected MPDbAdapter n(Context context) {
        return MPDbAdapter.s(context);
    }

    public void o(f fVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = fVar;
        this.a.g(messageObtain);
    }

    public void p(b bVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = bVar.a();
        messageObtain.arg1 = bVar.b() ? 1 : 0;
        this.a.g(messageObtain);
    }

    public void q(g gVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = gVar;
        this.a.g(messageObtain);
    }
}
