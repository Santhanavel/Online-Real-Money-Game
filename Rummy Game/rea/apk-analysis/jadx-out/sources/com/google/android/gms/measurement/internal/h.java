package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.google.logging.type.LogSeverity;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends k6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f3903b;
    private g c;
    private Boolean d;

    h(q5 q5Var) {
        super(q5Var);
        this.c = new g() { // from class: com.google.android.gms.measurement.internal.f
            @Override // com.google.android.gms.measurement.internal.g
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public static final long I() {
        return ((Long) r3.d.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) r3.D.a(null)).longValue();
    }

    private final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            com.google.android.gms.common.internal.r.k(str3);
            return str3;
        } catch (ClassNotFoundException e2) {
            this.a.b().r().b("Could not find SystemProperties class", e2);
            return "";
        } catch (IllegalAccessException e3) {
            this.a.b().r().b("Could not access SystemProperties.get()", e3);
            return "";
        } catch (NoSuchMethodException e4) {
            this.a.b().r().b("Could not find SystemProperties.get() method", e4);
            return "";
        } catch (InvocationTargetException e5) {
            this.a.b().r().b("SystemProperties.get() threw an exception", e5);
            return "";
        }
    }

    public final boolean A() {
        Boolean boolT = t("google_analytics_adid_collection_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean B(String str, q3 q3Var) {
        if (str == null) {
            return ((Boolean) q3Var.a(null)).booleanValue();
        }
        String strE = this.c.e(str, q3Var.b());
        return TextUtils.isEmpty(strE) ? ((Boolean) q3Var.a(null)).booleanValue() : ((Boolean) q3Var.a(Boolean.valueOf(BuildConfig.DISABLE_CONSOLE.equals(strE)))).booleanValue();
    }

    public final boolean C(String str) {
        return BuildConfig.DISABLE_CONSOLE.equals(this.c.e(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean boolT = t("google_analytics_automatic_screen_reporting_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean E() {
        this.a.d();
        Boolean boolT = t("firebase_analytics_collection_deactivated");
        return boolT != null && boolT.booleanValue();
    }

    public final boolean F(String str) {
        return BuildConfig.DISABLE_CONSOLE.equals(this.c.e(str, "measurement.event_sampling_enabled"));
    }

    final boolean G() {
        if (this.f3903b == null) {
            Boolean boolT = t("app_measurement_lite");
            this.f3903b = boolT;
            if (boolT == null) {
                this.f3903b = Boolean.FALSE;
            }
        }
        return this.f3903b.booleanValue() || !this.a.s();
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean H() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    ApplicationInfo applicationInfo = this.a.f().getApplicationInfo();
                    String strA = com.google.android.gms.common.util.n.a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        boolean z = false;
                        if (str != null && str.equals(strA)) {
                            z = true;
                        }
                        this.d = Boolean.valueOf(z);
                    }
                    if (this.d == null) {
                        this.d = Boolean.TRUE;
                        this.a.b().r().a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.d.booleanValue();
    }

    public final double k(String str, q3 q3Var) {
        if (str == null) {
            return ((Double) q3Var.a(null)).doubleValue();
        }
        String strE = this.c.e(str, q3Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Double) q3Var.a(null)).doubleValue();
        }
        try {
            return ((Double) q3Var.a(Double.valueOf(Double.parseDouble(strE)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) q3Var.a(null)).doubleValue();
        }
    }

    final int l(String str) {
        return p(str, r3.H, LogSeverity.ERROR_VALUE, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public final int m() {
        cb cbVarN = this.a.N();
        Boolean boolJ = cbVarN.a.L().J();
        if (cbVarN.o0() < 201500) {
            return (boolJ == null || boolJ.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int n(String str) {
        return p(str, r3.I, 25, 100);
    }

    public final int o(String str, q3 q3Var) {
        if (str == null) {
            return ((Integer) q3Var.a(null)).intValue();
        }
        String strE = this.c.e(str, q3Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Integer) q3Var.a(null)).intValue();
        }
        try {
            return ((Integer) q3Var.a(Integer.valueOf(Integer.parseInt(strE)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) q3Var.a(null)).intValue();
        }
    }

    public final int p(String str, q3 q3Var, int i, int i2) {
        return Math.max(Math.min(o(str, q3Var), i2), i);
    }

    public final long q() {
        this.a.d();
        return 64000L;
    }

    public final long r(String str, q3 q3Var) {
        if (str == null) {
            return ((Long) q3Var.a(null)).longValue();
        }
        String strE = this.c.e(str, q3Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Long) q3Var.a(null)).longValue();
        }
        try {
            return ((Long) q3Var.a(Long.valueOf(Long.parseLong(strE)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) q3Var.a(null)).longValue();
        }
    }

    final Bundle s() {
        try {
            if (this.a.f().getPackageManager() == null) {
                this.a.b().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = com.google.android.gms.common.l.c.a(this.a.f()).c(this.a.f().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            this.a.b().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            this.a.b().r().b("Failed to load metadata: Package name not found", e2);
            return null;
        }
    }

    final Boolean t(String str) {
        com.google.android.gms.common.internal.r.g(str);
        Bundle bundleS = s();
        if (bundleS == null) {
            this.a.b().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleS.containsKey(str)) {
            return Boolean.valueOf(bundleS.getBoolean(str));
        }
        return null;
    }

    public final String u() {
        return j("debug.firebase.analytics.app", "");
    }

    public final String v() {
        return j("debug.deferred.deeplink", "");
    }

    final String w() {
        this.a.d();
        return "FA";
    }

    public final String x(String str, q3 q3Var) {
        return str == null ? (String) q3Var.a(null) : (String) q3Var.a(this.c.e(str, q3Var.b()));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    final List y(String str) {
        Integer numValueOf;
        String[] stringArray;
        com.google.android.gms.common.internal.r.g("analytics.safelisted_events");
        Bundle bundleS = s();
        if (bundleS != null) {
            if (bundleS.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleS.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.a.f().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e2) {
                    this.a.b().r().b("Failed to load string array from metadata: resource not found", e2);
                }
            }
            return null;
        }
        this.a.b().r().a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.a.f().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    final void z(g gVar) {
        this.c = gVar;
    }
}
