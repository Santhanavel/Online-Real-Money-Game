package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa extends ha {
    private final AlarmManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p f3890e;
    private Integer f;

    protected fa(ua uaVar) {
        super(uaVar);
        this.d = (AlarmManager) this.a.f().getSystemService("alarm");
    }

    private final int o() {
        if (this.f == null) {
            this.f = Integer.valueOf("measurement".concat(String.valueOf(this.a.f().getPackageName())).hashCode());
        }
        return this.f.intValue();
    }

    private final PendingIntent p() {
        Context contextF = this.a.f();
        return PendingIntent.getBroadcast(contextF, 0, new Intent().setClassName(contextF, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.t0.a);
    }

    private final p q() {
        if (this.f3890e == null) {
            this.f3890e = new ea(this, this.f3901b.a0());
        }
        return this.f3890e;
    }

    @TargetApi(24)
    private final void r() {
        JobScheduler jobScheduler = (JobScheduler) this.a.f().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(o());
        }
    }

    @Override // com.google.android.gms.measurement.internal.ha
    protected final boolean l() {
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        r();
        return false;
    }

    public final void m() {
        i();
        this.a.b().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        if (Build.VERSION.SDK_INT >= 24) {
            r();
        }
    }

    public final void n(long j) {
        i();
        this.a.d();
        Context contextF = this.a.f();
        if (!cb.Y(contextF)) {
            this.a.b().q().a("Receiver not registered/enabled");
        }
        if (!cb.Z(contextF, false)) {
            this.a.b().q().a("Service not registered/enabled");
        }
        m();
        this.a.b().v().b("Scheduling upload, millis", Long.valueOf(j));
        long jC = this.a.c().c() + j;
        this.a.z();
        if (j < Math.max(0L, ((Long) r3.x.a(null)).longValue()) && !q().e()) {
            q().d(j);
        }
        this.a.d();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.d;
            if (alarmManager != null) {
                this.a.z();
                alarmManager.setInexactRepeating(2, jC, Math.max(((Long) r3.s.a(null)).longValue(), j), p());
                return;
            }
            return;
        }
        Context contextF2 = this.a.f();
        ComponentName componentName = new ComponentName(contextF2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iO = o();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(PaymentConstants.LogCategory.ACTION, "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.u0.a(contextF2, new JobInfo.Builder(iO, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }
}
