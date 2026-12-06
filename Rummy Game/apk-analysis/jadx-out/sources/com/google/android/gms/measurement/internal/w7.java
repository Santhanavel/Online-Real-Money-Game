package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.google.android.gms.internal.measurement.cd;
import com.google.android.gms.internal.measurement.ee;
import com.google.android.gms.internal.measurement.he;
import com.google.android.gms.internal.measurement.qc;
import com.google.android.gms.internal.measurement.tc;
import com.xiaomi.mipush.sdk.Constants;
import io.sentry.protocol.App;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w7 extends e4 {
    protected v7 c;
    private r6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f4036e;
    private boolean f;
    private final AtomicReference g;
    private final Object h;
    private i i;
    private int j;
    private final AtomicLong k;
    private long l;
    private int m;
    final jb n;
    protected boolean o;
    private final bb p;

    protected w7(q5 q5Var) {
        super(q5Var);
        this.f4036e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new k7(this);
        this.g = new AtomicReference();
        this.i = new i(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.n = new jb(q5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void q(Bundle bundle, long j) {
        if (TextUtils.isEmpty(this.a.B().t())) {
            G(bundle, 0, j);
        } else {
            this.a.b().x().a("Using developer consent only; google app id found");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(Boolean bool, boolean z) {
        h();
        i();
        this.a.b().q().b("Setting app measurement enabled (FE)", bool);
        this.a.F().s(bool);
        if (z) {
            u4 u4VarF = this.a.F();
            q5 q5Var = u4VarF.a;
            u4VarF.h();
            SharedPreferences.Editor editorEdit = u4VarF.o().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.a.p() || !(bool == null || bool.booleanValue())) {
            S();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S() {
        h();
        String strA = this.a.F().m.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                O(App.TYPE, "_npa", null, this.a.c().a());
            } else {
                O(App.TYPE, "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), this.a.c().a());
            }
        }
        if (!this.a.o() || !this.o) {
            this.a.b().q().a("Updating Scion state (FE)");
            this.a.L().w();
            return;
        }
        this.a.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
        i0();
        cd.b();
        if (this.a.z().B(null, r3.f0)) {
            this.a.M().d.a();
        }
        this.a.a().z(new z6(this));
    }

    static /* bridge */ /* synthetic */ void e0(w7 w7Var, i iVar, i iVar2) {
        boolean z;
        zzah[] zzahVarArr = {zzah.ANALYTICS_STORAGE, zzah.AD_STORAGE};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            zzah zzahVar = zzahVarArr[i];
            if (!iVar2.i(zzahVar) && iVar.i(zzahVar)) {
                z = true;
                break;
            }
            i++;
        }
        boolean zL = iVar.l(iVar2, zzah.ANALYTICS_STORAGE, zzah.AD_STORAGE);
        if (z || zL) {
            w7Var.a.B().v();
        }
    }

    static /* synthetic */ void f0(w7 w7Var, i iVar, int i, long j, boolean z, boolean z2) {
        w7Var.h();
        w7Var.i();
        if (j <= w7Var.l && i.j(w7Var.m, i)) {
            w7Var.a.b().u().b("Dropped out-of-date consent setting, proposed settings", iVar);
            return;
        }
        u4 u4VarF = w7Var.a.F();
        q5 q5Var = u4VarF.a;
        u4VarF.h();
        if (!u4VarF.w(i)) {
            w7Var.a.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor editorEdit = u4VarF.o().edit();
        editorEdit.putString("consent_settings", iVar.h());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        w7Var.l = j;
        w7Var.m = i;
        w7Var.a.L().t(z);
        if (z2) {
            w7Var.a.L().S(new AtomicReference());
        }
    }

    final void A(long j, boolean z) {
        h();
        i();
        this.a.b().q().a("Resetting analytics data (FE)");
        ca caVarM = this.a.M();
        caVarM.h();
        ba baVar = caVarM.d;
        caVarM.f3865e.a();
        he.b();
        if (this.a.z().B(null, r3.G0)) {
            this.a.B().v();
        }
        boolean zO = this.a.o();
        u4 u4VarF = this.a.F();
        u4VarF.f4014e.b(j);
        if (!TextUtils.isEmpty(u4VarF.a.F().f4015t.a())) {
            u4VarF.f4015t.b(null);
        }
        cd.b();
        if (u4VarF.a.z().B(null, r3.f0)) {
            u4VarF.o.b(0L);
        }
        if (!u4VarF.a.z().E()) {
            u4VarF.t(!zO);
        }
        u4VarF.f4016u.b(null);
        u4VarF.v.b(0L);
        u4VarF.w.b(null);
        if (z) {
            this.a.L().q();
        }
        cd.b();
        if (this.a.z().B(null, r3.f0)) {
            this.a.M().d.a();
        }
        this.o = !zO;
    }

    protected final void B(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.a.a().z(new b7(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    final void C(String str, String str2, long j, Object obj) {
        this.a.a().z(new c7(this, str, str2, obj, j));
    }

    final void D(String str) {
        this.g.set(str);
    }

    public final void E(Bundle bundle) {
        F(bundle, this.a.c().a());
    }

    public final void F(Bundle bundle, long j) {
        com.google.android.gms.common.internal.r.k(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(Constants.APP_ID))) {
            this.a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(Constants.APP_ID);
        com.google.android.gms.common.internal.r.k(bundle2);
        n6.a(bundle2, Constants.APP_ID, String.class, null);
        n6.a(bundle2, "origin", String.class, null);
        n6.a(bundle2, "name", String.class, null);
        n6.a(bundle2, "value", Object.class, null);
        n6.a(bundle2, "trigger_event_name", String.class, null);
        n6.a(bundle2, "trigger_timeout", Long.class, 0L);
        n6.a(bundle2, "timed_out_event_name", String.class, null);
        n6.a(bundle2, "timed_out_event_params", Bundle.class, null);
        n6.a(bundle2, "triggered_event_name", String.class, null);
        n6.a(bundle2, "triggered_event_params", Bundle.class, null);
        n6.a(bundle2, "time_to_live", Long.class, 0L);
        n6.a(bundle2, "expired_event_name", String.class, null);
        n6.a(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.r.g(bundle2.getString("name"));
        com.google.android.gms.common.internal.r.g(bundle2.getString("origin"));
        com.google.android.gms.common.internal.r.k(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.a.N().n0(string) != 0) {
            this.a.b().r().b("Invalid conditional user property name", this.a.D().f(string));
            return;
        }
        if (this.a.N().j0(string, obj) != 0) {
            this.a.b().r().c("Invalid conditional user property value", this.a.D().f(string), obj);
            return;
        }
        Object objP = this.a.N().p(string, obj);
        if (objP == null) {
            this.a.b().r().c("Unable to normalize conditional user property value", this.a.D().f(string), obj);
            return;
        }
        n6.b(bundle2, objP);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.a.z();
            if (j2 > 15552000000L || j2 < 1) {
                this.a.b().r().c("Invalid conditional user property timeout", this.a.D().f(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong("time_to_live");
        this.a.z();
        if (j3 > 15552000000L || j3 < 1) {
            this.a.b().r().c("Invalid conditional user property time to live", this.a.D().f(string), Long.valueOf(j3));
        } else {
            this.a.a().z(new e7(this, bundle2));
        }
    }

    public final void G(Bundle bundle, int i, long j) {
        i();
        String strG = i.g(bundle);
        if (strG != null) {
            this.a.b().x().b("Ignoring invalid consent setting", strG);
            this.a.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        H(i.a(bundle), i, j);
    }

    public final void H(i iVar, int i, long j) {
        i iVar2;
        boolean z;
        boolean z2;
        boolean z3;
        i iVarD = iVar;
        i();
        if (i != -10 && iVar.e() == null && iVar.f() == null) {
            this.a.b().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            iVar2 = this.i;
            z = true;
            z2 = false;
            if (i.j(i, this.j)) {
                boolean zK = iVarD.k(this.i);
                if (iVarD.i(zzah.ANALYTICS_STORAGE) && !this.i.i(zzah.ANALYTICS_STORAGE)) {
                    z2 = true;
                }
                iVarD = iVarD.d(this.i);
                this.i = iVarD;
                this.j = i;
                z3 = z2;
                z2 = zK;
            } else {
                z = false;
                z3 = false;
            }
        }
        if (!z) {
            this.a.b().u().b("Ignoring lower-priority consent settings, proposed settings", iVarD);
            return;
        }
        long andIncrement = this.k.getAndIncrement();
        if (z2) {
            this.g.set(null);
            this.a.a().A(new q7(this, iVarD, j, i, andIncrement, z3, iVar2));
            return;
        }
        r7 r7Var = new r7(this, iVarD, i, andIncrement, z3, iVar2);
        if (i == 30 || i == -10) {
            this.a.a().A(r7Var);
        } else {
            this.a.a().z(r7Var);
        }
    }

    public final void I(final Bundle bundle, final long j) {
        tc.b();
        if (this.a.z().B(null, r3.j0)) {
            this.a.a().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.v6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q(bundle, j);
                }
            });
        } else {
            q(bundle, j);
        }
    }

    public final void J(r6 r6Var) {
        r6 r6Var2;
        h();
        i();
        if (r6Var != null && r6Var != (r6Var2 = this.d)) {
            com.google.android.gms.common.internal.r.o(r6Var2 == null, "EventInterceptor already set.");
        }
        this.d = r6Var;
    }

    public final void K(Boolean bool) {
        i();
        this.a.a().z(new p7(this, bool));
    }

    final void L(i iVar) {
        h();
        boolean z = (iVar.i(zzah.ANALYTICS_STORAGE) && iVar.i(zzah.AD_STORAGE)) || this.a.L().A();
        if (z != this.a.p()) {
            this.a.l(z);
            u4 u4VarF = this.a.F();
            q5 q5Var = u4VarF.a;
            u4VarF.h();
            Boolean boolValueOf = u4VarF.o().contains("measurement_enabled_from_api") ? Boolean.valueOf(u4VarF.o().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                R(Boolean.valueOf(z), false);
            }
        }
    }

    public final void M(String str, String str2, Object obj, boolean z) {
        N(ReactScrollViewHelper.AUTO, "_ldl", obj, true, this.a.c().a());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public final void N(String str, String str2, Object obj, boolean z, long j) {
        int iN0;
        String str3 = str == null ? App.TYPE : str;
        if (z) {
            iN0 = this.a.N().n0(str2);
        } else {
            cb cbVarN = this.a.N();
            if (!cbVarN.R("user property", str2)) {
                iN0 = 6;
            } else if (cbVarN.N("user property", q6.a, null, str2)) {
                cbVarN.a.z();
                if (cbVarN.M("user property", 24, str2)) {
                    iN0 = 0;
                } else {
                    iN0 = 6;
                }
            } else {
                iN0 = 15;
            }
        }
        if (iN0 != 0) {
            cb cbVarN2 = this.a.N();
            this.a.z();
            this.a.N().B(this.p, null, iN0, "_ev", cbVarN2.r(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                C(str3, str2, j, null);
                return;
            }
            int iJ0 = this.a.N().j0(str2, obj);
            if (iJ0 != 0) {
                cb cbVarN3 = this.a.N();
                this.a.z();
                this.a.N().B(this.p, null, iJ0, "_ev", cbVarN3.r(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
            } else {
                Object objP = this.a.N().p(str2, obj);
                if (objP != null) {
                    C(str3, str2, j, objP);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    final void O(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        Object obj3;
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        h();
        i();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    Long lValueOf = Long.valueOf(true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L);
                    this.a.F().m.b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj3 = lValueOf;
                } else if (obj == null) {
                    this.a.F().m.b("unset");
                    obj3 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                this.a.F().m.b("unset");
                obj3 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            obj2 = obj3;
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!this.a.o()) {
            this.a.b().v().a("User property not set since app measurement is disabled");
        } else if (this.a.r()) {
            this.a.L().y(new xa(str3, j, obj2, str));
        }
    }

    public final void P(s6 s6Var) {
        i();
        com.google.android.gms.common.internal.r.k(s6Var);
        if (this.f4036e.remove(s6Var)) {
            return;
        }
        this.a.b().w().a("OnEventListener had not been registered");
    }

    public final int T(String str) {
        com.google.android.gms.common.internal.r.g(str);
        this.a.z();
        return 25;
    }

    public final Boolean U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.a.a().r(atomicReference, 15000L, "boolean test flag value", new i7(this, atomicReference));
    }

    public final Double V() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.a.a().r(atomicReference, 15000L, "double test flag value", new o7(this, atomicReference));
    }

    public final Integer W() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.a.a().r(atomicReference, 15000L, "int test flag value", new n7(this, atomicReference));
    }

    public final Long X() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.a.a().r(atomicReference, 15000L, "long test flag value", new m7(this, atomicReference));
    }

    public final String Y() {
        return (String) this.g.get();
    }

    public final String Z() {
        d8 d8VarS = this.a.K().s();
        if (d8VarS != null) {
            return d8VarS.f3871b;
        }
        return null;
    }

    public final String a0() {
        d8 d8VarS = this.a.K().s();
        if (d8VarS != null) {
            return d8VarS.a;
        }
        return null;
    }

    public final String b0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.a.a().r(atomicReference, 15000L, "String test flag value", new l7(this, atomicReference));
    }

    public final ArrayList c0(String str, String str2) {
        if (this.a.a().C()) {
            this.a.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.a.d();
        if (c.a()) {
            this.a.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.a().r(atomicReference, 5000L, "get conditional user properties", new h7(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return cb.v(list);
        }
        this.a.b().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map d0(String str, String str2, boolean z) {
        if (this.a.a().C()) {
            this.a.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        this.a.d();
        if (c.a()) {
            this.a.b().r().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.a().r(atomicReference, 5000L, "get user properties", new j7(this, atomicReference, null, str, str2, z));
        List<xa> list = (List) atomicReference.get();
        if (list == null) {
            this.a.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        u.b.a aVar = new u.b.a(list.size());
        for (xa xaVar : list) {
            Object objG = xaVar.G();
            if (objG != null) {
                aVar.put(xaVar.f4042b, objG);
            }
        }
        return aVar;
    }

    public final void i0() {
        h();
        i();
        if (this.a.r()) {
            if (this.a.z().B(null, r3.Z)) {
                h hVarZ = this.a.z();
                hVarZ.a.d();
                Boolean boolT = hVarZ.t("google_analytics_deferred_deep_link_enabled");
                if (boolT != null && boolT.booleanValue()) {
                    this.a.b().q().a("Deferred Deep Link feature enabled.");
                    this.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.y6
                        @Override // java.lang.Runnable
                        public final void run() {
                            w7 w7Var = this.a;
                            w7Var.h();
                            if (w7Var.a.F().r.b()) {
                                w7Var.a.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = w7Var.a.F().s.a();
                            w7Var.a.F().s.b(1 + jA);
                            w7Var.a.z();
                            if (jA < 5) {
                                w7Var.a.j();
                            } else {
                                w7Var.a.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                w7Var.a.F().r.a(true);
                            }
                        }
                    });
                }
            }
            this.a.L().O();
            this.o = false;
            u4 u4VarF = this.a.F();
            u4VarF.h();
            String string = u4VarF.o().getString("previous_os_version", null);
            u4VarF.a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = u4VarF.o().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.a.A().k();
            if (string.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            v(ReactScrollViewHelper.AUTO, "_ou", bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.e4
    protected final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long jA = this.a.c().a();
        com.google.android.gms.common.internal.r.g(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.a.a().z(new f7(this, bundle2));
    }

    public final void p() {
        if (!(this.a.f().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) this.a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    final /* synthetic */ void r(Bundle bundle) {
        if (bundle == null) {
            this.a.F().w.b(new Bundle());
            return;
        }
        Bundle bundleA = this.a.F().w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.a.N().U(obj)) {
                    this.a.N().B(this.p, null, 27, null, null, 0);
                }
                this.a.b().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (cb.W(str)) {
                this.a.b().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                cb cbVarN = this.a.N();
                this.a.z();
                if (cbVarN.P("param", str, 100, obj)) {
                    this.a.N().C(bundleA, str, obj);
                }
            }
        }
        this.a.N();
        int iM = this.a.z().m();
        if (bundleA.size() > iM) {
            int i = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i++;
                if (i > iM) {
                    bundleA.remove(str2);
                }
            }
            this.a.N().B(this.p, null, 26, null, null, 0);
            this.a.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.a.F().w.b(bundleA);
        this.a.L().v(bundleA);
    }

    public final void s(String str, String str2, Bundle bundle) {
        t(str, str2, bundle, true, true, this.a.c().a());
    }

    public final void t(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String str3 = str == null ? App.TYPE : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            this.a.K().F(bundle2, j);
        } else {
            B(str3, str2, j, bundle2, z2, !z2 || this.d == null || cb.W(str2), z, null);
        }
    }

    public final void u(String str, String str2, Bundle bundle, String str3) {
        q5.t();
        throw null;
    }

    final void v(String str, String str2, Bundle bundle) {
        h();
        w(str, str2, this.a.c().a(), bundle);
    }

    final void w(String str, String str2, long j, Bundle bundle) {
        h();
        x(str, str2, j, bundle, true, this.d == null || cb.W(str2), true, null);
    }

    protected final void x(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z4;
        Bundle[] bundleArr;
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.k(bundle);
        h();
        i();
        if (!this.a.o()) {
            this.a.b().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List listU = this.a.B().u();
        if (listU != null && !listU.contains(str2)) {
            this.a.b().q().c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                try {
                    (!this.a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.a.f().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.a.f());
                } catch (Exception e2) {
                    this.a.b().w().b("Failed to invoke Tag Manager's initialize() method", e2);
                }
            } catch (ClassNotFoundException unused) {
                this.a.b().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.a.d();
            O(ReactScrollViewHelper.AUTO, "_lgclid", bundle.getString("gclid"), this.a.c().a());
        }
        this.a.d();
        if (z && cb.a0(str2)) {
            this.a.N().z(bundle, this.a.F().w.a());
        }
        if (!z3) {
            this.a.d();
            if (!"_iap".equals(str2)) {
                cb cbVarN = this.a.N();
                int i = 2;
                if (cbVarN.R("event", str2)) {
                    if (cbVarN.N("event", o6.a, o6.f3959b, str2)) {
                        cbVarN.a.z();
                        if (cbVarN.M("event", 40, str2)) {
                            i = 0;
                        }
                    } else {
                        i = 13;
                    }
                }
                if (i != 0) {
                    this.a.b().s().b("Invalid public event name. Event will not be logged (FE)", this.a.D().d(str2));
                    cb cbVarN2 = this.a.N();
                    this.a.z();
                    this.a.N().B(this.p, null, i, "_ev", cbVarN2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        ee.b();
        if (this.a.z().B(null, r3.r0)) {
            this.a.d();
            d8 d8VarT = this.a.K().t(false);
            if (d8VarT != null && !bundle.containsKey("_sc")) {
                d8VarT.d = true;
            }
            cb.y(d8VarT, bundle, z && !z3);
        } else {
            this.a.d();
            d8 d8VarT2 = this.a.K().t(false);
            if (d8VarT2 != null && !bundle.containsKey("_sc")) {
                d8VarT2.d = true;
            }
            cb.y(d8VarT2, bundle, z && !z3);
        }
        boolean zEquals = "am".equals(str);
        boolean zW = cb.W(str2);
        if (!z || this.d == null || zW) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                this.a.b().q().c("Passing event to registered event handler (FE)", this.a.D().d(str2), this.a.D().b(bundle));
                com.google.android.gms.common.internal.r.k(this.d);
                this.d.a(str, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        if (this.a.r()) {
            int iK0 = this.a.N().k0(str2);
            if (iK0 != 0) {
                this.a.b().s().b("Invalid event name. Event will not be logged (FE)", this.a.D().d(str2));
                cb cbVarN3 = this.a.N();
                this.a.z();
                this.a.N().B(this.p, str3, iK0, "_ev", cbVarN3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleV0 = this.a.N().v0(str3, str2, bundle, com.google.android.gms.common.util.g.c("_o", "_sn", "_sc", "_si"), z3);
            com.google.android.gms.common.internal.r.k(bundleV0);
            this.a.d();
            if (this.a.K().t(false) != null && "_ae".equals(str2)) {
                aa aaVar = this.a.M().f3865e;
                long jC = aaVar.d.a.c().c();
                long j2 = jC - aaVar.f3846b;
                aaVar.f3846b = jC;
                if (j2 > 0) {
                    this.a.N().w(bundleV0, j2);
                }
            }
            qc.b();
            if (this.a.z().B(null, r3.e0)) {
                if (!ReactScrollViewHelper.AUTO.equals(str) && "_ssr".equals(str2)) {
                    cb cbVarN4 = this.a.N();
                    String string = bundleV0.getString("_ffr");
                    if (com.google.android.gms.common.util.o.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (ab.a(string, cbVarN4.a.F().f4015t.a())) {
                        cbVarN4.a.b().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    cbVarN4.a.F().f4015t.b(string);
                } else if ("_ae".equals(str2)) {
                    String strA = this.a.N().a.F().f4015t.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleV0.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleV0);
            if (this.a.F().o.a() > 0 && this.a.F().v(j) && this.a.F().q.b()) {
                this.a.b().v().a("Current session is expired, remove the session number, ID, and engagement time");
                O(ReactScrollViewHelper.AUTO, "_sid", null, this.a.c().a());
                O(ReactScrollViewHelper.AUTO, "_sno", null, this.a.c().a());
                O(ReactScrollViewHelper.AUTO, "_se", null, this.a.c().a());
            }
            if (bundleV0.getLong("extend_session", 0L) == 1) {
                this.a.b().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                this.a.M().d.b(j, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleV0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str4 = (String) arrayList2.get(i2);
                if (str4 != null) {
                    this.a.N();
                    Object obj = bundleV0.get(str4);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleV0.putParcelableArray(str4, bundleArr);
                    }
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                Bundle bundleU0 = (Bundle) arrayList.get(i3);
                String str5 = i3 != 0 ? "_ep" : str2;
                bundleU0.putString("_o", str);
                if (z2) {
                    bundleU0 = this.a.N().u0(bundleU0);
                }
                Bundle bundle2 = bundleU0;
                this.a.L().o(new w(str5, new u(bundle2), str, j), str3);
                if (!z4) {
                    Iterator it = this.f4036e.iterator();
                    while (it.hasNext()) {
                        ((s6) it.next()).a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
            }
            this.a.d();
            if (this.a.K().t(false) == null || !"_ae".equals(str2)) {
                return;
            }
            this.a.M().f3865e.d(true, true, this.a.c().c());
        }
    }

    public final void y(s6 s6Var) {
        i();
        com.google.android.gms.common.internal.r.k(s6Var);
        if (this.f4036e.add(s6Var)) {
            return;
        }
        this.a.b().w().a("OnEventListener already registered");
    }

    public final void z(long j) {
        this.g.set(null);
        this.a.a().z(new d7(this, j));
    }
}
