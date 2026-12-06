package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.google.android.datatransport.runtime.z.j.j0;

/* JADX INFO: compiled from: AlarmManagerScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements x {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j0 f3360b;
    private AlarmManager c;
    private final SchedulerConfig d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.a0.a f3361e;

    public p(Context context, j0 j0Var, com.google.android.datatransport.runtime.a0.a aVar, SchedulerConfig schedulerConfig) {
        this(context, j0Var, (AlarmManager) context.getSystemService("alarm"), aVar, schedulerConfig);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.x
    public void a(com.google.android.datatransport.runtime.p pVar, int i) {
        b(pVar, i, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.x
    public void b(com.google.android.datatransport.runtime.p pVar, int i, boolean z) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", pVar.b());
        builder.appendQueryParameter("priority", String.valueOf(com.google.android.datatransport.runtime.b0.a.a(pVar.d())));
        if (pVar.c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(pVar.c(), 0));
        }
        Intent intent = new Intent(this.a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        if (!z && c(intent)) {
            com.google.android.datatransport.runtime.x.a.b("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long jT0 = this.f3360b.t0(pVar);
        long jG = this.d.g(pVar.d(), jT0, i);
        com.google.android.datatransport.runtime.x.a.c("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", pVar, Long.valueOf(jG), Long.valueOf(jT0), Integer.valueOf(i));
        this.c.set(3, this.f3361e.a() + jG, PendingIntent.getBroadcast(this.a, 0, intent, 0));
    }

    boolean c(Intent intent) {
        return PendingIntent.getBroadcast(this.a, 0, intent, 536870912) != null;
    }

    p(Context context, j0 j0Var, AlarmManager alarmManager, com.google.android.datatransport.runtime.a0.a aVar, SchedulerConfig schedulerConfig) {
        this.a = context;
        this.f3360b = j0Var;
        this.c = alarmManager;
        this.f3361e = aVar;
        this.d = schedulerConfig;
    }
}
