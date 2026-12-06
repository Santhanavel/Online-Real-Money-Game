package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class n8 implements Runnable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3951b;
    final /* synthetic */ hb c;
    final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 f3952e;
    final /* synthetic */ m9 f;

    n8(m9 m9Var, String str, String str2, hb hbVar, boolean z, com.google.android.gms.internal.measurement.h1 h1Var) {
        this.f = m9Var;
        this.a = str;
        this.f3951b = str2;
        this.c = hbVar;
        this.d = z;
        this.f3952e = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e2;
        Bundle bundle2 = new Bundle();
        try {
            m9 m9Var = this.f;
            u3 u3Var = m9Var.d;
            if (u3Var == null) {
                m9Var.a.b().r().c("Failed to get user properties; not connected to service", this.a, this.f3951b);
                this.f.a.N().F(this.f3952e, bundle2);
                return;
            }
            com.google.android.gms.common.internal.r.k(this.c);
            List<xa> listI1 = u3Var.i1(this.a, this.f3951b, this.d, this.c);
            bundle = new Bundle();
            if (listI1 != null) {
                for (xa xaVar : listI1) {
                    String str = xaVar.f4043e;
                    if (str != null) {
                        bundle.putString(xaVar.f4042b, str);
                    } else {
                        Long l = xaVar.d;
                        if (l != null) {
                            bundle.putLong(xaVar.f4042b, l.longValue());
                        } else {
                            Double d = xaVar.g;
                            if (d != null) {
                                bundle.putDouble(xaVar.f4042b, d.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    this.f.E();
                    this.f.a.N().F(this.f3952e, bundle);
                } catch (RemoteException e3) {
                    e2 = e3;
                    this.f.a.b().r().c("Failed to get user properties; remote exception", this.a, e2);
                    this.f.a.N().F(this.f3952e, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                this.f.a.N().F(this.f3952e, bundle2);
                throw th;
            }
        } catch (RemoteException e4) {
            bundle = bundle2;
            e2 = e4;
        } catch (Throwable th2) {
            th = th2;
            this.f.a.N().F(this.f3952e, bundle2);
            throw th;
        }
    }
}
