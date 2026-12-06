package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l9 implements ServiceConnection, com.google.android.gms.common.internal.c.a, com.google.android.gms.common.internal.c.b {
    private volatile boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile a4 f3938b;
    final /* synthetic */ m9 c;

    protected l9(m9 m9Var) {
        this.c = m9Var;
    }

    public final void b(Intent intent) {
        this.c.h();
        Context contextF = this.c.a.f();
        com.google.android.gms.common.k.a aVarB = com.google.android.gms.common.k.a.b();
        synchronized (this) {
            if (this.a) {
                this.c.a.b().v().a("Connection attempt already in progress");
                return;
            }
            this.c.a.b().v().a("Using local app measurement service");
            this.a = true;
            aVarB.a(contextF, intent, this.c.c, 129);
        }
    }

    public final void c() {
        this.c.h();
        Context contextF = this.c.a.f();
        synchronized (this) {
            if (this.a) {
                this.c.a.b().v().a("Connection attempt already in progress");
                return;
            }
            if (this.f3938b != null && (this.f3938b.f() || this.f3938b.isConnected())) {
                this.c.a.b().v().a("Already awaiting connection attempt");
                return;
            }
            this.f3938b = new a4(contextF, Looper.getMainLooper(), this, this);
            this.c.a.b().v().a("Connecting to remote service");
            this.a = true;
            com.google.android.gms.common.internal.r.k(this.f3938b);
            this.f3938b.u();
        }
    }

    public final void d() {
        if (this.f3938b != null && (this.f3938b.isConnected() || this.f3938b.f())) {
            this.f3938b.b();
        }
        this.f3938b = null;
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void j(int i) {
        com.google.android.gms.common.internal.r.f("MeasurementServiceConnection.onConnectionSuspended");
        this.c.a.b().q().a("Service connection suspended");
        this.c.a.a().z(new j9(this));
    }

    @Override // com.google.android.gms.common.internal.c.b
    public final void k(com.google.android.gms.common.b bVar) {
        com.google.android.gms.common.internal.r.f("MeasurementServiceConnection.onConnectionFailed");
        f4 f4VarE = this.c.a.E();
        if (f4VarE != null) {
            f4VarE.w().b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.a = false;
            this.f3938b = null;
        }
        this.c.a.a().z(new k9(this));
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void m(Bundle bundle) {
        com.google.android.gms.common.internal.r.f("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                com.google.android.gms.common.internal.r.k(this.f3938b);
                this.c.a.a().z(new i9(this, (u3) this.f3938b.H()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f3938b = null;
                this.a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.common.internal.r.f("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.a.b().r().a("Service connected with null binder");
                return;
            }
            u3 s3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    s3Var = iInterfaceQueryLocalInterface instanceof u3 ? (u3) iInterfaceQueryLocalInterface : new s3(iBinder);
                    this.c.a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.c.a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (s3Var == null) {
                this.a = false;
                try {
                    com.google.android.gms.common.k.a.b().c(this.c.a.f(), this.c.c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.a.a().z(new f9(this, s3Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.r.f("MeasurementServiceConnection.onServiceDisconnected");
        this.c.a.b().q().a("Service disconnected");
        this.c.a.a().z(new g9(this, componentName));
    }
}
