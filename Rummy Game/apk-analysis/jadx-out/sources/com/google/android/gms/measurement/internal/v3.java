package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.he;
import com.google.android.gms.internal.measurement.ne;
import com.google.android.gms.internal.measurement.tc;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v3 extends e4 {
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4026e;
    private String f;
    private long g;
    private final long h;
    private List i;
    private String j;
    private int k;
    private String l;
    private String m;
    private String n;
    private long o;
    private String p;

    v3(q5 q5Var, long j) {
        super(q5Var);
        this.o = 0L;
        this.p = null;
        this.h = j;
    }

    @Override // com.google.android.gms.measurement.internal.e4
    @EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    protected final void l() {
        String str;
        String packageName = this.a.f().getPackageName();
        PackageManager packageManager = this.a.f().getPackageManager();
        String str2 = "Unknown";
        int i = RecyclerView.UNDEFINED_DURATION;
        String installerPackageName = "unknown";
        if (packageManager == null) {
            this.a.b().r().b("PackageManager is null, app identity information might be inaccurate. appId", f4.z(packageName));
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                this.a.b().r().b("Error retrieving app installer package name. appId", f4.z(packageName));
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(this.a.f().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    String string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        str2 = packageInfo.versionName;
                        i = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str2;
                        str2 = string;
                        this.a.b().r().c("Error retrieving package info. appId, appName", f4.z(packageName), str2);
                        str2 = str;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Unknown";
            }
        }
        this.c = packageName;
        this.f = installerPackageName;
        this.d = str2;
        this.f4026e = i;
        this.g = 0L;
        boolean z = !TextUtils.isEmpty(this.a.O()) && "am".equals(this.a.P());
        int iX = this.a.x();
        switch (iX) {
            case 0:
                this.a.b().v().a("App measurement collection enabled");
                break;
            case 1:
                this.a.b().u().a("App measurement deactivated via the manifest");
                break;
            case 2:
                this.a.b().v().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                this.a.b().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                this.a.b().u().a("App measurement disabled via the manifest");
                break;
            case 5:
                this.a.b().v().a("App measurement disabled via the init parameters");
                break;
            case 6:
                this.a.b().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                this.a.b().u().a("App measurement disabled via the global data collection setting");
                break;
            default:
                this.a.b().u().a("App measurement disabled due to denied storage consent");
                break;
        }
        this.l = "";
        this.m = "";
        this.a.d();
        if (z) {
            this.m = this.a.O();
        }
        try {
            String strC = c8.c(this.a.f(), "google_app_id", this.a.R());
            this.l = true != TextUtils.isEmpty(strC) ? strC : "";
            if (!TextUtils.isEmpty(strC)) {
                Context contextF = this.a.f();
                String strR = this.a.R();
                com.google.android.gms.common.internal.r.k(contextF);
                Resources resources = contextF.getResources();
                if (TextUtils.isEmpty(strR)) {
                    strR = j5.a(contextF);
                }
                this.m = j5.b("admob_app_id", resources, strR);
            }
            if (iX == 0) {
                this.a.b().v().c("App measurement enabled for app package, google app id", this.c, TextUtils.isEmpty(this.l) ? this.m : this.l);
            }
        } catch (IllegalStateException e2) {
            this.a.b().r().c("Fetching Google App Id failed with exception. appId", f4.z(packageName), e2);
        }
        this.i = null;
        this.a.d();
        List listY = this.a.z().y("analytics.safelisted_events");
        if (listY == null) {
            this.i = listY;
        } else if (listY.isEmpty()) {
            this.a.b().x().a("Safelisted event list is empty. Ignoring");
        } else {
            Iterator it = listY.iterator();
            do {
                if (!it.hasNext()) {
                    this.i = listY;
                }
            } while (this.a.N().Q("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.k = com.google.android.gms.common.l.a.a(this.a.f()) ? 1 : 0;
        } else {
            this.k = 0;
        }
    }

    @Override // com.google.android.gms.measurement.internal.e4
    protected final boolean n() {
        return true;
    }

    final int o() {
        i();
        return this.k;
    }

    final int p() {
        i();
        return this.f4026e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final hb q(String str) {
        String str2;
        String str3;
        long j;
        String str4;
        String str5;
        long j2;
        h();
        String strS = s();
        String strT = t();
        i();
        String str6 = this.d;
        i();
        long j3 = this.f4026e;
        i();
        com.google.android.gms.common.internal.r.k(this.f);
        String str7 = this.f;
        this.a.z().q();
        i();
        h();
        long j4 = this.g;
        long j5 = j4;
        if (j4 == 0) {
            cb cbVarN = this.a.N();
            Context contextF = this.a.f();
            String packageName = this.a.f().getPackageName();
            cbVarN.h();
            com.google.android.gms.common.internal.r.k(contextF);
            com.google.android.gms.common.internal.r.g(packageName);
            PackageManager packageManager = contextF.getPackageManager();
            MessageDigest messageDigestT = cb.t();
            long j6 = -1;
            j6 = -1;
            if (messageDigestT == null) {
                cbVarN.a.b().r().a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (cbVarN.V(contextF, packageName)) {
                            j6 = 0;
                            cbVarN = cbVarN;
                        } else {
                            PackageInfo packageInfoE = com.google.android.gms.common.l.c.a(contextF).e(cbVarN.a.f().getPackageName(), 64);
                            if (packageInfoE.signatures == null || packageInfoE.signatures.length <= 0) {
                                cbVarN.a.b().w().a("Could not get signatures");
                                cbVarN = cbVarN;
                            } else {
                                long jQ0 = cb.q0(messageDigestT.digest(packageInfoE.signatures[0].toByteArray()));
                                j6 = jQ0;
                                cbVarN = jQ0;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        cbVarN.a.b().r().b("Package name not found", e2);
                        j2 = 0;
                    }
                }
                j2 = 0;
                this.g = j2;
                j5 = j2;
            }
            j2 = j6;
            this.g = j2;
            j5 = j2;
        }
        long j7 = j5;
        boolean zO = this.a.o();
        boolean z = !this.a.F().p;
        h();
        if (this.a.o()) {
            ne.b();
            if (this.a.z().B(null, r3.c0)) {
                this.a.b().v().a("Disabled IID for tests.");
            } else {
                try {
                    Class<?> clsLoadClass = this.a.f().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.a.f());
                            if (objInvoke == null) {
                                str2 = null;
                            } else {
                                try {
                                    str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                                } catch (Exception unused) {
                                    this.a.b().x().a("Failed to retrieve Firebase Instance Id");
                                    str2 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            this.a.b().y().a("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        q5 q5Var = this.a;
        long jA = q5Var.F().f4014e.a();
        long jMin = jA == 0 ? q5Var.G : Math.min(q5Var.G, jA);
        i();
        int i = this.k;
        boolean zA = this.a.z().A();
        u4 u4VarF = this.a.F();
        u4VarF.h();
        boolean z2 = u4VarF.o().getBoolean("deferred_analytics_collection", false);
        i();
        String str8 = this.m;
        Boolean boolT = this.a.z().t("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolT == null ? null : Boolean.valueOf(!boolT.booleanValue());
        long j8 = this.h;
        List list = this.i;
        String strH = this.a.F().q().h();
        if (this.j == null) {
            str3 = str8;
            j = j8;
            if (this.a.z().B(null, r3.L0)) {
                this.j = this.a.N().q();
            } else {
                this.j = "";
            }
        } else {
            str3 = str8;
            j = j8;
        }
        String str9 = this.j;
        he.b();
        if (this.a.z().B(null, r3.G0)) {
            h();
            if (this.o == 0) {
                str4 = str9;
            } else {
                str4 = str9;
                long jA2 = this.a.c().a() - this.o;
                if (this.n != null && jA2 > 86400000 && this.p == null) {
                    v();
                }
            }
            if (this.n == null) {
                v();
            }
            str5 = this.n;
        } else {
            str4 = str9;
            str5 = null;
        }
        return new hb(strS, strT, str6, j3, str7, 64000L, j7, str, zO, z, str2, 0L, jMin, i, zA, z2, str3, boolValueOf, j, list, (String) null, strH, str4, str5);
    }

    final String r() {
        i();
        return this.m;
    }

    final String s() {
        i();
        com.google.android.gms.common.internal.r.k(this.c);
        return this.c;
    }

    final String t() {
        tc.b();
        if (this.a.z().B(null, r3.j0)) {
            h();
        }
        i();
        com.google.android.gms.common.internal.r.k(this.l);
        return this.l;
    }

    final List u() {
        return this.i;
    }

    final void v() {
        String str;
        h();
        if (this.a.F().q().i(zzah.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            this.a.N().u().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            this.a.b().q().a("Analytics Storage consent is not granted");
            str = null;
        }
        c4 c4VarQ = this.a.b().q();
        Object[] objArr = new Object[1];
        objArr[0] = str == null ? "null" : "not null";
        c4VarQ.a(String.format("Resetting session stitching token to %s", objArr));
        this.n = str;
        this.o = this.a.c().a();
    }

    final boolean w(String str) {
        String str2 = this.p;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        this.p = str;
        return z;
    }
}
