package app.notifee.core;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import app.notifee.core.model.NotificationModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class c1 {
    public static final ExecutorService a = Executors.newCachedThreadPool();

    public static PendingIntent a(String str) {
        try {
            Context context = c2$b.a.a.a.a.a.e.a;
            Intent intent = new Intent(context, (Class<?>) NotificationAlarmReceiver.class);
            intent.putExtra("notificationId", str);
            return PendingIntent.getBroadcast(context, str.hashCode(), intent, 167772160);
        } catch (Exception e2) {
            Logger.e("NotifeeAlarmManager", "Unable to create AlarmManager intent", e2);
            return null;
        }
    }

    public static com.google.android.gms.tasks.a<Object, Task> b() {
        return new com.google.android.gms.tasks.a() { // from class: app.notifee.core.j
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return c1.h(task);
            }
        };
    }

    public static Task c(final String str, Task task) throws Exception {
        byte[] bArr;
        final c2$b.a.a.a.a.a.r rVar = (c2$b.a.a.a.a.a.r) task.n();
        if (rVar == null || rVar.f1936b == null || (bArr = rVar.c) == null) {
            Logger.w("NotifeeAlarmManager", "Attempted to handle doScheduledWork but no notification data was found.");
            return null;
        }
        final Bundle bundleA = c2$b.a.a.a.a.a.l.a(bArr);
        final NotificationModel notificationModel = new NotificationModel(c2$b.a.a.a.a.a.l.a(rVar.f1936b));
        Task<Void> taskU = d1.u(notificationModel, bundleA);
        taskU.b(new OnCompleteListener() { // from class: app.notifee.core.c0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                c1.f(bundleA, notificationModel, str, rVar, task2);
            }
        });
        return taskU;
    }

    public static Object d(Task task) throws Exception {
        if (!task.r()) {
            return null;
        }
        Iterator it = ((List) task.n()).iterator();
        while (it.hasNext()) {
            PendingIntent pendingIntentA = a(((c2$b.a.a.a.a.a.r) it.next()).a);
            AlarmManager alarmManager = (AlarmManager) c2$b.a.a.a.a.a.e.a.getSystemService("alarm");
            if (pendingIntentA != null) {
                alarmManager.cancel(pendingIntentA);
            }
        }
        return null;
    }

    public static void e(Bundle bundle) {
        final String string;
        if (bundle == null || (string = bundle.getString("notificationId")) == null) {
            return;
        }
        new app.notifee.core.database.i(c2$b.a.a.a.a.a.e.a).h(string).l(a, new com.google.android.gms.tasks.a() { // from class: app.notifee.core.p0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return c1.c(string, task);
            }
        }).b(new OnCompleteListener() { // from class: app.notifee.core.z0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                c1.j(task);
            }
        });
    }

    public static void f(Bundle bundle, NotificationModel notificationModel, String str, c2$b.a.a.a.a.a.r rVar, Task task) {
        if (!task.r()) {
            Logger.e("NotifeeAlarmManager", "Failed to display notification", task.m());
            return;
        }
        if (!bundle.containsKey("repeatFrequency") || bundle.getDouble("repeatFrequency") == -1.0d) {
            app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a).d(str);
            return;
        }
        c2$b.a.a.a.a.a.o oVar = new c2$b.a.a.a.a.a.o(bundle);
        long jLongValue = oVar.g.longValue();
        long j = 0;
        String str2 = oVar.f;
        str2.getClass();
        byte b2 = -1;
        int iHashCode = str2.hashCode();
        if (iHashCode != -1738378111) {
            if (iHashCode != 64808441) {
                if (iHashCode == 2136870513 && str2.equals("HOURLY")) {
                    b2 = 2;
                }
            } else if (str2.equals("DAILY")) {
                b2 = 1;
            }
        } else if (str2.equals("WEEKLY")) {
            b2 = 0;
        }
        if (b2 == 0) {
            j = 604800000;
        } else if (b2 == 1) {
            j = 86400000;
        } else if (b2 == 2) {
            j = 3600000;
        }
        while (jLongValue < System.currentTimeMillis()) {
            jLongValue += j;
        }
        oVar.g = Long.valueOf(jLongValue);
        g(notificationModel, oVar);
        app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a).q(new c2$b.a.a.a.a.a.r(str, rVar.f1936b, c2$b.a.a.a.a.a.l.b(bundle), Boolean.TRUE));
    }

    public static void g(NotificationModel notificationModel, c2$b.a.a.a.a.a.o oVar) {
        PendingIntent pendingIntentA = a(notificationModel.c());
        AlarmManager alarmManager = (AlarmManager) c2$b.a.a.a.a.a.e.a.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
            System.err.println("Missing SCHEDULE_EXACT_ALARM permission. Trigger not scheduled. Issue #239");
        } else if (oVar.f1933e.booleanValue()) {
            androidx.core.app.d.b(alarmManager, 0, oVar.g.longValue(), pendingIntentA);
        } else {
            androidx.core.app.d.a(alarmManager, 0, oVar.g.longValue(), pendingIntentA);
        }
    }

    public static Object h(Task task) throws Exception {
        return app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a).b(Boolean.TRUE).j(new com.google.android.gms.tasks.a() { // from class: app.notifee.core.u0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task2) {
                return c1.d(task2);
            }
        });
    }

    public static /* synthetic */ void j(Task task) {
        if (task.r()) {
            return;
        }
        Logger.e("NotifeeAlarmManager", "Failed to display notification", task.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Task task) {
        for (c2$b.a.a.a.a.a.r rVar : (List) task.n()) {
            byte[] bArr = rVar.f1936b;
            if (bArr == null || rVar.c == null) {
                Bundle bundleA = c2$b.a.a.a.a.a.l.a(rVar.c);
                NotificationModel notificationModel = new NotificationModel(c2$b.a.a.a.a.a.l.a(bArr));
                if (((int) bundleA.getDouble("type")) == 0) {
                    g(notificationModel, new c2$b.a.a.a.a.a.o(bundleA));
                }
            }
        }
    }

    public void i() {
        new app.notifee.core.database.i(c2$b.a.a.a.a.a.e.a).b(Boolean.TRUE).b(new OnCompleteListener() { // from class: app.notifee.core.d0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.k(task);
            }
        });
    }
}
