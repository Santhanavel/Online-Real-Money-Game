package app.notifee.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class Notifee {
    public static Notifee a;

    public static /* synthetic */ void b(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Void) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void c(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Void) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    @KeepForSdk
    public static void configure(NotifeeConfig notifeeConfig) {
        synchronized (Notifee.class) {
            if (a == null) {
                synchronized (Notifee.class) {
                    if (a == null) {
                        a = new Notifee();
                        EventSubscriber.register(notifeeConfig.a);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void d(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Void) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void e(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Void) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void f(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Void) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void g(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Void) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    @KeepForSdk
    public static Context getContext() {
        return c2$b.a.a.a.a.a.e.a;
    }

    @KeepForSdk
    public static Notifee getInstance() {
        return a;
    }

    public static /* synthetic */ void h(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, null);
        } else {
            Logger.e("API", "createTriggerNotification", task.m());
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void i(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, null);
        } else {
            Logger.e("API", "displayNotification", task.m());
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void j(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Bundle) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void k(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Bundle) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void l(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (List) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void m(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (List) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void n(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (List) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void o(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Boolean) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    public static /* synthetic */ void p(MethodCallResult methodCallResult, Task task) {
        if (task.r()) {
            methodCallResult.onComplete(null, (Boolean) task.n());
        } else {
            methodCallResult.onComplete(task.m(), null);
        }
    }

    @KeepForSdk
    public void cancelAllNotifications(int i, final MethodCallResult<Void> methodCallResult) {
        d1.e(i).b(new OnCompleteListener() { // from class: app.notifee.core.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.b(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void cancelAllNotificationsWithIds(int i, List<String> list, String str, final MethodCallResult<Void> methodCallResult) {
        d1.f(i, list, str).b(new OnCompleteListener() { // from class: app.notifee.core.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.c(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void createChannel(Bundle bundle, final MethodCallResult<Void> methodCallResult) {
        b1.g(new c2$b.a.a.a.a.a.c(bundle)).b(new OnCompleteListener() { // from class: app.notifee.core.w
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.d(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void createChannelGroup(Bundle bundle, final MethodCallResult<Void> methodCallResult) {
        b1.f(new c2$b.a.a.a.a.a.b(bundle)).b(new OnCompleteListener() { // from class: app.notifee.core.u
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.e(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void createChannelGroups(List<Bundle> list, final MethodCallResult<Void> methodCallResult) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new c2$b.a.a.a.a.a.b(it.next()));
        }
        b1.e(arrayList).b(new OnCompleteListener() { // from class: app.notifee.core.q0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.f(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void createChannels(List<Bundle> list, final MethodCallResult<Void> methodCallResult) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new c2$b.a.a.a.a.a.c(it.next()));
        }
        b1.j(arrayList).b(new OnCompleteListener() { // from class: app.notifee.core.q
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.g(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void createTriggerNotification(Bundle bundle, Bundle bundle2, final MethodCallResult<Void> methodCallResult) {
        d1.i(new NotificationModel(bundle), bundle2).b(new OnCompleteListener() { // from class: app.notifee.core.r0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.h(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void deleteChannel(String str, MethodCallResult<Void> methodCallResult) {
        ExecutorService executorService = b1.a;
        androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).g(str);
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void deleteChannelGroup(String str, MethodCallResult<Void> methodCallResult) {
        ExecutorService executorService = b1.a;
        androidx.core.app.l.i(c2$b.a.a.a.a.a.e.a).h(str);
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void displayNotification(Bundle bundle, final MethodCallResult<Void> methodCallResult) {
        d1.u(new NotificationModel(bundle), null).b(new OnCompleteListener() { // from class: app.notifee.core.b0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.i(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void getChannel(String str, final MethodCallResult<Bundle> methodCallResult) {
        b1.d(str).b(new OnCompleteListener() { // from class: app.notifee.core.a
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.j(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void getChannelGroup(String str, final MethodCallResult<Bundle> methodCallResult) {
        b1.i(str).b(new OnCompleteListener() { // from class: app.notifee.core.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.k(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void getChannelGroups(final MethodCallResult<List<Bundle>> methodCallResult) {
        b1.c().b(new OnCompleteListener() { // from class: app.notifee.core.v
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.l(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void getChannels(final MethodCallResult<List<Bundle>> methodCallResult) {
        b1.h().b(new OnCompleteListener() { // from class: app.notifee.core.s
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.m(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void getDisplayedNotifications(final MethodCallResult<List<Bundle>> methodCallResult) {
        d1.d().b(new OnCompleteListener() { // from class: app.notifee.core.x0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.n(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void getInitialNotification(Activity activity, MethodCallResult<Bundle> methodCallResult) {
        c2$b.a.a.a.a.a.g gVar = (c2$b.a.a.a.a.a.g) c2$b.a.a.a.a.a.f.f1929b.a.q(c2$b.a.a.a.a.a.g.class);
        Bundle bundle = new Bundle();
        if (gVar != null) {
            bundle.putAll(gVar.f1930b);
            bundle.putBundle("notification", gVar.a.toBundle());
            methodCallResult.onComplete(null, bundle);
            return;
        }
        if (activity != null) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null && intent.getExtras() != null && intent.hasExtra("notification")) {
                    bundle.putBundle("notification", intent.getBundleExtra("notification"));
                    methodCallResult.onComplete(null, bundle);
                    return;
                }
            } catch (Exception e2) {
                Logger.e("API", "getInitialNotification", e2);
            }
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public String getMainComponent(String str) {
        c2$b.a.a.a.a.a.i iVar = (c2$b.a.a.a.a.a.i) c2$b.a.a.a.a.a.f.f1929b.a.q(c2$b.a.a.a.a.a.i.class);
        return iVar == null ? str : iVar.a;
    }

    @KeepForSdk
    public void getPowerManagerInfo(MethodCallResult<Bundle> methodCallResult) {
        String strB = c2$b.a.a.a.a.a.h.b(c2$b.a.a.a.a.a.m.a(c2$b.a.a.a.a.a.e.a));
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        Bundle bundle = new Bundle();
        bundle.putString("manufacturer", str);
        bundle.putString("model", str2);
        bundle.putString(Constants.VERSION, str3);
        bundle.putString("activity", strB);
        methodCallResult.onComplete(null, bundle);
    }

    @KeepForSdk
    public void getTriggerNotificationIds(MethodCallResult<List<String>> methodCallResult) {
        d1.q(methodCallResult);
    }

    @KeepForSdk
    public void getTriggerNotifications(MethodCallResult<List<Bundle>> methodCallResult) {
        d1.x(methodCallResult);
    }

    @KeepForSdk
    public void isBatteryOptimizationEnabled(MethodCallResult<Boolean> methodCallResult) {
        Context context = c2$b.a.a.a.a.a.e.a;
        methodCallResult.onComplete(null, Build.VERSION.SDK_INT < 23 ? Boolean.FALSE : Boolean.valueOf(!((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName())));
    }

    @KeepForSdk
    public void isChannelBlocked(String str, final MethodCallResult<Boolean> methodCallResult) {
        b1.m(str).b(new OnCompleteListener() { // from class: app.notifee.core.a1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.o(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void isChannelCreated(String str, final MethodCallResult<Boolean> methodCallResult) {
        b1.p(str).b(new OnCompleteListener() { // from class: app.notifee.core.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                Notifee.p(methodCallResult, task);
            }
        });
    }

    @KeepForSdk
    public void openBatteryOptimizationSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
                intent.setFlags(268435456);
                if (activity != null) {
                    if (Boolean.valueOf(c2$b.a.a.a.a.a.h.d(c2$b.a.a.a.a.a.e.a, intent)).booleanValue()) {
                        c2$b.a.a.a.a.a.h.c(activity, intent);
                    } else {
                        Logger.d("PowerManagerUtils", "battery optimization settings is not available on device");
                    }
                }
            } catch (Exception e2) {
                Logger.e("PowerManagerUtils", "An error occurred whilst trying to open battery optimization settings", e2);
            }
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openNotificationSettings(String str, Activity activity, MethodCallResult<Void> methodCallResult) {
        final Intent intent;
        if (getContext() == null || activity == null) {
            Logger.d("openNotificationSettings", "attempted to start activity but no current activity or context was available.");
            methodCallResult.onComplete(null, null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (str != null) {
                intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.CHANNEL_ID", str);
            } else {
                intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            }
            intent.putExtra("android.provider.extra.APP_PACKAGE", getContext().getPackageName());
        } else {
            intent = new Intent("android.settings.APPLICATION_SETTINGS");
        }
        intent.setFlags(268435456);
        activity.runOnUiThread(new Runnable() { // from class: app.notifee.core.c
            @Override // java.lang.Runnable
            public final void run() {
                Notifee.getContext().startActivity(intent);
            }
        });
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void openPowerManagerSettings(Activity activity, MethodCallResult<Void> methodCallResult) {
        Intent intentA;
        synchronized (c2$b.a.a.a.a.a.m.class) {
            intentA = c2$b.a.a.a.a.a.m.a;
        }
        if (intentA == null) {
            intentA = c2$b.a.a.a.a.a.m.a(c2$b.a.a.a.a.a.e.a);
        }
        if (intentA != null) {
            try {
                intentA.setFlags(268435456);
                c2$b.a.a.a.a.a.h.c(activity, intentA);
            } catch (Exception e2) {
                Logger.e("PowerManagerUtils", "Unable to start activity: " + c2$b.a.a.a.a.a.h.b(intentA), e2);
            }
        } else {
            Logger.w("PowerManagerUtils", "Unable to find an activity to open the device's power manager");
        }
        methodCallResult.onComplete(null, null);
    }

    @KeepForSdk
    public void stopForegroundService(MethodCallResult<Void> methodCallResult) {
        String str = ForegroundService.a;
        Intent intent = new Intent(c2$b.a.a.a.a.a.e.a, (Class<?>) ForegroundService.class);
        intent.setAction("app.notifee.core.ForegroundService.STOP");
        try {
            c2$b.a.a.a.a.a.e.a.startService(intent);
        } catch (IllegalStateException unused) {
            c2$b.a.a.a.a.a.e.a.stopService(intent);
        } catch (Exception e2) {
            Logger.e("ForegroundService", "Unable to stop foreground service", e2);
        }
        methodCallResult.onComplete(null, null);
    }
}
