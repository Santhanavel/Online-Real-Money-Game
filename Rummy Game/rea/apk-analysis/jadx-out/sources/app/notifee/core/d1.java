package app.notifee.core;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import app.notifee.core.event.NotificationEvent;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationAndroidActionModel;
import app.notifee.core.model.NotificationAndroidModel;
import app.notifee.core.model.NotificationAndroidPressActionModel;
import app.notifee.core.model.NotificationAndroidStyleModel;
import app.notifee.core.model.NotificationModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class d1 {
    public static final ExecutorService a = Executors.newCachedThreadPool();

    public static androidx.core.app.i.e a(NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel) throws Exception {
        Boolean bool = Boolean.FALSE;
        androidx.core.app.i.e eVar = new androidx.core.app.i.e(c2$b.a.a.a.a.a.e.a, notificationAndroidModel.getChannelId());
        Bundle bundle = notificationModel.a.getBundle(Labels.Device.DATA);
        eVar.w(bundle != null ? (Bundle) bundle.clone() : new Bundle());
        eVar.v(ReceiverService.a("app.notifee.core.ReceiverService.DELETE_INTENT", new String[]{"notification"}, notificationModel.toBundle()));
        if (c2$b.a.a.a.a.a.e.a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) {
            eVar.p(ReceiverService.a("app.notifee.core.ReceiverService.PRESS_INTENT", new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidModel.getPressAction()));
        } else {
            eVar.p(c2$b.a.a.a.a.a.j.a(notificationModel.b().intValue(), notificationAndroidModel.getPressAction(), 1, new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidModel.getPressAction()));
        }
        if (notificationModel.a.getString("title") != null) {
            eVar.r(androidx.core.e.b.a(notificationModel.a.getString("title"), 0));
        }
        if (notificationModel.a.getString("subtitle") != null) {
            eVar.S(androidx.core.e.b.a(notificationModel.a.getString("subtitle"), 0));
        }
        if (notificationModel.a.getString("body") != null) {
            eVar.q(androidx.core.e.b.a(notificationModel.a.getString("body"), 0));
        }
        if (notificationAndroidModel.getBadgeIconType() != null) {
            eVar.j(notificationAndroidModel.getBadgeIconType().intValue());
        }
        if (notificationAndroidModel.getCategory() != null) {
            eVar.k(notificationAndroidModel.getCategory());
        }
        if (notificationAndroidModel.getColor() != null) {
            eVar.n(notificationAndroidModel.getColor().intValue());
        }
        eVar.o(notificationAndroidModel.getColorized().booleanValue());
        if (Build.VERSION.SDK_INT >= 24) {
            eVar.m(notificationAndroidModel.getChronometerCountDown().booleanValue());
        }
        if (notificationAndroidModel.getGroup() != null) {
            eVar.z(notificationAndroidModel.getGroup());
        }
        eVar.A(notificationAndroidModel.getGroupAlertBehaviour());
        eVar.B(notificationAndroidModel.getGroupSummary().booleanValue());
        if (notificationAndroidModel.getInputHistory() != null) {
            eVar.K(notificationAndroidModel.getInputHistory());
        }
        if (notificationAndroidModel.getLights() != null) {
            ArrayList<Integer> lights = notificationAndroidModel.getLights();
            eVar.D(lights.get(0).intValue(), lights.get(1).intValue(), lights.get(2).intValue());
        }
        eVar.E(notificationAndroidModel.getLocalOnly().booleanValue());
        if (notificationAndroidModel.getNumber() != null) {
            eVar.F(notificationAndroidModel.getNumber().intValue());
        }
        if (notificationAndroidModel.getSound() != null) {
            Uri uriE = c2$b.a.a.a.a.a.n.e(notificationAndroidModel.getSound());
            if (uriE != null) {
                bool = Boolean.TRUE;
                eVar.Q(uriE);
            } else {
                Logger.w("NotificationManager", "Unable to retrieve sound for notification, sound was specified as: " + notificationAndroidModel.getSound());
            }
        }
        eVar.u(notificationAndroidModel.getDefaults(bool).intValue());
        eVar.G(notificationAndroidModel.getOngoing().booleanValue());
        eVar.H(notificationAndroidModel.getOnlyAlertOnce().booleanValue());
        eVar.I(notificationAndroidModel.getPriority());
        NotificationAndroidModel.a progress = notificationAndroidModel.getProgress();
        if (progress != null) {
            eVar.J(progress.a, progress.f1903b, progress.c);
        }
        if (notificationAndroidModel.getShortcutId() != null) {
            eVar.L(notificationAndroidModel.getShortcutId());
        }
        eVar.M(notificationAndroidModel.getShowTimestamp().booleanValue());
        Integer smallIcon = notificationAndroidModel.getSmallIcon();
        if (smallIcon != null) {
            Integer smallIconLevel = notificationAndroidModel.getSmallIconLevel();
            if (smallIconLevel != null) {
                eVar.O(smallIcon.intValue(), smallIconLevel.intValue());
            } else {
                eVar.N(smallIcon.intValue());
            }
        }
        if (notificationAndroidModel.getSortKey() != null) {
            eVar.P(notificationAndroidModel.getSortKey());
        }
        if (notificationAndroidModel.getTicker() != null) {
            eVar.T(notificationAndroidModel.getTicker());
        }
        if (notificationAndroidModel.getTimeoutAfter() != null) {
            eVar.U(notificationAndroidModel.getTimeoutAfter().longValue());
        }
        eVar.V(notificationAndroidModel.getShowChronometer().booleanValue());
        long[] vibrationPattern = notificationAndroidModel.getVibrationPattern();
        if (vibrationPattern.length > 0) {
            eVar.W(vibrationPattern);
        }
        eVar.X(notificationAndroidModel.getVisibility());
        long timestamp = notificationAndroidModel.getTimestamp();
        if (timestamp > -1) {
            eVar.Y(timestamp);
        }
        eVar.i(notificationAndroidModel.getAutoCancel().booleanValue());
        return eVar;
    }

    public static androidx.core.app.i.e b(NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel, Task task) throws Exception {
        androidx.core.app.i.e eVar = (androidx.core.app.i.e) task.n();
        if (notificationAndroidModel.hasFullScreenAction().booleanValue()) {
            NotificationAndroidPressActionModel fullScreenAction = notificationAndroidModel.getFullScreenAction();
            String launchActivity = fullScreenAction.getLaunchActivity();
            Class<?> clsA = c2$b.a.a.a.a.a.h.a(launchActivity);
            if (clsA == null) {
                Logger.e("NotificationManager", String.format("Launch Activity for full-screen action does not exist ('%s').", launchActivity));
                return eVar;
            }
            Intent intent = new Intent(c2$b.a.a.a.a.a.e.a, clsA);
            if (fullScreenAction.getLaunchActivityFlags() != -1) {
                intent.addFlags(fullScreenAction.getLaunchActivityFlags());
            }
            if (fullScreenAction.getMainComponent() != null) {
                intent.putExtra("mainComponent", fullScreenAction.getMainComponent());
                intent.putExtra("notification", notificationModel.toBundle());
                c2$b.a.a.a.a.a.f.b(new c2$b.a.a.a.a.a.i(fullScreenAction.getMainComponent()));
            }
            eVar.y(PendingIntent.getActivity(c2$b.a.a.a.a.a.e.a, notificationModel.b().intValue(), intent, 167772160), true);
        }
        return eVar;
    }

    public static androidx.core.app.i.e c(NotificationAndroidModel notificationAndroidModel, Task task) throws Exception {
        Bitmap bitmapCreateBitmap;
        Rect rect;
        float f;
        Rect rect2;
        androidx.core.app.i.e eVar = (androidx.core.app.i.e) task.n();
        if (notificationAndroidModel.hasLargeIcon().booleanValue()) {
            String largeIcon = notificationAndroidModel.getLargeIcon();
            Bitmap bitmap = null;
            try {
                bitmap = (Bitmap) com.google.android.gms.tasks.h.b(c2$b.a.a.a.a.a.n.b(largeIcon), 10L, TimeUnit.SECONDS);
            } catch (TimeoutException e2) {
                Logger.e("NotificationManager", "Timeout occurred whilst trying to retrieve a largeIcon image: " + largeIcon, (Exception) e2);
            } catch (Exception e3) {
                Logger.e("NotificationManager", "An error occurred whilst trying to retrieve a largeIcon image: " + largeIcon, e3);
            }
            if (bitmap != null) {
                if (notificationAndroidModel.getCircularLargeIcon().booleanValue()) {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > height) {
                        bitmapCreateBitmap = Bitmap.createBitmap(height, height, Bitmap.Config.ARGB_8888);
                        int i = (width - height) / 2;
                        rect = new Rect(i, 0, i + height, height);
                        rect2 = new Rect(0, 0, height, height);
                        f = height / 2;
                    } else {
                        bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
                        int i2 = (height - width) / 2;
                        rect = new Rect(0, i2, width, i2 + width);
                        f = width / 2;
                        rect2 = new Rect(0, 0, width, width);
                    }
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    canvas.drawARGB(0, 0, 0, 0);
                    paint.setColor(-65536);
                    canvas.drawCircle(f, f, f, paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmap, rect, rect2, paint);
                    bitmap = bitmapCreateBitmap;
                }
                eVar.C(bitmap);
            }
        }
        return eVar;
    }

    public static Task<List<Bundle>> d() {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: app.notifee.core.i0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d1.w();
            }
        });
    }

    public static Task<Void> e(final int i) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: app.notifee.core.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d1.v(i);
            }
        }).k(a, new com.google.android.gms.tasks.a() { // from class: app.notifee.core.o0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.k(i, task);
            }
        });
    }

    public static Task<Void> f(final int i, final List<String> list, final String str) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: app.notifee.core.g0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d1.j(list, i, str);
            }
        }).j(new com.google.android.gms.tasks.a() { // from class: app.notifee.core.f0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.l(i, list, task);
            }
        });
    }

    public static Task g(androidx.work.d dVar, androidx.concurrent.futures.b.a aVar, Task task) throws Exception {
        byte[] bArrJ;
        c2$b.a.a.a.a.a.r rVar = (c2$b.a.a.a.a.a.r) task.n();
        if (rVar == null || (bArrJ = rVar.f1936b) == null) {
            bArrJ = dVar.j("notification");
            if (bArrJ == null) {
                Logger.w("NotificationManager", "Attempted to handle doScheduledWork but no notification data was found.");
                aVar.b(ListenableWorker.a.c());
                return null;
            }
            Logger.w("NotificationManager", "The trigger notification was created using an older version, please consider recreating the notification.");
        }
        NotificationModel notificationModel = new NotificationModel(c2$b.a.a.a.a.a.l.a(bArrJ));
        byte[] bArr = rVar.c;
        return u(notificationModel, bArr != null ? c2$b.a.a.a.a.a.l.a(bArr) : null);
    }

    public static Task<androidx.core.app.i.e> h(final NotificationModel notificationModel) {
        final NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
        Callable callable = new Callable() { // from class: app.notifee.core.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d1.a(notificationAndroidModelA, notificationModel);
            }
        };
        com.google.android.gms.tasks.a aVar = new com.google.android.gms.tasks.a() { // from class: app.notifee.core.t0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.c(notificationAndroidModelA, task);
            }
        };
        com.google.android.gms.tasks.a aVar2 = new com.google.android.gms.tasks.a() { // from class: app.notifee.core.k
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.b(notificationAndroidModelA, notificationModel, task);
            }
        };
        com.google.android.gms.tasks.a aVar3 = new com.google.android.gms.tasks.a() { // from class: app.notifee.core.n
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.s(notificationAndroidModelA, notificationModel, task);
            }
        };
        com.google.android.gms.tasks.a aVar4 = new com.google.android.gms.tasks.a() { // from class: app.notifee.core.s0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.t(notificationAndroidModelA, task);
            }
        };
        ExecutorService executorService = a;
        return com.google.android.gms.tasks.h.d(executorService, callable).k(executorService, aVar).k(executorService, aVar3).k(executorService, aVar4).k(executorService, aVar2);
    }

    public static Task<Void> i(final NotificationModel notificationModel, final Bundle bundle) {
        return com.google.android.gms.tasks.h.d(a, new Callable() { // from class: app.notifee.core.n0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return d1.m(bundle, notificationModel);
            }
        });
    }

    public static Object j(List list, int i, String str) throws Exception {
        androidx.work.t tVarJ = androidx.work.t.j(c2$b.a.a.a.a.a.e.a);
        androidx.core.app.l lVarI = androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a);
        Iterator it = list.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                return null;
            }
            String str2 = (String) it.next();
            Logger.i("NotificationManager", "Removing notification with id " + str2);
            if (i != 2) {
                if (str != null && str2.equals("0")) {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(str2));
                    } catch (Exception unused) {
                        Logger.e("NotificationManager", "cancelAllNotificationsWithIds -> Failed to parse id as integer  " + str2);
                    }
                    if (numValueOf != null) {
                        lVarI.c(str, numValueOf.intValue());
                    }
                }
                lVarI.c(str, str2.hashCode());
            }
            if (i != 1) {
                Logger.i("NotificationManager", "Removing notification with id " + str2);
                tVarJ.d("trigger:" + str2);
                tVarJ.l();
                PendingIntent pendingIntentA = c1.a(str2);
                AlarmManager alarmManager = (AlarmManager) c2$b.a.a.a.a.a.e.a.getSystemService("alarm");
                if (pendingIntentA != null) {
                    alarmManager.cancel(pendingIntentA);
                }
            }
        }
    }

    public static Void k(int i, Task task) throws Exception {
        if (i != 2 && i != 0) {
            return null;
        }
        c1.b();
        app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a).c();
        return null;
    }

    public static Void l(int i, List list, Task task) throws Exception {
        if (i == 1) {
            return null;
        }
        app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a).e(list);
        return null;
    }

    public static Void m(Bundle bundle, NotificationModel notificationModel) throws Exception {
        int i = (int) bundle.getDouble("type");
        if (i == 0) {
            c2$b.a.a.a.a.a.o oVar = new c2$b.a.a.a.a.a.o(bundle);
            String str = "trigger:" + notificationModel.c();
            long jRound = 0;
            if (oVar.a.containsKey(PaymentConstants.TIMESTAMP)) {
                long j = (long) oVar.a.getDouble(PaymentConstants.TIMESTAMP);
                if (j > 0) {
                    jRound = Math.round((j - System.currentTimeMillis()) / 1000);
                }
            }
            int i2 = oVar.f1932b;
            androidx.work.d.a aVar = new androidx.work.d.a();
            aVar.g("workType", "app.notifee.core.NotificationManager.TRIGGER");
            aVar.g("id", notificationModel.c());
            Boolean bool = oVar.d;
            app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a);
            app.notifee.core.database.i.f1892b.f(new c2$b.a.a.a.a.a.r(notificationModel.c(), c2$b.a.a.a.a.a.l.b(notificationModel.toBundle()), c2$b.a.a.a.a.a.l.b(bundle), bool));
            if (bool.booleanValue()) {
                c1.g(notificationModel, oVar);
            } else {
                androidx.work.t tVarJ = androidx.work.t.j(c2$b.a.a.a.a.a.e.a);
                if (i2 == -1) {
                    androidx.work.n.a aVar2 = new androidx.work.n.a(Worker.class);
                    aVar2.a("app.notifee.core.NotificationManager.TRIGGER");
                    aVar2.a(str);
                    aVar.g("workRequestType", "OneTime");
                    aVar2.g(aVar.a());
                    aVar2.f(jRound, TimeUnit.SECONDS);
                    tVarJ.h(str, ExistingWorkPolicy.REPLACE, aVar2.b());
                } else {
                    androidx.work.p.a aVar3 = new androidx.work.p.a(Worker.class, oVar.f1932b, oVar.c);
                    aVar3.a("app.notifee.core.NotificationManager.TRIGGER");
                    aVar3.a(str);
                    aVar3.f(jRound, TimeUnit.SECONDS);
                    aVar.g("workRequestType", "Periodic");
                    aVar3.g(aVar.a());
                    tVarJ.g(str, ExistingPeriodicWorkPolicy.REPLACE, aVar3.b());
                }
            }
        } else if (i == 1) {
            String str2 = "trigger:" + notificationModel.c();
            androidx.work.t tVarJ2 = androidx.work.t.j(c2$b.a.a.a.a.a.e.a);
            androidx.work.d.a aVar4 = new androidx.work.d.a();
            aVar4.g("workType", "app.notifee.core.NotificationManager.TRIGGER");
            aVar4.g("workRequestType", "Periodic");
            aVar4.g("id", notificationModel.c());
            app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a);
            app.notifee.core.database.i.f1892b.f(new c2$b.a.a.a.a.a.r(notificationModel.c(), c2$b.a.a.a.a.a.l.b(notificationModel.toBundle()), c2$b.a.a.a.a.a.l.b(bundle), Boolean.FALSE));
            long jIntValue = bundle.containsKey("interval") ? Double.valueOf(bundle.getDouble("interval")).intValue() : -1;
            TimeUnit timeUnitValueOf = TimeUnit.SECONDS;
            if (bundle.containsKey("timeUnit")) {
                String string = bundle.getString("timeUnit");
                try {
                    timeUnitValueOf = TimeUnit.valueOf(string);
                } catch (IllegalArgumentException e2) {
                    Logger.e("IntervalTriggerModel", "An error occurred whilst trying to convert interval time unit: " + string, (Exception) e2);
                }
            }
            androidx.work.p.a aVar5 = new androidx.work.p.a(Worker.class, jIntValue, timeUnitValueOf);
            aVar5.a("app.notifee.core.NotificationManager.TRIGGER");
            aVar5.a(str2);
            aVar5.g(aVar4.a());
            tVarJ2.g(str2, ExistingPeriodicWorkPolicy.REPLACE, aVar5.b());
        }
        c2$b.a.a.a.a.a.f.a(new NotificationEvent(7, notificationModel));
        return null;
    }

    public static Void n(NotificationModel notificationModel, Bundle bundle, Task task) throws Exception {
        androidx.core.app.i.e eVar = (androidx.core.app.i.e) task.n();
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("notifee.notification", notificationModel.toBundle());
        if (bundle != null) {
            bundle2.putBundle("notifee.trigger", bundle);
        }
        eVar.c(bundle2);
        Notification notificationD = eVar.d();
        int iIntValue = notificationModel.b().intValue();
        NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
        if (notificationAndroidModelA.getAsForegroundService().booleanValue()) {
            Bundle bundle3 = notificationModel.toBundle();
            String str = ForegroundService.a;
            Intent intent = new Intent(c2$b.a.a.a.a.a.e.a, (Class<?>) ForegroundService.class);
            intent.setAction("app.notifee.core.ForegroundService.START");
            intent.putExtra("hashCode", iIntValue);
            intent.putExtra("notification", notificationD);
            intent.putExtra("notificationBundle", bundle3);
            if (Build.VERSION.SDK_INT >= 26) {
                c2$b.a.a.a.a.a.e.a.startForegroundService(intent);
            } else {
                c2$b.a.a.a.a.a.e.a.startService(intent);
            }
        } else {
            androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).p(notificationAndroidModelA.getTag(), iIntValue, notificationD);
        }
        c2$b.a.a.a.a.a.f.a(new NotificationEvent(3, notificationModel));
        return null;
    }

    public static void o(androidx.concurrent.futures.b.a aVar, androidx.work.d dVar, String str, Task task) {
        aVar.b(ListenableWorker.a.c());
        if (!task.r()) {
            Logger.e("NotificationManager", "Failed to display notification", task.m());
            return;
        }
        String strM = dVar.m("workRequestType");
        if (strM == null || !strM.equals("OneTime")) {
            return;
        }
        app.notifee.core.database.i.a(c2$b.a.a.a.a.a.e.a).d(str);
    }

    public static void p(final androidx.work.d dVar, final androidx.concurrent.futures.b.a<ListenableWorker.a> aVar) {
        final String strM = dVar.m("id");
        app.notifee.core.database.i iVar = new app.notifee.core.database.i(c2$b.a.a.a.a.a.e.a);
        iVar.h(strM).l(a, new com.google.android.gms.tasks.a() { // from class: app.notifee.core.y
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.g(dVar, aVar, task);
            }
        }).b(new OnCompleteListener() { // from class: app.notifee.core.y0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                d1.o(aVar, dVar, strM, task);
            }
        });
    }

    public static void q(final MethodCallResult<List<String>> methodCallResult) {
        new app.notifee.core.database.i(c2$b.a.a.a.a.a.e.a).g().b(new OnCompleteListener() { // from class: app.notifee.core.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                d1.r(methodCallResult, task);
            }
        });
    }

    public static void r(MethodCallResult methodCallResult, Task task) {
        ArrayList arrayList = new ArrayList();
        if (!task.r()) {
            methodCallResult.onComplete(task.m(), null);
            return;
        }
        Iterator it = ((List) task.n()).iterator();
        while (it.hasNext()) {
            arrayList.add(((c2$b.a.a.a.a.a.r) it.next()).a);
        }
        methodCallResult.onComplete(null, arrayList);
    }

    public static androidx.core.app.i.e s(NotificationAndroidModel notificationAndroidModel, NotificationModel notificationModel, Task task) throws Exception {
        Bitmap bitmap;
        androidx.core.app.i.e eVar = (androidx.core.app.i.e) task.n();
        ArrayList<NotificationAndroidActionModel> actions = notificationAndroidModel.getActions();
        if (actions == null) {
            return eVar;
        }
        for (NotificationAndroidActionModel notificationAndroidActionModel : actions) {
            PendingIntent pendingIntentA = (c2$b.a.a.a.a.a.e.a.getApplicationInfo().targetSdkVersion < 31 || Build.VERSION.SDK_INT < 31) ? ReceiverService.a("app.notifee.core.ReceiverService.ACTION_PRESS_INTENT", new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidActionModel.getPressAction().toBundle()) : c2$b.a.a.a.a.a.j.a(notificationModel.b().intValue(), notificationAndroidActionModel.getPressAction().toBundle(), 2, new String[]{"notification", "pressAction"}, notificationModel.toBundle(), notificationAndroidActionModel.getPressAction().toBundle());
            String icon = notificationAndroidActionModel.getIcon();
            if (icon != null) {
                try {
                    bitmap = (Bitmap) com.google.android.gms.tasks.h.b(c2$b.a.a.a.a.a.n.b(notificationAndroidActionModel.getIcon()), 10L, TimeUnit.SECONDS);
                } catch (TimeoutException e2) {
                    Logger.e("NotificationManager", "Timeout occurred whilst trying to retrieve an action icon: " + icon, (Exception) e2);
                    bitmap = null;
                } catch (Exception e3) {
                    Logger.e("NotificationManager", "An error occurred whilst trying to retrieve an action icon: " + icon, e3);
                    bitmap = null;
                }
            } else {
                bitmap = null;
            }
            androidx.core.app.i.a.C0030a c0030a = new androidx.core.app.i.a.C0030a(bitmap != null ? IconCompat.b(bitmap) : null, androidx.core.e.b.a(notificationAndroidActionModel.getTitle(), 0), pendingIntentA);
            androidx.core.app.n remoteInput = notificationAndroidActionModel.getRemoteInput(c0030a);
            if (remoteInput != null) {
                c0030a.a(remoteInput);
            }
            eVar.b(c0030a.b());
        }
        return eVar;
    }

    public static /* synthetic */ androidx.core.app.i.e t(NotificationAndroidModel notificationAndroidModel, Task task) throws Exception {
        Task<androidx.core.app.i.h> styleTask;
        androidx.core.app.i.h hVar;
        androidx.core.app.i.e eVar = (androidx.core.app.i.e) task.n();
        NotificationAndroidStyleModel style = notificationAndroidModel.getStyle();
        if (style != null && (styleTask = style.getStyleTask(a)) != null && (hVar = (androidx.core.app.i.h) com.google.android.gms.tasks.h.a(styleTask)) != null) {
            eVar.R(hVar);
        }
        return eVar;
    }

    public static Task<Void> u(final NotificationModel notificationModel, final Bundle bundle) {
        return h(notificationModel).k(a, new com.google.android.gms.tasks.a() { // from class: app.notifee.core.l0
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return d1.n(notificationModel, bundle, task);
            }
        });
    }

    public static Object v(int i) throws Exception {
        androidx.core.app.l lVarI = androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a);
        if (i == 1 || i == 0) {
            lVarI.d();
        }
        if (i != 2 && i != 0) {
            return null;
        }
        androidx.work.t tVarJ = androidx.work.t.j(c2$b.a.a.a.a.a.e.a);
        tVarJ.c("app.notifee.core.NotificationManager.TRIGGER");
        tVarJ.l();
        return null;
    }

    public static List w() throws Exception {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            return arrayList;
        }
        for (StatusBarNotification statusBarNotification : ((NotificationManager) c2$b.a.a.a.a.a.e.a.getSystemService("notification")).getActiveNotifications()) {
            Notification notification = statusBarNotification.getNotification();
            Bundle bundle = notification.extras;
            Bundle bundle2 = new Bundle();
            Bundle bundle3 = bundle.getBundle("notifee.notification");
            Bundle bundle4 = bundle.getBundle("notifee.trigger");
            if (bundle3 == null) {
                bundle3 = new Bundle();
                bundle3.putString("id", "" + statusBarNotification.getId());
                Object obj = bundle.get("android.title");
                if (obj != null) {
                    bundle3.putString("title", obj.toString());
                }
                Object obj2 = bundle.get("android.text");
                if (obj2 != null) {
                    bundle3.putString("body", obj2.toString());
                }
                Object obj3 = bundle.get("android.subText");
                if (obj3 != null) {
                    bundle3.putString("subtitle", obj3.toString());
                }
                Bundle bundle5 = new Bundle();
                if (Build.VERSION.SDK_INT >= 26) {
                    bundle5.putString("channelId", notification.getChannelId());
                }
                bundle5.putString("tag", statusBarNotification.getTag());
                bundle5.putString("group", notification.getGroup());
                bundle3.putBundle(PaymentConstants.SubCategory.LifeCycle.ANDROID, bundle5);
                bundle2.putString("id", "" + statusBarNotification.getId());
            } else {
                bundle2.putString("id", "" + bundle3.get("id"));
            }
            if (bundle4 != null) {
                bundle2.putBundle("trigger", bundle4);
            }
            bundle2.putBundle("notification", bundle3);
            bundle2.putString("date", "" + statusBarNotification.getPostTime());
            arrayList.add(bundle2);
        }
        return arrayList;
    }

    public static void x(final MethodCallResult<List<Bundle>> methodCallResult) {
        new app.notifee.core.database.i(c2$b.a.a.a.a.a.e.a).g().b(new OnCompleteListener() { // from class: app.notifee.core.r
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                d1.y(methodCallResult, task);
            }
        });
    }

    public static void y(MethodCallResult methodCallResult, Task task) {
        ArrayList arrayList = new ArrayList();
        if (!task.r()) {
            methodCallResult.onComplete(task.m(), arrayList);
            return;
        }
        for (c2$b.a.a.a.a.a.r rVar : (List) task.n()) {
            Bundle bundle = new Bundle();
            bundle.putBundle("notification", c2$b.a.a.a.a.a.l.a(rVar.f1936b));
            bundle.putBundle("trigger", c2$b.a.a.a.a.a.l.a(rVar.c));
            arrayList.add(bundle);
        }
        methodCallResult.onComplete(null, arrayList);
    }
}
