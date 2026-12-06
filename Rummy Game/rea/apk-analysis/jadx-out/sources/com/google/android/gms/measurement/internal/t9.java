package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t9 {
    private final Context a;

    public t9(Context context) {
        com.google.android.gms.common.internal.r.k(context);
        this.a = context;
    }

    private final f4 k() {
        return q5.H(this.a, null, null).b();
    }

    public final int a(final Intent intent, int i, final int i2) {
        q5 q5VarH = q5.H(this.a, null, null);
        final f4 f4VarB = q5VarH.b();
        if (intent == null) {
            f4VarB.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        q5VarH.d();
        f4VarB.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.q9
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(i2, f4VarB, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new j6(ua.d0(this.a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void c(int i, f4 f4Var, Intent intent) {
        if (((s9) this.a).a(i)) {
            f4Var.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            k().v().a("Completed wakeful intent.");
            ((s9) this.a).b(intent);
        }
    }

    final /* synthetic */ void d(f4 f4Var, JobParameters jobParameters) {
        f4Var.v().a("AppMeasurementJobService processed last upload request.");
        ((s9) this.a).c(jobParameters, false);
    }

    public final void e() {
        q5 q5VarH = q5.H(this.a, null, null);
        f4 f4VarB = q5VarH.b();
        q5VarH.d();
        f4VarB.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        q5 q5VarH = q5.H(this.a, null, null);
        f4 f4VarB = q5VarH.b();
        q5VarH.d();
        f4VarB.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        ua uaVarD0 = ua.d0(this.a);
        uaVarD0.a().z(new r9(this, uaVarD0, runnable));
    }

    @TargetApi(24)
    public final boolean i(final JobParameters jobParameters) {
        q5 q5VarH = q5.H(this.a, null, null);
        final f4 f4VarB = q5VarH.b();
        String string = jobParameters.getExtras().getString(PaymentConstants.LogCategory.ACTION);
        q5VarH.d();
        f4VarB.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.p9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(f4VarB, jobParameters);
            }
        });
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
