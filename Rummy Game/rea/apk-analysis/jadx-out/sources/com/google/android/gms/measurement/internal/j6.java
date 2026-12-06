package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzd;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j6 extends t3 {
    private final ua a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f3924b;
    private String c;

    public j6(ua uaVar, String str) {
        com.google.android.gms.common.internal.r.k(uaVar);
        this.a = uaVar;
        this.c = null;
    }

    private final void c1(hb hbVar, boolean z) {
        com.google.android.gms.common.internal.r.k(hbVar);
        com.google.android.gms.common.internal.r.g(hbVar.a);
        f1(hbVar.a, false);
        this.a.f0().L(hbVar.f3910b, hbVar.q);
    }

    private final void f1(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.a.b().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f3924b == null) {
                    this.f3924b = Boolean.valueOf("com.google.android.gms".equals(this.c) || com.google.android.gms.common.util.p.a(this.a.f(), Binder.getCallingUid()) || com.google.android.gms.common.h.a(this.a.f()).c(Binder.getCallingUid()));
                }
                if (this.f3924b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e2) {
                this.a.b().r().b("Measurement Service called with invalid calling package. appId", f4.z(str));
                throw e2;
            }
        }
        if (this.c == null && com.google.android.gms.common.g.uidHasPackageName(this.a.f(), Binder.getCallingUid(), str)) {
            this.c = str;
        }
        if (str.equals(this.c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void k(w wVar, hb hbVar) {
        this.a.e();
        this.a.i(wVar, hbVar);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List A(String str, String str2, String str3, boolean z) {
        f1(str, true);
        try {
            List<za> list = (List) this.a.a().s(new v5(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (za zaVar : list) {
                if (z || !cb.W(zaVar.c)) {
                    arrayList.add(new xa(zaVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e2) {
            this.a.b().r().c("Failed to get user properties as. appId", f4.z(str), e2);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void A0(hb hbVar) {
        c1(hbVar, false);
        Y0(new h6(this, hbVar));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List C0(String str, String str2, hb hbVar) {
        c1(hbVar, false);
        String str3 = hbVar.a;
        com.google.android.gms.common.internal.r.k(str3);
        try {
            return (List) this.a.a().s(new w5(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.a.b().r().b("Failed to get conditional user properties", e2);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void I(d dVar) {
        com.google.android.gms.common.internal.r.k(dVar);
        com.google.android.gms.common.internal.r.k(dVar.c);
        com.google.android.gms.common.internal.r.g(dVar.a);
        f1(dVar.a, true);
        Y0(new t5(this, new d(dVar)));
    }

    final void J(w wVar, hb hbVar) {
        if (!this.a.Y().C(hbVar.a)) {
            k(wVar, hbVar);
            return;
        }
        this.a.b().v().b("EES config found for", hbVar.a);
        i5 i5VarY = this.a.Y();
        String str = hbVar.a;
        com.google.android.gms.internal.measurement.b1 b1Var = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.b1) i5VarY.j.c(str);
        if (b1Var == null) {
            this.a.b().v().b("EES not loaded for", hbVar.a);
            k(wVar, hbVar);
            return;
        }
        try {
            Map mapI = this.a.e0().I(wVar.f4032b.L(), true);
            String strA = o6.a(wVar.a);
            if (strA == null) {
                strA = wVar.a;
            }
            if (b1Var.e(new com.google.android.gms.internal.measurement.b(strA, wVar.d, mapI))) {
                if (b1Var.g()) {
                    this.a.b().v().b("EES edited event", wVar.a);
                    k(this.a.e0().A(b1Var.a().b()), hbVar);
                } else {
                    k(wVar, hbVar);
                }
                if (b1Var.f()) {
                    for (com.google.android.gms.internal.measurement.b bVar : b1Var.a().c()) {
                        this.a.b().v().b("EES logging created event", bVar.d());
                        k(this.a.e0().A(bVar), hbVar);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.a.b().r().c("EES error. appId, eventName", hbVar.f3910b, wVar.a);
        }
        this.a.b().v().b("EES was not applied to event", wVar.a);
        k(wVar, hbVar);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List L(hb hbVar, boolean z) {
        c1(hbVar, false);
        String str = hbVar.a;
        com.google.android.gms.common.internal.r.k(str);
        try {
            List<za> list = (List) this.a.a().s(new f6(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (za zaVar : list) {
                if (z || !cb.W(zaVar.c)) {
                    arrayList.add(new xa(zaVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e2) {
            this.a.b().r().c("Failed to get user properties. appId", f4.z(hbVar.a), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void M0(long j, String str, String str2, String str3) {
        Y0(new i6(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final byte[] N(w wVar, String str) {
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.k(wVar);
        f1(str, true);
        this.a.b().q().b("Log and bundle. event", this.a.V().d(wVar.a));
        long jB = this.a.c().b() / 1000000;
        try {
            byte[] bArr = (byte[]) this.a.a().t(new d6(this, wVar, str)).get();
            if (bArr == null) {
                this.a.b().r().b("Log and bundle returned null. appId", f4.z(str));
                bArr = new byte[0];
            }
            this.a.b().q().d("Log and bundle processed. event, size, time_ms", this.a.V().d(wVar.a), Integer.valueOf(bArr.length), Long.valueOf((this.a.c().b() / 1000000) - jB));
            return bArr;
        } catch (InterruptedException | ExecutionException e2) {
            this.a.b().r().d("Failed to log and bundle. appId, event, error", f4.z(str), this.a.V().d(wVar.a), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void P0(w wVar, String str, String str2) {
        com.google.android.gms.common.internal.r.k(wVar);
        com.google.android.gms.common.internal.r.g(str);
        f1(str, true);
        Y0(new c6(this, wVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final String R(hb hbVar) {
        c1(hbVar, false);
        return this.a.h0(hbVar);
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List Y(String str, String str2, String str3) {
        f1(str, true);
        try {
            return (List) this.a.a().s(new x5(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.a.b().r().b("Failed to get conditional user properties as", e2);
            return Collections.emptyList();
        }
    }

    final void Y0(Runnable runnable) {
        com.google.android.gms.common.internal.r.k(runnable);
        if (this.a.a().C()) {
            runnable.run();
        } else {
            this.a.a().z(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void e1(hb hbVar) {
        com.google.android.gms.common.internal.r.g(hbVar.a);
        com.google.android.gms.common.internal.r.k(hbVar.v);
        a6 a6Var = new a6(this, hbVar);
        com.google.android.gms.common.internal.r.k(a6Var);
        if (this.a.a().C()) {
            a6Var.run();
        } else {
            this.a.a().A(a6Var);
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final List i1(String str, String str2, boolean z, hb hbVar) {
        c1(hbVar, false);
        String str3 = hbVar.a;
        com.google.android.gms.common.internal.r.k(str3);
        try {
            List<za> list = (List) this.a.a().s(new u5(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (za zaVar : list) {
                if (z || !cb.W(zaVar.c)) {
                    arrayList.add(new xa(zaVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e2) {
            this.a.b().r().c("Failed to query user properties. appId", f4.z(hbVar.a), e2);
            return Collections.emptyList();
        }
    }

    final w m(w wVar, hb hbVar) {
        u uVar;
        if ("_cmp".equals(wVar.a) && (uVar = wVar.f4032b) != null && uVar.G() != 0) {
            String strJ0 = wVar.f4032b.j0("_cis");
            if ("referrer broadcast".equals(strJ0) || "referrer API".equals(strJ0)) {
                this.a.b().u().b("Event has been filtered ", wVar.toString());
                return new w("_cmpx", wVar.f4032b, wVar.c, wVar.d);
            }
        }
        return wVar;
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void r(hb hbVar) {
        c1(hbVar, false);
        Y0(new z5(this, hbVar));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void r1(hb hbVar) {
        com.google.android.gms.common.internal.r.g(hbVar.a);
        f1(hbVar.a, false);
        Y0(new y5(this, hbVar));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void t0(xa xaVar, hb hbVar) {
        com.google.android.gms.common.internal.r.k(xaVar);
        c1(hbVar, false);
        Y0(new e6(this, xaVar, hbVar));
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void u0(w wVar, hb hbVar) {
        com.google.android.gms.common.internal.r.k(wVar);
        c1(hbVar, false);
        Y0(new b6(this, wVar, hbVar));
    }

    final /* synthetic */ void x0(String str, Bundle bundle) {
        m mVarU = this.a.U();
        mVarU.h();
        mVarU.i();
        byte[] bArrJ = mVarU.f3901b.e0().B(new r(mVarU.a, "", str, "dep", 0L, 0L, bundle)).j();
        mVarU.a.b().v().c("Saving default event parameters, appId, data size", mVarU.a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.APP_ID, str);
        contentValues.put("parameters", bArrJ);
        try {
            if (mVarU.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                mVarU.a.b().r().b("Failed to insert default event parameters (got -1). appId", f4.z(str));
            }
        } catch (SQLiteException e2) {
            mVarU.a.b().r().c("Error storing default event parameters. appId", f4.z(str), e2);
        }
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void y(final Bundle bundle, hb hbVar) {
        c1(hbVar, false);
        final String str = hbVar.a;
        com.google.android.gms.common.internal.r.k(str);
        Y0(new Runnable() { // from class: com.google.android.gms.measurement.internal.r5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x0(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.u3
    public final void z1(d dVar, hb hbVar) {
        com.google.android.gms.common.internal.r.k(dVar);
        com.google.android.gms.common.internal.r.k(dVar.c);
        c1(hbVar, false);
        d dVar2 = new d(dVar);
        dVar2.a = hbVar.a;
        Y0(new s5(this, dVar2, hbVar));
    }
}
