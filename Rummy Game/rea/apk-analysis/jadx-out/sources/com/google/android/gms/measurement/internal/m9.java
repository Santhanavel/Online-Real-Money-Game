package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m9 extends e4 {
    private final l9 c;
    private u3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f3947e;
    private final p f;
    private final da g;
    private final List h;
    private final p i;

    protected m9(q5 q5Var) {
        super(q5Var);
        this.h = new ArrayList();
        this.g = new da(q5Var.c());
        this.c = new l9(this);
        this.f = new v8(this, q5Var);
        this.i = new x8(this, q5Var);
    }

    private final hb C(boolean z) {
        Pair pairA;
        this.a.d();
        v3 v3VarB = this.a.B();
        String str = null;
        if (z) {
            f4 f4VarB = this.a.b();
            if (f4VarB.a.F().d != null && (pairA = f4VarB.a.F().d.a()) != null && pairA != u4.x) {
                str = String.valueOf(pairA.second) + Constants.COLON_SEPARATOR + ((String) pairA.first);
            }
        }
        return v3VarB.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.a.b().v().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e2) {
                this.a.b().r().b("Task exception while flushing queue", e2);
            }
        }
        this.h.clear();
        this.i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.g.b();
        p pVar = this.f;
        this.a.z();
        pVar.d(((Long) r3.J.a(null)).longValue());
    }

    private final void F(Runnable runnable) throws IllegalStateException {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.h.size();
        this.a.z();
        if (size >= 1000) {
            this.a.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.d(60000L);
        P();
    }

    private final boolean G() {
        this.a.d();
        return true;
    }

    static /* bridge */ /* synthetic */ void M(m9 m9Var, ComponentName componentName) {
        m9Var.h();
        if (m9Var.d != null) {
            m9Var.d = null;
            m9Var.a.b().v().b("Disconnected from device MeasurementService", componentName);
            m9Var.h();
            m9Var.P();
        }
    }

    final boolean A() {
        h();
        i();
        return !B() || this.a.N().o0() >= ((Integer) r3.i0.a(null)).intValue();
    }

    final boolean B() {
        h();
        i();
        if (this.f3947e == null) {
            h();
            i();
            u4 u4VarF = this.a.F();
            u4VarF.h();
            boolean z = false;
            Boolean boolValueOf = !u4VarF.o().contains("use_service") ? null : Boolean.valueOf(u4VarF.o().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.a.d();
                if (this.a.B().o() == 1) {
                    z = true;
                } else {
                    this.a.b().v().a("Checking service availability");
                    int iP0 = this.a.N().p0(12451000);
                    if (iP0 == 0) {
                        this.a.b().v().a("Service available");
                    } else if (iP0 != 1) {
                        if (iP0 == 2) {
                            this.a.b().q().a("Service container out of date");
                            if (this.a.N().o0() >= 17443) {
                                z = boolValueOf == null;
                            }
                        } else if (iP0 == 3) {
                            this.a.b().w().a("Service disabled");
                        } else if (iP0 == 9) {
                            this.a.b().w().a("Service invalid");
                        } else if (iP0 != 18) {
                            this.a.b().w().b("Unexpected service status", Integer.valueOf(iP0));
                        } else {
                            this.a.b().w().a("Service updating");
                        }
                        z2 = false;
                    } else {
                        this.a.b().v().a("Service missing");
                    }
                    z = true;
                }
                if (!z && this.a.z().G()) {
                    this.a.b().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    u4 u4VarF2 = this.a.F();
                    u4VarF2.h();
                    SharedPreferences.Editor editorEdit = u4VarF2.o().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.f3947e = Boolean.valueOf(z2);
        }
        return this.f3947e.booleanValue();
    }

    final Boolean J() {
        return this.f3947e;
    }

    protected final void O() {
        h();
        i();
        hb hbVarC = C(true);
        this.a.C().r();
        F(new s8(this, hbVarC));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.c.c();
            return;
        }
        if (this.a.z().G()) {
            return;
        }
        this.a.d();
        List<ResolveInfo> listQueryIntentServices = this.a.f().getPackageManager().queryIntentServices(new Intent().setClassName(this.a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.a.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextF = this.a.f();
        this.a.d();
        intent.setComponent(new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
        this.c.b(intent);
    }

    public final void Q() {
        h();
        i();
        this.c.d();
        try {
            com.google.android.gms.common.k.a.b().c(this.a.f(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final void R(com.google.android.gms.internal.measurement.h1 h1Var) {
        h();
        i();
        F(new r8(this, C(false), h1Var));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new q8(this, atomicReference, C(false)));
    }

    protected final void T(com.google.android.gms.internal.measurement.h1 h1Var, String str, String str2) {
        h();
        i();
        F(new d9(this, str, str2, C(false), h1Var));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new c9(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(com.google.android.gms.internal.measurement.h1 h1Var, String str, String str2, boolean z) {
        h();
        i();
        F(new n8(this, str, str2, C(false), z, h1Var));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        h();
        i();
        F(new e9(this, atomicReference, null, str2, str3, C(false), z));
    }

    @Override // com.google.android.gms.measurement.internal.e4
    protected final boolean n() {
        return false;
    }

    protected final void o(w wVar, String str) {
        com.google.android.gms.common.internal.r.k(wVar);
        h();
        i();
        G();
        F(new a9(this, true, C(true), this.a.C().v(wVar), wVar, str));
    }

    public final void p(com.google.android.gms.internal.measurement.h1 h1Var, w wVar, String str) {
        h();
        i();
        if (this.a.N().p0(12451000) == 0) {
            F(new w8(this, wVar, str, h1Var));
        } else {
            this.a.b().w().a("Not bundling data. Service unavailable or out of date");
            this.a.N().G(h1Var, new byte[0]);
        }
    }

    protected final void q() {
        h();
        i();
        hb hbVarC = C(false);
        G();
        this.a.C().q();
        F(new p8(this, hbVarC));
    }

    final void r(u3 u3Var, com.google.android.gms.common.internal.safeparcel.a aVar, hb hbVar) {
        int size;
        h();
        i();
        G();
        this.a.z();
        int i = 0;
        int i2 = 100;
        while (i < 1001 && i2 == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = this.a.C().p(100);
            if (listP != null) {
                arrayList.addAll(listP);
                size = listP.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList.add(aVar);
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                com.google.android.gms.common.internal.safeparcel.a aVar2 = (com.google.android.gms.common.internal.safeparcel.a) arrayList.get(i3);
                if (aVar2 instanceof w) {
                    try {
                        u3Var.u0((w) aVar2, hbVar);
                    } catch (RemoteException e2) {
                        this.a.b().r().b("Failed to send event to the service", e2);
                    }
                } else if (aVar2 instanceof xa) {
                    try {
                        u3Var.t0((xa) aVar2, hbVar);
                    } catch (RemoteException e3) {
                        this.a.b().r().b("Failed to send user property to the service", e3);
                    }
                } else if (aVar2 instanceof d) {
                    try {
                        u3Var.z1((d) aVar2, hbVar);
                    } catch (RemoteException e4) {
                        this.a.b().r().b("Failed to send conditional user property to the service", e4);
                    }
                } else {
                    this.a.b().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i++;
            i2 = size;
        }
    }

    protected final void s(d dVar) {
        com.google.android.gms.common.internal.r.k(dVar);
        h();
        i();
        this.a.d();
        F(new b9(this, true, C(true), this.a.C().u(dVar), new d(dVar), dVar));
    }

    protected final void t(boolean z) {
        h();
        i();
        if (z) {
            G();
            this.a.C().q();
        }
        if (A()) {
            F(new z8(this, C(false)));
        }
    }

    protected final void u(d8 d8Var) {
        h();
        i();
        F(new t8(this, d8Var));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new u8(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new y8(this, C(true)));
    }

    protected final void x(u3 u3Var) {
        h();
        com.google.android.gms.common.internal.r.k(u3Var);
        this.d = u3Var;
        E();
        D();
    }

    protected final void y(xa xaVar) {
        h();
        i();
        G();
        F(new o8(this, C(true), this.a.C().w(xaVar), xaVar));
    }

    public final boolean z() {
        h();
        i();
        return this.d != null;
    }
}
