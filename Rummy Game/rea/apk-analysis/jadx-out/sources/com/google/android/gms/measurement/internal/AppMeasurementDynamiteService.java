package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import io.sentry.protocol.App;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.d1 {
    q5 a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f3839b = new u.b.a();

    @EnsuresNonNull({"scion"})
    private final void D() {
        if (this.a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void k(com.google.android.gms.internal.measurement.h1 h1Var, String str) {
        D();
        this.a.N().J(h1Var, str);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        D();
        this.a.y().l(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        D();
        this.a.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void clearMeasurementEnabled(long j) throws RemoteException {
        D();
        this.a.I().K(null);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        D();
        this.a.y().m(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void generateEventId(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        long jR0 = this.a.N().r0();
        D();
        this.a.N().I(h1Var, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getAppInstanceId(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        this.a.a().z(new g7(this, h1Var));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        k(h1Var, this.a.I().Y());
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        this.a.a().z(new db(this, h1Var, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        k(h1Var, this.a.I().Z());
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        k(h1Var, this.a.I().a0());
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getGmpAppId(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        String strC;
        D();
        w7 w7VarI = this.a.I();
        if (w7VarI.a.O() != null) {
            strC = w7VarI.a.O();
        } else {
            try {
                strC = c8.c(w7VarI.a.f(), "google_app_id", w7VarI.a.R());
            } catch (IllegalStateException e2) {
                w7VarI.a.b().r().b("getGoogleAppId failed with exception", e2);
                strC = null;
            }
        }
        k(h1Var, strC);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getMaxUserProperties(String str, com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        this.a.I().T(str);
        D();
        this.a.N().H(h1Var, 25);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getTestFlag(com.google.android.gms.internal.measurement.h1 h1Var, int i) throws RemoteException {
        D();
        if (i == 0) {
            this.a.N().J(h1Var, this.a.I().b0());
            return;
        }
        if (i == 1) {
            this.a.N().I(h1Var, this.a.I().X().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.a.N().H(h1Var, this.a.I().W().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.a.N().D(h1Var, this.a.I().U().booleanValue());
                return;
            }
        }
        cb cbVarN = this.a.N();
        double dDoubleValue = this.a.I().V().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            cbVarN.a.b().w().b("Error returning double value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void getUserProperties(String str, String str2, boolean z, com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        this.a.a().z(new h9(this, h1Var, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void initForTests(Map map) throws RemoteException {
        D();
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void initialize(com.google.android.gms.dynamic.a aVar, com.google.android.gms.internal.measurement.n1 n1Var, long j) throws RemoteException {
        q5 q5Var = this.a;
        if (q5Var != null) {
            q5Var.b().w().a("Attempting to initialize multiple times");
            return;
        }
        Context context = (Context) com.google.android.gms.dynamic.b.m(aVar);
        com.google.android.gms.common.internal.r.k(context);
        this.a = q5.H(context, n1Var, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.h1 h1Var) throws RemoteException {
        D();
        this.a.a().z(new eb(this, h1Var));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        D();
        this.a.I().t(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.internal.measurement.h1 h1Var, long j) throws RemoteException {
        D();
        com.google.android.gms.common.internal.r.g(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", App.TYPE);
        this.a.a().z(new h8(this, h1Var, new w(str2, new u(bundle), App.TYPE, j), str));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void logHealthData(int i, String str, com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, com.google.android.gms.dynamic.a aVar3) throws RemoteException {
        D();
        this.a.b().F(i, true, false, str, aVar == null ? null : com.google.android.gms.dynamic.b.m(aVar), aVar2 == null ? null : com.google.android.gms.dynamic.b.m(aVar2), aVar3 != null ? com.google.android.gms.dynamic.b.m(aVar3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivityCreated(com.google.android.gms.dynamic.a aVar, Bundle bundle, long j) throws RemoteException {
        D();
        v7 v7Var = this.a.I().c;
        if (v7Var != null) {
            this.a.I().p();
            v7Var.onActivityCreated((Activity) com.google.android.gms.dynamic.b.m(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivityDestroyed(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        D();
        v7 v7Var = this.a.I().c;
        if (v7Var != null) {
            this.a.I().p();
            v7Var.onActivityDestroyed((Activity) com.google.android.gms.dynamic.b.m(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivityPaused(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        D();
        v7 v7Var = this.a.I().c;
        if (v7Var != null) {
            this.a.I().p();
            v7Var.onActivityPaused((Activity) com.google.android.gms.dynamic.b.m(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivityResumed(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        D();
        v7 v7Var = this.a.I().c;
        if (v7Var != null) {
            this.a.I().p();
            v7Var.onActivityResumed((Activity) com.google.android.gms.dynamic.b.m(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivitySaveInstanceState(com.google.android.gms.dynamic.a aVar, com.google.android.gms.internal.measurement.h1 h1Var, long j) throws RemoteException {
        D();
        v7 v7Var = this.a.I().c;
        Bundle bundle = new Bundle();
        if (v7Var != null) {
            this.a.I().p();
            v7Var.onActivitySaveInstanceState((Activity) com.google.android.gms.dynamic.b.m(aVar), bundle);
        }
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning bundle value to wrapper", e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivityStarted(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        D();
        if (this.a.I().c != null) {
            this.a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void onActivityStopped(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        D();
        if (this.a.I().c != null) {
            this.a.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void performAction(Bundle bundle, com.google.android.gms.internal.measurement.h1 h1Var, long j) throws RemoteException {
        D();
        h1Var.g(null);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.k1 k1Var) throws RemoteException {
        s6 gbVar;
        D();
        synchronized (this.f3839b) {
            gbVar = (s6) this.f3839b.get(Integer.valueOf(k1Var.F()));
            if (gbVar == null) {
                gbVar = new gb(this, k1Var);
                this.f3839b.put(Integer.valueOf(k1Var.F()), gbVar);
            }
        }
        this.a.I().y(gbVar);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void resetAnalyticsData(long j) throws RemoteException {
        D();
        this.a.I().z(j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        D();
        if (bundle == null) {
            this.a.b().r().a("Conditional user property must not be null");
        } else {
            this.a.I().F(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setConsent(Bundle bundle, long j) throws RemoteException {
        D();
        this.a.I().I(bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        D();
        this.a.I().G(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setCurrentScreen(com.google.android.gms.dynamic.a aVar, String str, String str2, long j) throws RemoteException {
        D();
        this.a.K().E((Activity) com.google.android.gms.dynamic.b.m(aVar), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        D();
        w7 w7VarI = this.a.I();
        w7VarI.i();
        w7VarI.a.a().z(new s7(w7VarI, z));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setDefaultEventParameters(Bundle bundle) {
        D();
        final w7 w7VarI = this.a.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        w7VarI.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.w6
            @Override // java.lang.Runnable
            public final void run() {
                w7VarI.r(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setEventInterceptor(com.google.android.gms.internal.measurement.k1 k1Var) throws RemoteException {
        D();
        fb fbVar = new fb(this, k1Var);
        if (this.a.a().C()) {
            this.a.I().J(fbVar);
        } else {
            this.a.a().z(new ia(this, fbVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.m1 m1Var) throws RemoteException {
        D();
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        D();
        this.a.I().K(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setMinimumSessionDuration(long j) throws RemoteException {
        D();
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        D();
        w7 w7VarI = this.a.I();
        w7VarI.a.a().z(new a7(w7VarI, j));
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setUserId(final String str, long j) throws RemoteException {
        D();
        final w7 w7VarI = this.a.I();
        if (str != null && TextUtils.isEmpty(str)) {
            w7VarI.a.b().w().a("User ID must be non-empty or null");
        } else {
            w7VarI.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.x6
                @Override // java.lang.Runnable
                public final void run() {
                    w7 w7Var = w7VarI;
                    if (w7Var.a.B().w(str)) {
                        w7Var.a.B().v();
                    }
                }
            });
            w7VarI.N(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void setUserProperty(String str, String str2, com.google.android.gms.dynamic.a aVar, boolean z, long j) throws RemoteException {
        D();
        this.a.I().N(str, str2, com.google.android.gms.dynamic.b.m(aVar), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.k1 k1Var) throws RemoteException {
        s6 gbVar;
        D();
        synchronized (this.f3839b) {
            gbVar = (s6) this.f3839b.remove(Integer.valueOf(k1Var.F()));
        }
        if (gbVar == null) {
            gbVar = new gb(this, k1Var);
        }
        this.a.I().P(gbVar);
    }
}
