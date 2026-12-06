package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.p;
import androidx.work.impl.n.q;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    private static final String d = androidx.work.m.f("ForceStopRunnable");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f1838e = TimeUnit.DAYS.toMillis(3650);
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.j f1839b;
    private int c = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String a = androidx.work.m.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            androidx.work.m.c().g(a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, androidx.work.impl.j jVar) {
        this.a = context.getApplicationContext();
        this.f1839b = jVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, c(context), i);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, androidx.core.os.a.c() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f1838e;
        if (alarmManager != null) {
            if (Build.VERSION.SDK_INT >= 19) {
                alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
            } else {
                alarmManager.set(0, jCurrentTimeMillis, pendingIntentD);
            }
        }
    }

    public boolean a() {
        boolean zI = Build.VERSION.SDK_INT >= 23 ? androidx.work.impl.background.systemjob.b.i(this.a, this.f1839b) : false;
        WorkDatabase workDatabaseW = this.f1839b.w();
        q qVarJ = workDatabaseW.J();
        androidx.work.impl.n.n nVarI = workDatabaseW.I();
        workDatabaseW.c();
        try {
            List<p> listK = qVarJ.k();
            boolean z = (listK == null || listK.isEmpty()) ? false : true;
            if (z) {
                for (p pVar : listK) {
                    qVarJ.b(WorkInfo$State.ENQUEUED, pVar.a);
                    qVarJ.d(pVar.a, -1L);
                }
            }
            nVarI.b();
            workDatabaseW.y();
            workDatabaseW.g();
            return z || zI;
        } catch (Throwable th) {
            workDatabaseW.g();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            androidx.work.m.c().a(d, "Rescheduling Workers.", new Throwable[0]);
            this.f1839b.A();
            this.f1839b.t().c(false);
        } else if (e()) {
            androidx.work.m.c().a(d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f1839b.A();
        } else if (zA) {
            androidx.work.m.c().a(d, "Found unfinished work, scheduling it.", new Throwable[0]);
            androidx.work.impl.f.b(this.f1839b.q(), this.f1839b.w(), this.f1839b.v());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    public boolean e() {
        try {
            PendingIntent pendingIntentD = d(this.a, androidx.core.os.a.c() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i = 0; i < historicalProcessExitReasons.size(); i++) {
                        if (historicalProcessExitReasons.get(i).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e2) {
            androidx.work.m.c().h(d, "Ignoring exception", e2);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a aVarQ = this.f1839b.q();
        if (TextUtils.isEmpty(aVarQ.c())) {
            androidx.work.m.c().a(d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zB = f.b(this.a, aVarQ);
        androidx.work.m.c().a(d, String.format("Is default app process = %s", Boolean.valueOf(zB)), new Throwable[0]);
        return zB;
    }

    boolean h() {
        return this.f1839b.t().a();
    }

    public void i(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            if (!f()) {
                this.f1839b.z();
                return;
            }
            while (true) {
                androidx.work.impl.i.e(this.a);
                androidx.work.m.c().a(d, "Performing cleanup operations.", new Throwable[0]);
                try {
                    b();
                    break;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e2) {
                    i = this.c + 1;
                    this.c = i;
                    if (i >= 3) {
                        androidx.work.m.c().b(d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        androidx.work.g gVarD = this.f1839b.q().d();
                        if (gVarD == null) {
                            throw illegalStateException;
                        }
                        androidx.work.m.c().a(d, "Routing exception to the specified exception handler", illegalStateException);
                        gVarD.handleException(illegalStateException);
                        break;
                    }
                    androidx.work.m.c().a(d, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e2);
                    i(((long) this.c) * 300);
                }
                androidx.work.m.c().a(d, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e2);
                i(((long) this.c) * 300);
            }
            this.f1839b.z();
        } catch (Throwable th) {
            this.f1839b.z();
            throw th;
        }
    }
}
