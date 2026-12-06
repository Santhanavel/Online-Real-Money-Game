package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.gameskraft.rummyculture.BuildConfig;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: MPConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static boolean r = false;
    private static f s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f5053t = new Object();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5054b;
    private final boolean c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5055e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private String i;
    private String j;
    private String k;
    private String l;
    private final int m;
    private final int n;
    private boolean o;
    private SSLSocketFactory p;
    private com.mixpanel.android.util.d q;

    f(Bundle bundle, Context context) {
        SSLSocketFactory socketFactory = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            socketFactory = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e2) {
            com.mixpanel.android.util.c.f("MixpanelAPI.Conf", "System has no SSL support. Built-in events editor will not be available", e2);
        }
        this.p = socketFactory;
        boolean z = bundle.getBoolean("com.mixpanel.android.MPConfig.EnableDebugLogging", false);
        r = z;
        if (z) {
            com.mixpanel.android.util.c.g(2);
        }
        if (bundle.containsKey("com.mixpanel.android.MPConfig.DebugFlushInterval")) {
            com.mixpanel.android.util.c.k("MixpanelAPI.Conf", "We do not support com.mixpanel.android.MPConfig.DebugFlushInterval anymore. There will only be one flush interval. Please, update your AndroidManifest.xml.");
        }
        this.a = bundle.getInt("com.mixpanel.android.MPConfig.BulkUploadLimit", 40);
        this.f5054b = bundle.getInt("com.mixpanel.android.MPConfig.FlushInterval", 60000);
        this.c = bundle.getBoolean("com.mixpanel.android.MPConfig.FlushOnBackground", true);
        this.f5055e = bundle.getInt("com.mixpanel.android.MPConfig.MinimumDatabaseLimit", 20971520);
        bundle.getString("com.mixpanel.android.MPConfig.ResourcePackageName");
        this.f = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableDecideChecker", false);
        this.g = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableAppOpenEvent", true);
        this.h = bundle.getBoolean("com.mixpanel.android.MPConfig.DisableExceptionHandler", false);
        this.m = bundle.getInt("com.mixpanel.android.MPConfig.MinimumSessionDuration", 10000);
        this.n = bundle.getInt("com.mixpanel.android.MPConfig.SessionTimeoutDuration", Integer.MAX_VALUE);
        this.o = bundle.getBoolean("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation", true);
        Object obj = bundle.get("com.mixpanel.android.MPConfig.DataExpiration");
        long jFloatValue = 432000000;
        if (obj != null) {
            try {
                if (obj instanceof Integer) {
                    jFloatValue = ((Integer) obj).intValue();
                } else {
                    if (!(obj instanceof Float)) {
                        throw new NumberFormatException(obj.toString() + " is not a number.");
                    }
                    jFloatValue = (long) ((Float) obj).floatValue();
                }
            } catch (Exception e3) {
                com.mixpanel.android.util.c.d("MixpanelAPI.Conf", "Error parsing com.mixpanel.android.MPConfig.DataExpiration meta-data value", e3);
            }
        }
        this.d = jFloatValue;
        boolean z2 = !bundle.containsKey("com.mixpanel.android.MPConfig.UseIpAddressForGeolocation");
        String string = bundle.getString("com.mixpanel.android.MPConfig.EventsEndpoint");
        if (string != null) {
            x(z2 ? string : g(string, s()));
        } else {
            y("https://api.mixpanel.com");
        }
        String string2 = bundle.getString("com.mixpanel.android.MPConfig.PeopleEndpoint");
        if (string2 != null) {
            B(z2 ? string2 : g(string2, s()));
        } else {
            C("https://api.mixpanel.com");
        }
        String string3 = bundle.getString("com.mixpanel.android.MPConfig.GroupsEndpoint");
        if (string3 != null) {
            z(z2 ? string3 : g(string3, s()));
        } else {
            A("https://api.mixpanel.com");
        }
        String string4 = bundle.getString("com.mixpanel.android.MPConfig.DecideEndpoint");
        if (string4 != null) {
            u(string4);
        } else {
            v("https://api.mixpanel.com");
        }
        com.mixpanel.android.util.c.i("MixpanelAPI.Conf", toString());
    }

    private void A(String str) {
        z(g(str + "/groups/", s()));
    }

    private void B(String str) {
        this.j = str;
    }

    private void C(String str) {
        B(g(str + "/engage/", s()));
    }

    private String g(String str, boolean z) {
        boolean zContains = str.contains("?ip=");
        String str2 = BuildConfig.DISABLE_CONSOLE;
        if (zContains) {
            StringBuilder sb = new StringBuilder();
            sb.append(str.substring(0, str.indexOf("?ip=")));
            sb.append("?ip=");
            if (!z) {
                str2 = "0";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("?ip=");
        if (!z) {
            str2 = "0";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    public static f l(Context context) {
        synchronized (f5053t) {
            if (s == null) {
                s = t(context.getApplicationContext());
            }
        }
        return s;
    }

    private boolean s() {
        return this.o;
    }

    static f t(Context context) {
        String packageName = context.getPackageName();
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            if (bundle == null) {
                bundle = new Bundle();
            }
            return new f(bundle, context);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("Can't configure Mixpanel with package name " + packageName, e2);
        }
    }

    private void u(String str) {
        this.l = str;
    }

    private void v(String str) {
        u(str + "/decide");
    }

    private void x(String str) {
        this.i = str;
    }

    private void y(String str) {
        x(g(str + "/track/", s()));
    }

    private void z(String str) {
        this.k = str;
    }

    public void D(String str) {
        y(str);
        C(str);
        A(str);
        v(str);
    }

    public void E(boolean z) {
        this.o = z;
        x(g(h(), z));
        B(g(p(), z));
        z(g(k(), z));
    }

    public int a() {
        return this.a;
    }

    public long b() {
        return this.d;
    }

    public String c() {
        return this.l;
    }

    public boolean d() {
        return this.g;
    }

    public boolean e() {
        return this.f;
    }

    public boolean f() {
        return this.h;
    }

    public String h() {
        return this.i;
    }

    public int i() {
        return this.f5054b;
    }

    public boolean j() {
        return this.c;
    }

    public String k() {
        return this.k;
    }

    public int m() {
        return this.f5055e;
    }

    public int n() {
        return this.m;
    }

    public synchronized com.mixpanel.android.util.d o() {
        return this.q;
    }

    public String p() {
        return this.j;
    }

    public synchronized SSLSocketFactory q() {
        return this.p;
    }

    public int r() {
        return this.n;
    }

    public String toString() {
        return "Mixpanel (6.3.0) configured with:\n    BulkUploadLimit " + a() + "\n    FlushInterval " + i() + "\n    DataExpiration " + b() + "\n    MinimumDatabaseLimit " + m() + "\n    DisableAppOpenEvent " + d() + "\n    EnableDebugLogging " + r + "\n    EventsEndpoint " + h() + "\n    PeopleEndpoint " + p() + "\n    DecideEndpoint " + c() + "\n    DisableDecideChecker " + e() + "\n    MinimumSessionDuration: " + n() + "\n    SessionTimeoutDuration: " + r() + "\n    DisableExceptionHandler: " + f() + "\n    FlushOnBackground: " + j();
    }

    public void w(boolean z) {
        r = z;
        com.mixpanel.android.util.c.g(z ? 2 : Integer.MAX_VALUE);
    }
}
