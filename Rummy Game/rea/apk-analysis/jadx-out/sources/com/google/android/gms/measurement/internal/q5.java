package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.google.android.gms.internal.measurement.qc;
import in.juspay.hypersdk.core.PaymentConstants;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q5 implements m6 {
    private static volatile q5 H;
    private volatile Boolean A;
    protected Boolean B;
    protected Boolean C;
    private volatile boolean D;
    private int E;
    final long G;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3978b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3979e;
    private final c f;
    private final h g;
    private final u4 h;
    private final f4 i;
    private final n5 j;
    private final ca k;
    private final cb l;
    private final z3 m;
    private final com.google.android.gms.common.util.f n;
    private final m8 o;
    private final w7 p;
    private final c2 q;
    private final a8 r;
    private final String s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x3 f3980t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private m9 f3981u;
    private q v;
    private v3 w;
    private Boolean y;
    private long z;
    private boolean x = false;
    private final AtomicInteger F = new AtomicInteger(0);

    q5(u6 u6Var) {
        Bundle bundle;
        com.google.android.gms.common.internal.r.k(u6Var);
        Context context = u6Var.a;
        c cVar = new c(context);
        this.f = cVar;
        o3.a = cVar;
        this.a = context;
        this.f3978b = u6Var.f4018b;
        this.c = u6Var.c;
        this.d = u6Var.d;
        this.f3979e = u6Var.h;
        this.A = u6Var.f4019e;
        this.s = u6Var.j;
        this.D = true;
        com.google.android.gms.internal.measurement.n1 n1Var = u6Var.g;
        if (n1Var != null && (bundle = n1Var.g) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = n1Var.g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.u6.e(this.a);
        com.google.android.gms.common.util.f fVarD = com.google.android.gms.common.util.i.d();
        this.n = fVarD;
        Long l = u6Var.i;
        this.G = l != null ? l.longValue() : fVarD.a();
        this.g = new h(this);
        u4 u4Var = new u4(this);
        u4Var.l();
        this.h = u4Var;
        f4 f4Var = new f4(this);
        f4Var.l();
        this.i = f4Var;
        cb cbVar = new cb(this);
        cbVar.l();
        this.l = cbVar;
        this.m = new z3(new t6(u6Var, this));
        this.q = new c2(this);
        m8 m8Var = new m8(this);
        m8Var.j();
        this.o = m8Var;
        w7 w7Var = new w7(this);
        w7Var.j();
        this.p = w7Var;
        ca caVar = new ca(this);
        caVar.j();
        this.k = caVar;
        a8 a8Var = new a8(this);
        a8Var.l();
        this.r = a8Var;
        n5 n5Var = new n5(this);
        n5Var.l();
        this.j = n5Var;
        com.google.android.gms.internal.measurement.n1 n1Var2 = u6Var.g;
        boolean z = n1Var2 == null || n1Var2.f3735b == 0;
        if (this.a.getApplicationContext() instanceof Application) {
            w7 w7VarI = I();
            if (w7VarI.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) w7VarI.a.a.getApplicationContext();
                if (w7VarI.c == null) {
                    w7VarI.c = new v7(w7VarI, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(w7VarI.c);
                    application.registerActivityLifecycleCallbacks(w7VarI.c);
                    w7VarI.a.b().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().w().a("Application context is not an Application");
        }
        this.j.z(new p5(this, u6Var));
    }

    public static q5 H(Context context, com.google.android.gms.internal.measurement.n1 n1Var, Long l) {
        Bundle bundle;
        if (n1Var != null && (n1Var.f3736e == null || n1Var.f == null)) {
            n1Var = new com.google.android.gms.internal.measurement.n1(n1Var.a, n1Var.f3735b, n1Var.c, n1Var.d, null, null, n1Var.g, null);
        }
        com.google.android.gms.common.internal.r.k(context);
        com.google.android.gms.common.internal.r.k(context.getApplicationContext());
        if (H == null) {
            synchronized (q5.class) {
                if (H == null) {
                    H = new q5(new u6(context, n1Var, l));
                }
            }
        } else if (n1Var != null && (bundle = n1Var.g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.r.k(H);
            H.A = Boolean.valueOf(n1Var.g.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.r.k(H);
        return H;
    }

    static /* bridge */ /* synthetic */ void e(q5 q5Var, u6 u6Var) {
        q5Var.a().h();
        q5Var.g.w();
        q qVar = new q(q5Var);
        qVar.l();
        q5Var.v = qVar;
        v3 v3Var = new v3(q5Var, u6Var.f);
        v3Var.j();
        q5Var.w = v3Var;
        x3 x3Var = new x3(q5Var);
        x3Var.j();
        q5Var.f3980t = x3Var;
        m9 m9Var = new m9(q5Var);
        m9Var.j();
        q5Var.f3981u = m9Var;
        q5Var.l.m();
        q5Var.h.m();
        q5Var.w.k();
        c4 c4VarU = q5Var.b().u();
        q5Var.g.q();
        c4VarU.b("App measurement initialized, version", 64000L);
        q5Var.b().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = v3Var.s();
        if (TextUtils.isEmpty(q5Var.f3978b)) {
            if (q5Var.N().T(strS)) {
                q5Var.b().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                q5Var.b().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        q5Var.b().q().a("Debug-level message logging enabled");
        if (q5Var.E != q5Var.F.get()) {
            q5Var.b().r().c("Not all components initialized", Integer.valueOf(q5Var.E), Integer.valueOf(q5Var.F.get()));
        }
        q5Var.x = true;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(k6 k6Var) {
        if (k6Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(e4 e4Var) {
        if (e4Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!e4Var.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(String.valueOf(e4Var.getClass()))));
        }
    }

    private static final void w(l6 l6Var) {
        if (l6Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!l6Var.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(String.valueOf(l6Var.getClass()))));
        }
    }

    @Pure
    public final q A() {
        w(this.v);
        return this.v;
    }

    @Pure
    public final v3 B() {
        v(this.w);
        return this.w;
    }

    @Pure
    public final x3 C() {
        v(this.f3980t);
        return this.f3980t;
    }

    @Pure
    public final z3 D() {
        return this.m;
    }

    public final f4 E() {
        f4 f4Var = this.i;
        if (f4Var == null || !f4Var.n()) {
            return null;
        }
        return f4Var;
    }

    @Pure
    public final u4 F() {
        u(this.h);
        return this.h;
    }

    @SideEffectFree
    final n5 G() {
        return this.j;
    }

    @Pure
    public final w7 I() {
        v(this.p);
        return this.p;
    }

    @Pure
    public final a8 J() {
        w(this.r);
        return this.r;
    }

    @Pure
    public final m8 K() {
        v(this.o);
        return this.o;
    }

    @Pure
    public final m9 L() {
        v(this.f3981u);
        return this.f3981u;
    }

    @Pure
    public final ca M() {
        v(this.k);
        return this.k;
    }

    @Pure
    public final cb N() {
        u(this.l);
        return this.l;
    }

    @Pure
    public final String O() {
        return this.f3978b;
    }

    @Pure
    public final String P() {
        return this.c;
    }

    @Pure
    public final String Q() {
        return this.d;
    }

    @Pure
    public final String R() {
        return this.s;
    }

    @Override // com.google.android.gms.measurement.internal.m6
    @Pure
    public final n5 a() {
        w(this.j);
        return this.j;
    }

    @Override // com.google.android.gms.measurement.internal.m6
    @Pure
    public final f4 b() {
        w(this.i);
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.m6
    @Pure
    public final com.google.android.gms.common.util.f c() {
        return this.n;
    }

    @Override // com.google.android.gms.measurement.internal.m6
    @Pure
    public final c d() {
        return this.f;
    }

    @Override // com.google.android.gms.measurement.internal.m6
    @Pure
    public final Context f() {
        return this.a;
    }

    final void g() {
        this.F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    final /* synthetic */ void h(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i == 200 || i == 204) {
            if (th == null) {
                F().r.a(true);
                if (bArr != null || bArr.length == 0) {
                    b().q().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble(PaymentConstants.TIMESTAMP, 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        b().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    cb cbVarN = N();
                    q5 q5Var = cbVarN.a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = cbVarN.a.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.p.v(ReactScrollViewHelper.AUTO, "_cmp", bundle);
                        cb cbVarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = cbVarN2.a.a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong(PaymentConstants.TIMESTAMP, Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                cbVarN2.a.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e2) {
                            cbVarN2.a.b().r().b("Failed to persist Deferred Deep Link. exception", e2);
                            return;
                        }
                    }
                    b().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e3) {
                    b().r().b("Failed to parse the Deferred Deep Link response. exception", e3);
                    return;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                F().r.a(true);
                if (bArr != null) {
                }
                b().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
    }

    final void i() {
        this.E++;
    }

    public final void j() {
        a().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (!this.g.A() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            b().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        a8 a8VarJ = J();
        a8VarJ.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) a8VarJ.a.a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            b().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        cb cbVarN = N();
        B().a.g.q();
        URL urlS = cbVarN.s(64000L, strS, (String) pairP.first, F().s.a() - 1);
        if (urlS != null) {
            a8 a8VarJ2 = J();
            o5 o5Var = new o5(this);
            a8VarJ2.h();
            a8VarJ2.k();
            com.google.android.gms.common.internal.r.k(urlS);
            com.google.android.gms.common.internal.r.k(o5Var);
            a8VarJ2.a.a().y(new z7(a8VarJ2, strS, urlS, null, null, o5Var, null));
        }
    }

    final void k(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    public final void l(boolean z) {
        a().h();
        this.D = z;
    }

    protected final void m(com.google.android.gms.internal.measurement.n1 n1Var) {
        i iVar;
        a().h();
        i iVarQ = F().q();
        u4 u4VarF = F();
        q5 q5Var = u4VarF.a;
        u4VarF.h();
        int i = 100;
        int i2 = u4VarF.o().getInt("consent_source", 100);
        h hVar = this.g;
        q5 q5Var2 = hVar.a;
        Boolean boolT = hVar.t("google_analytics_default_allow_ad_storage");
        h hVar2 = this.g;
        q5 q5Var3 = hVar2.a;
        Boolean boolT2 = hVar2.t("google_analytics_default_allow_analytics_storage");
        if (!(boolT == null && boolT2 == null) && F().w(-10)) {
            iVar = new i(boolT, boolT2);
            i = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i2 == 0 || i2 == 30 || i2 == 10 || i2 == 30 || i2 == 30 || i2 == 40)) {
                I().H(i.f3914b, -10, this.G);
            } else if (TextUtils.isEmpty(B().t()) && n1Var != null && n1Var.g != null && F().w(30)) {
                iVar = i.a(n1Var.g);
                if (!iVar.equals(i.f3914b)) {
                    i = 30;
                }
            }
            iVar = null;
        }
        if (iVar != null) {
            I().H(iVar, i, this.G);
            iVarQ = iVar;
        }
        I().L(iVarQ);
        if (F().f4014e.a() == 0) {
            b().v().b("Persisting first open", Long.valueOf(this.G));
            F().f4014e.b(this.G);
        }
        I().n.c();
        if (r()) {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                cb cbVarN = N();
                String strT = B().t();
                u4 u4VarF2 = F();
                u4VarF2.h();
                String string = u4VarF2.o().getString("gmp_app_id", null);
                String strR = B().r();
                u4 u4VarF3 = F();
                u4VarF3.h();
                if (cbVarN.b0(strT, string, strR, u4VarF3.o().getString("admob_app_id", null))) {
                    b().u().a("Rechecking which service to use due to a GMP App Id change");
                    u4 u4VarF4 = F();
                    u4VarF4.h();
                    Boolean boolR = u4VarF4.r();
                    SharedPreferences.Editor editorEdit = u4VarF4.o().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        u4VarF4.s(boolR);
                    }
                    C().q();
                    this.f3981u.Q();
                    this.f3981u.P();
                    F().f4014e.b(this.G);
                    F().g.b(null);
                }
                u4 u4VarF5 = F();
                String strT2 = B().t();
                u4VarF5.h();
                SharedPreferences.Editor editorEdit2 = u4VarF5.o().edit();
                editorEdit2.putString("gmp_app_id", strT2);
                editorEdit2.apply();
                u4 u4VarF6 = F();
                String strR2 = B().r();
                u4VarF6.h();
                SharedPreferences.Editor editorEdit3 = u4VarF6.o().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            if (!F().q().i(zzah.ANALYTICS_STORAGE)) {
                F().g.b(null);
            }
            I().D(F().g.a());
            qc.b();
            if (this.g.B(null, r3.e0)) {
                try {
                    N().a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().f4015t.a())) {
                        b().w().a("Remote config removed with active feature rollouts");
                        F().f4015t.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().i0();
                }
                M().d.a();
                L().S(new AtomicReference());
                L().v(F().w.a());
            }
        } else if (o()) {
            if (!N().S("android.permission.INTERNET")) {
                b().r().a("App is missing INTERNET permission");
            }
            if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                b().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!com.google.android.gms.common.l.c.a(this.a).f() && !this.g.G()) {
                if (!cb.Y(this.a)) {
                    b().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!cb.Z(this.a, false)) {
                    b().r().a("AppMeasurementService not registered/enabled");
                }
            }
            b().r().a("Uploading is not possible. App measurement disabled");
        }
        F().n.a(true);
    }

    public final boolean n() {
        return this.A != null && this.A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        a().h();
        return this.D;
    }

    @Pure
    public final boolean q() {
        return TextUtils.isEmpty(this.f3978b);
    }

    protected final boolean r() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        a().h();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (!bool.booleanValue() && Math.abs(this.n.c() - this.z) > 1000)) {
            this.z = this.n.c();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (com.google.android.gms.common.l.c.a(this.a).f() || this.g.G() || (cb.Y(this.a) && cb.Z(this.a, false))));
            this.y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    @Pure
    public final boolean s() {
        return this.f3979e;
    }

    public final int x() {
        a().h();
        if (this.g.E()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a().h();
        if (!this.D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        h hVar = this.g;
        c cVar = hVar.a.f;
        Boolean boolT = hVar.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    @Pure
    public final c2 y() {
        c2 c2Var = this.q;
        if (c2Var != null) {
            return c2Var;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final h z() {
        return this.g;
    }
}
