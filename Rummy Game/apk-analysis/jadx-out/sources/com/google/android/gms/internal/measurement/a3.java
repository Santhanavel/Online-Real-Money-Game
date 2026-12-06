package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a3 {
    private static volatile a3 i;
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.util.f f3654b;
    protected final ExecutorService c;
    private final com.google.android.gms.measurement.a.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f3655e;
    private int f;
    private boolean g;
    private volatile e1 h;

    protected a3(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !r(str2, str3)) {
            this.a = "FA";
        } else {
            this.a = str;
        }
        this.f3654b = com.google.android.gms.common.util.i.d();
        y0.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new h2(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.d = new com.google.android.gms.measurement.a.a(this);
        this.f3655e = new ArrayList();
        try {
            if (com.google.android.gms.measurement.internal.c8.c(context, "google_app_id", com.google.android.gms.measurement.internal.j5.a(context)) != null && !n()) {
                this.g = true;
                Log.w(this.a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (!r(str2, str3)) {
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        q(new x1(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new z2(this));
        }
    }

    protected static final boolean n() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Exception exc, boolean z, boolean z2) {
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            a(5, "Error with data collection. Data lost.", exc, null, null);
        }
        Log.w(this.a, "Error with data collection. Data lost.", exc);
    }

    private final void p(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        q(new n2(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(p2 p2Var) {
        this.c.execute(p2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(String str, String str2) {
        return (str2 == null || str == null || n()) ? false : true;
    }

    public static a3 x(Context context, String str, String str2, String str3, Bundle bundle) {
        com.google.android.gms.common.internal.r.k(context);
        if (i == null) {
            synchronized (a3.class) {
                if (i == null) {
                    i = new a3(context, str, str2, str3, bundle);
                }
            }
        }
        return i;
    }

    public final String A() {
        a1 a1Var = new a1();
        q(new b2(this, a1Var));
        return a1Var.m(50L);
    }

    public final String B() {
        a1 a1Var = new a1();
        q(new e2(this, a1Var));
        return a1Var.m(500L);
    }

    public final String C() {
        a1 a1Var = new a1();
        q(new d2(this, a1Var));
        return a1Var.m(500L);
    }

    public final String D() {
        a1 a1Var = new a1();
        q(new a2(this, a1Var));
        return a1Var.m(500L);
    }

    public final List E(String str, String str2) {
        a1 a1Var = new a1();
        q(new r1(this, str, str2, a1Var));
        List list = (List) a1.x(a1Var.k(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final Map F(String str, String str2, boolean z) {
        a1 a1Var = new a1();
        q(new f2(this, str, str2, z, a1Var));
        Bundle bundleK = a1Var.k(5000L);
        if (bundleK == null || bundleK.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleK.size());
        for (String str3 : bundleK.keySet()) {
            Object obj = bundleK.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void J(String str) {
        q(new y1(this, str));
    }

    public final void K(String str, String str2, Bundle bundle) {
        q(new q1(this, str, str2, bundle));
    }

    public final void L(String str) {
        q(new z1(this, str));
    }

    public final void M(String str, Bundle bundle) {
        p(null, str, bundle, false, true, null);
    }

    public final void N(String str, String str2, Bundle bundle) {
        p(str, str2, bundle, true, true, null);
    }

    public final void a(int i2, String str, Object obj, Object obj2, Object obj3) {
        q(new g2(this, false, 5, str, obj, null, null));
    }

    public final void b(com.google.android.gms.measurement.internal.s6 s6Var) {
        com.google.android.gms.common.internal.r.k(s6Var);
        synchronized (this.f3655e) {
            for (int i2 = 0; i2 < this.f3655e.size(); i2++) {
                if (s6Var.equals(((Pair) this.f3655e.get(i2)).first)) {
                    Log.w(this.a, "OnEventListener already registered.");
                    return;
                }
            }
            q2 q2Var = new q2(s6Var);
            this.f3655e.add(new Pair(s6Var, q2Var));
            if (this.h != null) {
                try {
                    this.h.registerOnMeasurementEventListener(q2Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            q(new m2(this, q2Var));
        }
    }

    public final void c() {
        q(new v1(this));
    }

    public final void d(Bundle bundle) {
        q(new p1(this, bundle));
    }

    public final void e(Activity activity, String str, String str2) {
        q(new t1(this, activity, str, str2));
    }

    public final void f(boolean z) {
        q(new k2(this, z));
    }

    public final void g(Bundle bundle) {
        q(new l2(this, bundle));
    }

    public final void h(Boolean bool) {
        q(new u1(this, bool));
    }

    public final void i(long j) {
        q(new w1(this, j));
    }

    public final void j(String str) {
        q(new s1(this, str));
    }

    public final void k(String str, String str2, Object obj, boolean z) {
        q(new o2(this, str, str2, obj, z));
    }

    public final int s(String str) {
        a1 a1Var = new a1();
        q(new i2(this, str, a1Var));
        Integer num = (Integer) a1.x(a1Var.k(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long t() {
        a1 a1Var = new a1();
        q(new c2(this, a1Var));
        Long l = (Long) a1.x(a1Var.k(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f3654b.a()).nextLong();
        int i2 = this.f + 1;
        this.f = i2;
        return jNextLong + ((long) i2);
    }

    public final com.google.android.gms.measurement.a.a u() {
        return this.d;
    }

    protected final e1 w(Context context, boolean z) {
        try {
            return d1.asInterface(DynamiteModule.e(context, DynamiteModule.f3628b, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e2) {
            o(e2, true, false);
            return null;
        }
    }

    public final String z() {
        a1 a1Var = new a1();
        q(new j2(this, a1Var));
        return a1Var.m(120000L);
    }
}
