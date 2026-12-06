package com.clevertap.android.sdk;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.app.usage.UsageStatsManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.clevertap.android.sdk.task.Task;
import com.facebook.react.modules.appstate.AppStateModule;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class u {
    static int m = -1;
    private d c;
    private final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f2652e;
    private final s k;
    private final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2651b = false;
    private final Object f = new Object();
    private boolean g = false;
    private String h = null;
    private boolean j = false;
    private final ArrayList<com.clevertap.android.sdk.validation.b> l = new ArrayList<>();
    private String i = null;

    /* JADX INFO: compiled from: DeviceInfo.java */
    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            u.this.y();
            return null;
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    class b implements com.clevertap.android.sdk.task.g<Void> {
        b() {
        }

        @Override // com.clevertap.android.sdk.task.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r4) {
            u.this.u().s(u.this.d.d() + ":async_deviceID", "DeviceID initialized successfully!" + Thread.currentThread());
            CleverTapAPI.s0(u.this.f2652e, u.this.d).x(u.this.z());
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    class c implements Callable<Void> {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            u.this.R(this.a);
            return null;
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    private class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2655e;
        private final boolean j;
        private final double o;
        private String p;
        private final String n = F();
        private final String k = C();
        private final String l = D();
        private final String g = y();
        private final String h = z();
        private final String c = t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2654b = s();
        private final String i = A();
        private final String a = r();
        private final String d = u();
        private final int m = E();
        private final double f = w();

        d() {
            x();
            this.o = G();
            H();
            this.f2655e = v();
            this.j = B();
            if (Build.VERSION.SDK_INT >= 28) {
                this.p = q();
            }
        }

        @SuppressLint({"MissingPermission"})
        private String A() {
            return j0.m(u.this.f2652e);
        }

        private boolean B() {
            try {
                return androidx.core.app.l.i(u.this.f2652e).a();
            } catch (RuntimeException e2) {
                d0.a("Runtime exception caused when checking whether notification are enabled or not");
                e2.printStackTrace();
                return true;
            }
        }

        private String C() {
            return "Android";
        }

        private String D() {
            return Build.VERSION.RELEASE;
        }

        private int E() {
            return BuildConfig.VERSION_CODE;
        }

        private String F() {
            try {
                return u.this.f2652e.getPackageManager().getPackageInfo(u.this.f2652e.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused) {
                d0.a("Unable to get app version");
                return null;
            }
        }

        private double G() {
            int iWidth;
            float f;
            WindowManager windowManager = (WindowManager) u.this.f2652e.getSystemService("window");
            if (windowManager == null) {
                return 0.0d;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Configuration configuration = u.this.f2652e.getResources().getConfiguration();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemGestures());
                iWidth = (currentWindowMetrics.getBounds().width() - insetsIgnoringVisibility.right) - insetsIgnoringVisibility.left;
                f = configuration.densityDpi;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                iWidth = displayMetrics.widthPixels;
                f = displayMetrics.xdpi;
            }
            return I(iWidth / f);
        }

        private int H() {
            WindowManager windowManager = (WindowManager) u.this.f2652e.getSystemService("window");
            if (windowManager == null) {
                return 0;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemGestures());
                return (currentWindowMetrics.getBounds().width() - insetsIgnoringVisibility.right) - insetsIgnoringVisibility.left;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        }

        private double I(double d) {
            return Math.round(d * 100.0d) / 100.0d;
        }

        private String q() {
            int appStandbyBucket = ((UsageStatsManager) u.this.f2652e.getSystemService("usagestats")).getAppStandbyBucket();
            if (appStandbyBucket == 10) {
                return AppStateModule.APP_STATE_ACTIVE;
            }
            if (appStandbyBucket == 20) {
                return "working_set";
            }
            if (appStandbyBucket == 30) {
                return "frequent";
            }
            if (appStandbyBucket != 40) {
                return appStandbyBucket != 45 ? "" : "restricted";
            }
            return "rare";
        }

        private String r() {
            if (Build.VERSION.SDK_INT < 18 || !u.this.f2652e.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
                return u.this.f2652e.getPackageManager().hasSystemFeature("android.hardware.bluetooth") ? "classic" : "none";
            }
            return "ble";
        }

        private int s() {
            try {
                return u.this.f2652e.getPackageManager().getPackageInfo(u.this.f2652e.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                d0.a("Unable to get app build");
                return 0;
            }
        }

        private String t() {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) u.this.f2652e.getSystemService("phone");
                if (telephonyManager != null) {
                    return telephonyManager.getNetworkOperatorName();
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        private String u() {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) u.this.f2652e.getSystemService("phone");
                return telephonyManager != null ? telephonyManager.getSimCountryIso() : "";
            } catch (Throwable unused) {
                return "";
            }
        }

        private int v() {
            WindowManager windowManager = (WindowManager) u.this.f2652e.getSystemService("window");
            if (windowManager == null) {
                return 0;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                return u.this.f2652e.getResources().getConfiguration().densityDpi;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.densityDpi;
        }

        private double w() {
            int iHeight;
            float f;
            WindowManager windowManager = (WindowManager) u.this.f2652e.getSystemService("window");
            if (windowManager == null) {
                return 0.0d;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Configuration configuration = u.this.f2652e.getResources().getConfiguration();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemGestures());
                iHeight = (currentWindowMetrics.getBounds().height() - insetsIgnoringVisibility.top) - insetsIgnoringVisibility.bottom;
                f = configuration.densityDpi;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                iHeight = displayMetrics.heightPixels;
                f = displayMetrics.ydpi;
            }
            return I(iHeight / f);
        }

        private int x() {
            WindowManager windowManager = (WindowManager) u.this.f2652e.getSystemService("window");
            if (windowManager == null) {
                return 0;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemGestures());
                return (currentWindowMetrics.getBounds().height() - insetsIgnoringVisibility.top) - insetsIgnoringVisibility.bottom;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }

        private String y() {
            return Build.MANUFACTURER;
        }

        private String z() {
            return Build.MODEL.replace(y(), "");
        }
    }

    u(Context context, n nVar, String str, s sVar) {
        this.f2652e = context;
        this.d = nVar;
        this.k = sVar;
        W(str);
        u().s(nVar.d() + ":async_deviceID", "DeviceInfo() called");
    }

    private String A() {
        return "deviceId:" + this.d.d();
    }

    public static int B(Context context) {
        if (m == -1) {
            try {
                if (((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 4) {
                    m = 3;
                    return 3;
                }
            } catch (Exception e2) {
                d0.a("Failed to decide whether device is a TV!");
                e2.printStackTrace();
            }
            try {
                m = context.getResources().getBoolean(R$bool.ctIsTablet) ? 2 : 1;
            } catch (Exception e3) {
                d0.a("Failed to decide whether device is a smart phone or tablet!");
                e3.printStackTrace();
                m = 0;
            }
        }
        return m;
    }

    private String C() {
        return g0.i(this.f2652e, D(), null);
    }

    private String D() {
        return "fallbackId:" + this.d.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(String str) {
        u().s(this.d.d() + ":async_deviceID", "Called initDeviceID()");
        if (this.d.j()) {
            if (str == null) {
                this.d.m().l(Y(18, new String[0]));
            }
        } else if (str != null) {
            this.d.m().l(Y(19, new String[0]));
        }
        u().s(this.d.d() + ":async_deviceID", "Calling _getDeviceID");
        String strA = a();
        u().s(this.d.d() + ":async_deviceID", "Called _getDeviceID");
        if (strA != null && strA.trim().length() > 2) {
            u().s(this.d.d(), "CleverTap ID already present for profile");
            if (str != null) {
                u().m(this.d.d(), Y(20, strA, str));
                return;
            }
            return;
        }
        if (this.d.j()) {
            j(str);
            return;
        }
        if (this.d.w()) {
            h();
            l();
            u().s(this.d.d() + ":async_deviceID", "initDeviceID() done executing!");
            return;
        }
        u().s(this.d.d() + ":async_deviceID", "Calling generateDeviceID()");
        l();
        u().s(this.d.d() + ":async_deviceID", "Called generateDeviceID()");
    }

    private String Y(int i, String... strArr) {
        com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(514, i, strArr);
        this.l.add(bVarB);
        return bVarB.b();
    }

    private void Z() {
        g0.s(this.f2652e, A());
    }

    private String a() {
        synchronized (this.f) {
            if (!this.d.s()) {
                return g0.i(this.f2652e, A(), null);
            }
            String strI = g0.i(this.f2652e, A(), null);
            if (strI == null) {
                strI = g0.i(this.f2652e, "deviceId", null);
            }
            return strI;
        }
    }

    private synchronized void d0() {
        if (C() == null) {
            synchronized (this.f) {
                String str = "__i" + UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                if (str.trim().length() > 2) {
                    e0(str);
                } else {
                    u().s(this.d.d(), "Unable to generate fallback error device ID");
                }
            }
        }
    }

    private void e0(String str) {
        u().s(this.d.d(), "Updating the fallback id - " + str);
        g0.q(this.f2652e, D(), str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a6 A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:11:0x0065, B:17:0x006f, B:19:0x00a6, B:20:0x00b5, B:23:0x00b8), top: B:58:0x0065, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b8 A[Catch: all -> 0x006c, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x006c, blocks: (B:11:0x0065, B:17:0x006f, B:19:0x00a6, B:20:0x00b5, B:23:0x00b8), top: B:58:0x0065, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0140 A[Catch: all -> 0x015e, TryCatch #3 {, blocks: (B:38:0x0138, B:40:0x0140, B:41:0x014f, B:44:0x0152, B:45:0x015c), top: B:59:0x0138, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0152 A[Catch: all -> 0x015e, TRY_ENTER, TryCatch #3 {, blocks: (B:38:0x0138, B:40:0x0140, B:41:0x014f, B:44:0x0152, B:45:0x015c), top: B:59:0x0138, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private synchronized void h() {
        u().s(this.d.d() + ":async_deviceID", "fetchGoogleAdID() called!");
        if (E() == null && !this.f2651b) {
            String str = null;
            boolean z = true;
            try {
                this.f2651b = true;
                Object objInvoke = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient").getMethod("getAdvertisingIdInfo", Context.class).invoke(null, this.f2652e);
                Boolean bool = (Boolean) objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(objInvoke, new Object[0]);
                synchronized (this.a) {
                    if (bool != null) {
                        try {
                            if (bool.booleanValue()) {
                            }
                            this.j = z;
                            u().s(this.d.d() + ":async_deviceID", "limitAdTracking = " + this.j);
                            if (this.j) {
                                u().f(this.d.d(), "Device user has opted out of sharing Advertising ID, falling back to random UUID for CleverTap ID generation");
                                return;
                            }
                            str = (String) objInvoke.getClass().getMethod("getId", new Class[0]).invoke(objInvoke, new Object[0]);
                            if (str != null && str.trim().length() > 2) {
                                synchronized (this.a) {
                                    if (str.contains("00000000")) {
                                        u().f(this.d.d(), "Device user has opted out of sharing Advertising ID, falling back to random UUID for CleverTap ID generation");
                                        return;
                                    }
                                    this.h = str.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                                }
                            }
                            u().s(this.d.d() + ":async_deviceID", "fetchGoogleAdID() done executing!");
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    z = false;
                    this.j = z;
                    u().s(this.d.d() + ":async_deviceID", "limitAdTracking = " + this.j);
                    if (this.j) {
                        u().f(this.d.d(), "Device user has opted out of sharing Advertising ID, falling back to random UUID for CleverTap ID generation");
                        return;
                    }
                    str = (String) objInvoke.getClass().getMethod("getId", new Class[0]).invoke(objInvoke, new Object[0]);
                    if (str != null) {
                        synchronized (this.a) {
                            if (str.contains("00000000")) {
                                u().f(this.d.d(), "Device user has opted out of sharing Advertising ID, falling back to random UUID for CleverTap ID generation");
                                return;
                            }
                            this.h = str.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                        }
                    }
                    u().s(this.d.d() + ":async_deviceID", "fetchGoogleAdID() done executing!");
                }
            } catch (Throwable th2) {
                if (th2.getCause() != null) {
                    u().s(this.d.d(), "Failed to get Advertising ID: " + th2.toString() + th2.getCause().toString());
                } else {
                    u().s(this.d.d(), "Failed to get Advertising ID: " + th2.toString());
                }
            }
        }
    }

    private synchronized void l() {
        String strM;
        String str;
        u().s(this.d.d() + ":async_deviceID", "generateDeviceID() called!");
        String strE = E();
        if (strE != null) {
            str = "__g" + strE;
        } else {
            synchronized (this.f) {
                strM = m();
            }
            str = strM;
        }
        k(str);
        u().s(this.d.d() + ":async_deviceID", "generateDeviceID() done executing!");
    }

    private String m() {
        return "__" + UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    public static int o(Context context) {
        return context.getApplicationInfo().icon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 u() {
        return this.d.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d y() {
        if (this.c == null) {
            this.c = new d();
        }
        return this.c;
    }

    public String E() {
        String str;
        synchronized (this.a) {
            str = this.h;
        }
        return str;
    }

    public double F() {
        return y().f;
    }

    public String G() {
        return this.i;
    }

    public String H() {
        return y().g;
    }

    public String I() {
        return y().h;
    }

    public String J() {
        return y().i;
    }

    public boolean K() {
        return y().j;
    }

    public String L() {
        return y().k;
    }

    public String M() {
        return y().l;
    }

    public int N() {
        return y().m;
    }

    public ArrayList<com.clevertap.android.sdk.validation.b> O() {
        ArrayList<com.clevertap.android.sdk.validation.b> arrayList = (ArrayList) this.l.clone();
        this.l.clear();
        return arrayList;
    }

    public String P() {
        return y().n;
    }

    public double Q() {
        return y().o;
    }

    @SuppressLint({"MissingPermission"})
    public Boolean S() {
        BluetoothAdapter defaultAdapter;
        try {
            if (this.f2652e.getPackageManager().checkPermission("android.permission.BLUETOOTH", this.f2652e.getPackageName()) != 0 || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
                return null;
            }
            return Boolean.valueOf(defaultAdapter.isEnabled());
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean T() {
        return z() != null && z().startsWith("__i");
    }

    public boolean U() {
        boolean z;
        synchronized (this.a) {
            z = this.j;
        }
        return z;
    }

    public Boolean V() {
        ConnectivityManager connectivityManager;
        if (this.f2652e.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || (connectivityManager = (ConnectivityManager) this.f2652e.getSystemService("connectivity")) == null) {
            return null;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return Boolean.valueOf(activeNetworkInfo != null && activeNetworkInfo.getType() == 1 && activeNetworkInfo.isConnected());
    }

    void W(String str) {
        com.clevertap.android.sdk.task.a.a(this.d).a().d("getDeviceCachedInfo", new a());
        Task taskA = com.clevertap.android.sdk.task.a.a(this.d).a();
        taskA.b(new b());
        taskA.d("initDeviceID", new c(str));
    }

    String X() {
        String strZ = z();
        if (strZ == null) {
            return null;
        }
        return "OptOut:" + strZ;
    }

    public void a0() {
        String strX = X();
        if (strX == null) {
            this.d.m().s(this.d.d(), "Unable to set current user OptOut state from storage: storage key is null");
            return;
        }
        boolean zB = g0.b(this.f2652e, this.d, strX);
        this.k.O(zB);
        this.d.m().s(this.d.d(), "Set current user OptOut state from storage to: " + zB + " for key: " + strX);
    }

    void b0() {
        boolean zB = g0.b(this.f2652e, this.d, "NetworkInfo");
        this.d.m().s(this.d.d(), "Setting device network info reporting state from storage to " + zB);
        this.g = zB;
    }

    void c0(String str) {
        this.i = str;
    }

    void g(boolean z) {
        this.g = z;
        g0.n(this.f2652e, g0.t(this.d, "NetworkInfo"), this.g);
        this.d.m().s(this.d.d(), "Device Network Information reporting set to " + this.g);
    }

    public void i() {
        k(m());
    }

    public void j(String str) {
        if (!j0.x(str)) {
            d0();
            Z();
            u().m(this.d.d(), Y(21, str, C()));
            return;
        }
        u().m(this.d.d(), "Setting CleverTap ID to custom CleverTap ID : " + str);
        k("__h" + str);
    }

    @SuppressLint({"CommitPrefEdits"})
    public void k(String str) {
        u().s(this.d.d(), "Force updating the device ID to " + str);
        synchronized (this.f) {
            g0.q(this.f2652e, A(), str);
        }
    }

    public String n() {
        return y().p;
    }

    public JSONObject p() {
        try {
            return com.clevertap.android.sdk.p0.a.b(this, this.k.n(), this.g, E() != null ? new com.clevertap.android.sdk.m0.g(this.f2652e, this.d, this).b() : false);
        } catch (Throwable th) {
            this.d.m().t(this.d.d(), "Failed to construct App Launched event", th);
            return new JSONObject();
        }
    }

    String q() {
        return z();
    }

    public String r() {
        return y().a;
    }

    public int s() {
        return y().f2654b;
    }

    public String t() {
        return y().c;
    }

    public Context v() {
        return this.f2652e;
    }

    public String w() {
        return y().d;
    }

    public int x() {
        return y().f2655e;
    }

    public String z() {
        return a() != null ? a() : C();
    }
}
