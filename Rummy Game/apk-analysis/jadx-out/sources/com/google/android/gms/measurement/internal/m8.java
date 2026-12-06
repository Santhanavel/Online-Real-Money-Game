package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import io.sentry.protocol.App;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m8 extends e4 {
    private volatile d8 c;
    private volatile d8 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected d8 f3946e;
    private final Map f;
    private Activity g;
    private volatile boolean h;
    private volatile d8 i;
    private d8 j;
    private boolean k;
    private final Object l;
    private String m;

    public m8(q5 q5Var) {
        super(q5Var);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    private final d8 H(Activity activity) {
        com.google.android.gms.common.internal.r.k(activity);
        d8 d8Var = (d8) this.f.get(activity);
        if (d8Var == null) {
            d8 d8Var2 = new d8(null, u(activity.getClass(), "Activity"), this.a.N().r0());
            this.f.put(activity, d8Var2);
            d8Var = d8Var2;
        }
        return this.i != null ? this.i : d8Var;
    }

    private final void o(Activity activity, d8 d8Var, boolean z) {
        d8 d8Var2;
        d8 d8Var3 = this.c == null ? this.d : this.c;
        if (d8Var.f3871b == null) {
            d8Var2 = new d8(d8Var.a, activity != null ? u(activity.getClass(), "Activity") : null, d8Var.c, d8Var.f3872e, d8Var.f);
        } else {
            d8Var2 = d8Var;
        }
        this.d = this.c;
        this.c = d8Var2;
        this.a.a().z(new g8(this, d8Var2, d8Var3, this.a.c().c(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(d8 d8Var, d8 d8Var2, long j, boolean z, Bundle bundle) {
        long j2;
        h();
        boolean z2 = false;
        boolean z3 = (d8Var2 != null && d8Var2.c == d8Var.c && e8.a(d8Var2.f3871b, d8Var.f3871b) && e8.a(d8Var2.a, d8Var.a)) ? false : true;
        if (z && this.f3946e != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            cb.y(d8Var, bundle2, true);
            if (d8Var2 != null) {
                String str = d8Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = d8Var2.f3871b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", d8Var2.c);
            }
            if (z2) {
                aa aaVar = this.a.M().f3865e;
                long j3 = j - aaVar.f3846b;
                aaVar.f3846b = j;
                if (j3 > 0) {
                    this.a.N().w(bundle2, j3);
                }
            }
            if (!this.a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != d8Var.f3872e ? ReactScrollViewHelper.AUTO : App.TYPE;
            long jA = this.a.c().a();
            if (d8Var.f3872e) {
                long j4 = d8Var.f;
                if (j4 != 0) {
                    j2 = j4;
                }
                this.a.I().w(str3, "_vs", j2, bundle2);
            }
            j2 = jA;
            this.a.I().w(str3, "_vs", j2, bundle2);
        }
        if (z2) {
            q(this.f3946e, true, j);
        }
        this.f3946e = d8Var;
        if (d8Var.f3872e) {
            this.j = d8Var;
        }
        this.a.L().u(d8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(d8 d8Var, boolean z, long j) {
        this.a.y().n(this.a.c().c());
        if (!this.a.M().f3865e.d(d8Var != null && d8Var.d, z, j) || d8Var == null) {
            return;
        }
        d8Var.d = false;
    }

    static /* bridge */ /* synthetic */ void x(m8 m8Var, Bundle bundle, d8 d8Var, d8 d8Var2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        m8Var.p(d8Var, d8Var2, j, true, m8Var.a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.l) {
            if (activity == this.g) {
                this.g = null;
            }
        }
        if (this.a.z().D()) {
            this.f.remove(activity);
        }
    }

    public final void B(Activity activity) {
        synchronized (this.l) {
            this.k = false;
            this.h = true;
        }
        long jC = this.a.c().c();
        if (!this.a.z().D()) {
            this.c = null;
            this.a.a().z(new j8(this, jC));
        } else {
            d8 d8VarH = H(activity);
            this.d = this.c;
            this.c = null;
            this.a.a().z(new k8(this, d8VarH, jC));
        }
    }

    public final void C(Activity activity) {
        synchronized (this.l) {
            this.k = true;
            if (activity != this.g) {
                synchronized (this.l) {
                    this.g = activity;
                    this.h = false;
                }
                if (this.a.z().D()) {
                    this.i = null;
                    this.a.a().z(new l8(this));
                }
            }
        }
        if (!this.a.z().D()) {
            this.c = this.i;
            this.a.a().z(new i8(this));
        } else {
            o(activity, H(activity), false);
            c2 c2VarY = this.a.y();
            c2VarY.a.a().z(new b1(c2VarY, c2VarY.a.c().c()));
        }
    }

    public final void D(Activity activity, Bundle bundle) {
        d8 d8Var;
        if (!this.a.z().D() || bundle == null || (d8Var = (d8) this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", d8Var.c);
        bundle2.putString("name", d8Var.a);
        bundle2.putString("referrer_name", d8Var.f3871b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r5.length() <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r6.length() <= 100) goto L39;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.m8.E(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r2 > 100) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r4 > 100) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.m8.F(android.os.Bundle, long):void");
    }

    public final void G(String str, d8 d8Var) {
        h();
        synchronized (this) {
            String str2 = this.m;
            if (str2 == null || str2.equals(str) || d8Var != null) {
                this.m = str;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.e4
    protected final boolean n() {
        return false;
    }

    public final d8 s() {
        return this.c;
    }

    public final d8 t(boolean z) {
        i();
        h();
        if (!z) {
            return this.f3946e;
        }
        d8 d8Var = this.f3946e;
        return d8Var != null ? d8Var : this.j;
    }

    final String u(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        this.a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.a.z();
        return str2.substring(0, 100);
    }

    public final void z(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new d8(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
