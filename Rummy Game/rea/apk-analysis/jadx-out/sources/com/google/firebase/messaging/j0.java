package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DisplayNotification.java */
/* JADX INFO: loaded from: classes2.dex */
class j0 {
    private final ExecutorService a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4775b;
    private final r0 c;

    public j0(Context context, r0 r0Var, ExecutorService executorService) {
        this.a = executorService;
        this.f4775b = context;
        this.c = r0Var;
    }

    private boolean b() {
        if (((KeyguardManager) this.f4775b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!com.google.android.gms.common.util.m.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f4775b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    private void c(h0.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f4775b.getSystemService("notification")).notify(aVar.f4770b, aVar.c, aVar.a.d());
    }

    private o0 d() {
        o0 o0VarC = o0.c(this.c.p("gcm.n.image"));
        if (o0VarC != null) {
            o0VarC.l(this.a);
        }
        return o0VarC;
    }

    private void e(androidx.core.app.i.e eVar, o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) com.google.android.gms.tasks.h.b(o0Var.f(), 5L, TimeUnit.SECONDS);
            eVar.C(bitmap);
            androidx.core.app.i.b bVar = new androidx.core.app.i.b();
            bVar.i(bitmap);
            bVar.h(null);
            eVar.R(bVar);
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            o0Var.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            o0Var.close();
        }
    }

    boolean a() {
        if (this.c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        o0 o0VarD = d();
        h0.a aVarF = h0.f(this.f4775b, this.c);
        e(aVarF.a, o0VarD);
        c(aVarF);
        return true;
    }
}
