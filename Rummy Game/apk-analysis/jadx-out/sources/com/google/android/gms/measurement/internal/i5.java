package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.google.android.gms.internal.measurement.af;
import com.google.android.gms.internal.measurement.xe;
import com.google.android.gms.internal.measurement.yd;
import com.google.android.gms.internal.measurement.ze;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzkm;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i5 extends ha implements g {
    private final Map d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f3915e;
    final Map f;
    final Map g;
    private final Map h;
    private final Map i;
    final u.b.e j;
    final xe k;
    private final Map l;
    private final Map m;
    private final Map n;

    i5(ua uaVar) {
        super(uaVar);
        this.d = new u.b.a();
        this.f3915e = new u.b.a();
        this.f = new u.b.a();
        this.g = new u.b.a();
        this.h = new u.b.a();
        this.l = new u.b.a();
        this.m = new u.b.a();
        this.n = new u.b.a();
        this.i = new u.b.a();
        this.j = new e5(this, 20);
        this.k = new f5(this);
    }

    private final com.google.android.gms.internal.measurement.z3 m(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.z3.D();
        }
        try {
            com.google.android.gms.internal.measurement.y3 y3VarB = com.google.android.gms.internal.measurement.z3.B();
            wa.C(y3VarB, bArr);
            com.google.android.gms.internal.measurement.z3 z3Var = (com.google.android.gms.internal.measurement.z3) y3VarB.n();
            this.a.b().v().c("Parsed config. version, gmp_app_id", z3Var.O() ? Long.valueOf(z3Var.z()) : null, z3Var.N() ? z3Var.E() : null);
            return z3Var;
        } catch (zzkm e2) {
            this.a.b().w().c("Unable to merge remote config. appId", f4.z(str), e2);
            return com.google.android.gms.internal.measurement.z3.D();
        } catch (RuntimeException e3) {
            this.a.b().w().c("Unable to merge remote config. appId", f4.z(str), e3);
            return com.google.android.gms.internal.measurement.z3.D();
        }
    }

    private final void n(String str, com.google.android.gms.internal.measurement.y3 y3Var) {
        HashSet hashSet = new HashSet();
        u.b.a aVar = new u.b.a();
        u.b.a aVar2 = new u.b.a();
        u.b.a aVar3 = new u.b.a();
        if (y3Var != null) {
            yd.b();
            if (this.a.z().B(null, r3.z0)) {
                Iterator it = y3Var.x().iterator();
                while (it.hasNext()) {
                    hashSet.add(((com.google.android.gms.internal.measurement.v3) it.next()).y());
                }
            }
            for (int i = 0; i < y3Var.q(); i++) {
                com.google.android.gms.internal.measurement.w3 w3Var = (com.google.android.gms.internal.measurement.w3) y3Var.r(i).l();
                if (w3Var.s().isEmpty()) {
                    this.a.b().w().a("EventConfig contained null event name");
                } else {
                    String strS = w3Var.s();
                    String strB = o6.b(w3Var.s());
                    if (!TextUtils.isEmpty(strB)) {
                        w3Var.r(strB);
                        y3Var.t(i, w3Var);
                    }
                    if (w3Var.v() && w3Var.t()) {
                        aVar.put(strS, Boolean.TRUE);
                    }
                    if (w3Var.x() && w3Var.u()) {
                        aVar2.put(w3Var.s(), Boolean.TRUE);
                    }
                    if (w3Var.y()) {
                        if (w3Var.q() < 2 || w3Var.q() > 65535) {
                            this.a.b().w().c("Invalid sampling rate. Event name, sample rate", w3Var.s(), Integer.valueOf(w3Var.q()));
                        } else {
                            aVar3.put(w3Var.s(), Integer.valueOf(w3Var.q()));
                        }
                    }
                }
            }
        }
        this.f3915e.put(str, hashSet);
        this.f.put(str, aVar);
        this.g.put(str, aVar2);
        this.i.put(str, aVar3);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x012e  */
    private final void o(String str) throws Throwable {
        SQLiteException e2;
        Cursor cursorQuery;
        j jVar;
        i();
        h();
        com.google.android.gms.common.internal.r.g(str);
        if (this.h.get(str) == null) {
            m mVarU = this.f3901b.U();
            com.google.android.gms.common.internal.r.g(str);
            mVarU.h();
            mVarU.i();
            Cursor cursor = null;
            try {
                cursorQuery = mVarU.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = mVarU.a.z().B(null, r3.K0) ? cursorQuery.getString(2) : null;
                            if (cursorQuery.moveToNext()) {
                                mVarU.a.b().r().b("Got multiple records for app config, expected one. appId", f4.z(str));
                            }
                            if (blob == null) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                jVar = null;
                            } else {
                                jVar = new j(blob, string, string2);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            }
                        } else {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            jVar = null;
                        }
                    } catch (SQLiteException e3) {
                        e2 = e3;
                        mVarU.a.b().r().c("Error querying remote config. appId", f4.z(str), e2);
                        if (cursorQuery != null) {
                        }
                        jVar = null;
                        if (jVar == null) {
                            com.google.android.gms.internal.measurement.y3 y3Var = (com.google.android.gms.internal.measurement.y3) m(str, jVar.a).l();
                            n(str, y3Var);
                            this.d.put(str, q((com.google.android.gms.internal.measurement.z3) y3Var.n()));
                            this.h.put(str, (com.google.android.gms.internal.measurement.z3) y3Var.n());
                            p(str, (com.google.android.gms.internal.measurement.z3) y3Var.n());
                            this.l.put(str, y3Var.u());
                            this.m.put(str, jVar.f3921b);
                            this.n.put(str, jVar.c);
                            return;
                        }
                        this.d.put(str, null);
                        this.f.put(str, null);
                        this.f3915e.put(str, null);
                        this.g.put(str, null);
                        this.h.put(str, null);
                        this.l.put(str, null);
                        this.m.put(str, null);
                        this.n.put(str, null);
                        this.i.put(str, null);
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e4) {
                e2 = e4;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (jVar == null) {
                com.google.android.gms.internal.measurement.y3 y3Var2 = (com.google.android.gms.internal.measurement.y3) m(str, jVar.a).l();
                n(str, y3Var2);
                this.d.put(str, q((com.google.android.gms.internal.measurement.z3) y3Var2.n()));
                this.h.put(str, (com.google.android.gms.internal.measurement.z3) y3Var2.n());
                p(str, (com.google.android.gms.internal.measurement.z3) y3Var2.n());
                this.l.put(str, y3Var2.u());
                this.m.put(str, jVar.f3921b);
                this.n.put(str, jVar.c);
                return;
            }
            this.d.put(str, null);
            this.f.put(str, null);
            this.f3915e.put(str, null);
            this.g.put(str, null);
            this.h.put(str, null);
            this.l.put(str, null);
            this.m.put(str, null);
            this.n.put(str, null);
            this.i.put(str, null);
        }
    }

    private final void p(final String str, com.google.android.gms.internal.measurement.z3 z3Var) {
        if (z3Var.x() == 0) {
            this.j.e(str);
            return;
        }
        this.a.b().v().b("EES programs found", Integer.valueOf(z3Var.x()));
        com.google.android.gms.internal.measurement.o5 o5Var = (com.google.android.gms.internal.measurement.o5) z3Var.I().get(0);
        try {
            com.google.android.gms.internal.measurement.b1 b1Var = new com.google.android.gms.internal.measurement.b1();
            b1Var.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.b5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.ob("internal.remoteConfig", new h5(this.a, str));
                }
            });
            b1Var.d("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.c5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final i5 i5Var = this.a;
                    final String str2 = str;
                    return new af("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.a5
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            i5 i5Var2 = i5Var;
                            String str3 = str2;
                            g6 g6VarR = i5Var2.f3901b.U().R(str3);
                            HashMap map = new HashMap();
                            map.put("platform", PaymentConstants.SubCategory.LifeCycle.ANDROID);
                            map.put("package_name", str3);
                            i5Var2.a.z().q();
                            map.put("gmp_version", 64000L);
                            if (g6VarR != null) {
                                String strH0 = g6VarR.h0();
                                if (strH0 != null) {
                                    map.put(Constants.EXTRA_KEY_APP_VERSION, strH0);
                                }
                                map.put("app_version_int", Long.valueOf(g6VarR.M()));
                                map.put("dynamite_version", Long.valueOf(g6VarR.V()));
                            }
                            return map;
                        }
                    });
                }
            });
            b1Var.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.d5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new ze(this.a.k);
                }
            });
            b1Var.c(o5Var);
            this.j.d(str, b1Var);
            this.a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(o5Var.x().x()));
            Iterator it = o5Var.x().A().iterator();
            while (it.hasNext()) {
                this.a.b().v().b("EES program activity", ((com.google.android.gms.internal.measurement.m5) it.next()).y());
            }
        } catch (zzd unused) {
            this.a.b().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(com.google.android.gms.internal.measurement.z3 z3Var) {
        u.b.a aVar = new u.b.a();
        if (z3Var != null) {
            for (com.google.android.gms.internal.measurement.d4 d4Var : z3Var.J()) {
                aVar.put(d4Var.y(), d4Var.z());
            }
        }
        return aVar;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.b1 s(i5 i5Var, String str) throws Throwable {
        i5Var.i();
        com.google.android.gms.common.internal.r.g(str);
        if (!i5Var.C(str)) {
            return null;
        }
        if (!i5Var.h.containsKey(str) || i5Var.h.get(str) == null) {
            i5Var.o(str);
        } else {
            i5Var.p(str, (com.google.android.gms.internal.measurement.z3) i5Var.h.get(str));
        }
        return (com.google.android.gms.internal.measurement.b1) i5Var.j.h().get(str);
    }

    final void A(String str) {
        h();
        this.h.remove(str);
    }

    final boolean B(String str) {
        h();
        com.google.android.gms.internal.measurement.z3 z3VarT = t(str);
        if (z3VarT == null) {
            return false;
        }
        return z3VarT.M();
    }

    public final boolean C(String str) {
        com.google.android.gms.internal.measurement.z3 z3Var;
        return (TextUtils.isEmpty(str) || (z3Var = (com.google.android.gms.internal.measurement.z3) this.h.get(str)) == null || z3Var.x() == 0) ? false : true;
    }

    final boolean D(String str) {
        return BuildConfig.DISABLE_CONSOLE.equals(e(str, "measurement.upload.blacklist_internal"));
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean F(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if (D(str) && cb.W(str2)) {
            return true;
        }
        if (G(str) && cb.X(str2)) {
            return true;
        }
        Map map = (Map) this.f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean G(String str) {
        return BuildConfig.DISABLE_CONSOLE.equals(e(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean H(String str, byte[] bArr, String str2, String str3) throws Throwable {
        i();
        h();
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.internal.measurement.y3 y3Var = (com.google.android.gms.internal.measurement.y3) m(str, bArr).l();
        if (y3Var == null) {
            return false;
        }
        n(str, y3Var);
        p(str, (com.google.android.gms.internal.measurement.z3) y3Var.n());
        this.h.put(str, (com.google.android.gms.internal.measurement.z3) y3Var.n());
        this.l.put(str, y3Var.u());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.d.put(str, q((com.google.android.gms.internal.measurement.z3) y3Var.n()));
        this.f3901b.U().n(str, new ArrayList(y3Var.v()));
        try {
            y3Var.s();
            bArr = ((com.google.android.gms.internal.measurement.z3) y3Var.n()).j();
        } catch (RuntimeException e2) {
            this.a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", f4.z(str), e2);
        }
        m mVarU = this.f3901b.U();
        com.google.android.gms.common.internal.r.g(str);
        mVarU.h();
        mVarU.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (mVarU.a.z().B(null, r3.K0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (mVarU.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                mVarU.a.b().r().b("Failed to update remote config (got 0). appId", f4.z(str));
            }
        } catch (SQLiteException e3) {
            mVarU.a.b().r().c("Error storing remote config. appId", f4.z(str), e3);
        }
        this.h.put(str, (com.google.android.gms.internal.measurement.z3) y3Var.n());
        return true;
    }

    final boolean I(String str) throws Throwable {
        h();
        o(str);
        return this.f3915e.get(str) != null && ((Set) this.f3915e.get(str)).contains("app_instance_id");
    }

    final boolean J(String str) throws Throwable {
        h();
        o(str);
        return this.f3915e.get(str) != null && (((Set) this.f3915e.get(str)).contains("device_model") || ((Set) this.f3915e.get(str)).contains("device_info"));
    }

    final boolean K(String str) throws Throwable {
        h();
        o(str);
        return this.f3915e.get(str) != null && ((Set) this.f3915e.get(str)).contains("enhanced_user_id");
    }

    final boolean L(String str) throws Throwable {
        h();
        o(str);
        return this.f3915e.get(str) != null && ((Set) this.f3915e.get(str)).contains("google_signals");
    }

    final boolean M(String str) throws Throwable {
        h();
        o(str);
        return this.f3915e.get(str) != null && (((Set) this.f3915e.get(str)).contains("os_version") || ((Set) this.f3915e.get(str)).contains("device_info"));
    }

    final boolean N(String str) throws Throwable {
        h();
        o(str);
        return this.f3915e.get(str) != null && ((Set) this.f3915e.get(str)).contains("user_id");
    }

    @Override // com.google.android.gms.measurement.internal.g
    public final String e(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.ha
    protected final boolean l() {
        return false;
    }

    final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final com.google.android.gms.internal.measurement.z3 t(String str) {
        i();
        h();
        com.google.android.gms.common.internal.r.g(str);
        o(str);
        return (com.google.android.gms.internal.measurement.z3) this.h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.m.get(str);
    }

    final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.l.get(str);
    }

    final Set y(String str) throws Throwable {
        h();
        o(str);
        return (Set) this.f3915e.get(str);
    }

    protected final void z(String str) {
        h();
        this.m.put(str, null);
    }
}
