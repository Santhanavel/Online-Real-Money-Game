package app.notifee.core;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import app.notifee.core.event.NotificationEvent;
import app.notifee.core.model.NotificationAndroidModel;
import app.notifee.core.model.NotificationAndroidPressActionModel;
import app.notifee.core.model.NotificationModel;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ReceiverService extends Service {
    public static final AtomicInteger a = new AtomicInteger(0);

    public static PendingIntent a(String str, String[] strArr, Bundle... bundleArr) {
        Context context = c2$b.a.a.a.a.a.e.a;
        Intent intent = new Intent(context, (Class<?>) ReceiverService.class);
        intent.setAction(str);
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (i <= bundleArr.length - 1) {
                intent.putExtra(str2, bundleArr[i]);
            } else {
                intent.putExtra(str2, (String) null);
            }
        }
        return PendingIntent.getService(context, a.getAndIncrement(), intent, 167772160);
    }

    public final void b(c2$b.a.a.a.a.a.g gVar, String str, String str2, int i) {
        Class<?> clsA = c2$b.a.a.a.a.a.h.a(str);
        if (clsA == null) {
            Logger.e("ReceiverService", "Failed to get launch activity");
            return;
        }
        Intent intent = new Intent(getApplicationContext(), clsA);
        if (i != -1) {
            intent.addFlags(i);
        }
        if (str2 != null) {
            intent.putExtra("mainComponent", str2);
        }
        try {
            PendingIntent.getActivity(getApplicationContext(), gVar.a.b().intValue(), intent, 167772160).send();
            c2$b.a.a.a.a.a.f.b(gVar);
            if (str2 != null) {
                c2$b.a.a.a.a.a.f.b(new c2$b.a.a.a.a.a.i(str2));
            }
        } catch (Exception e2) {
            Logger.e("ReceiverService", "Failed to send PendingIntent from launchPendingIntentActivity for notification " + gVar.a.c(), e2);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        CharSequence charSequence;
        Bundle bundleExtra;
        String action = intent.getAction();
        if (action == null) {
            return 2;
        }
        byte b2 = -1;
        int iHashCode = action.hashCode();
        if (iHashCode != -2049703147) {
            if (iHashCode != -2034314204) {
                if (iHashCode == -1961135292 && action.equals("app.notifee.core.ReceiverService.PRESS_INTENT")) {
                    b2 = 2;
                }
            } else if (action.equals("app.notifee.core.ReceiverService.DELETE_INTENT")) {
                b2 = 1;
            }
        } else if (action.equals("app.notifee.core.ReceiverService.ACTION_PRESS_INTENT")) {
            b2 = 0;
        }
        if (b2 == 0) {
            Bundle bundleExtra2 = intent.getBundleExtra("notification");
            Bundle bundleExtra3 = intent.getBundleExtra("pressAction");
            if (bundleExtra2 != null && bundleExtra3 != null) {
                NotificationModel notificationModel = new NotificationModel(bundleExtra2);
                NotificationAndroidModel notificationAndroidModelA = notificationModel.a();
                NotificationAndroidPressActionModel notificationAndroidPressActionModelFromBundle = NotificationAndroidPressActionModel.fromBundle(bundleExtra3);
                Bundle bundle = new Bundle();
                bundle.putBundle("pressAction", notificationAndroidPressActionModelFromBundle.toBundle());
                Bundle bundleK = androidx.core.app.n.k(intent);
                if (bundleK != null && (charSequence = bundleK.getCharSequence("app.notifee.core.ReceiverService.REMOTE_INPUT_RECEIVER_KEY")) != null) {
                    bundle.putString("input", charSequence.toString());
                }
                c2$b.a.a.a.a.a.f.a(new NotificationEvent(2, notificationModel, bundle));
                if (notificationModel.a().getAutoCancel().booleanValue()) {
                    androidx.core.app.l.i(getApplicationContext()).c(notificationAndroidModelA.getTag(), notificationModel.c().hashCode());
                }
                String launchActivity = notificationAndroidPressActionModelFromBundle.getLaunchActivity();
                String mainComponent = notificationAndroidPressActionModelFromBundle.getMainComponent();
                if (launchActivity != null || mainComponent != null) {
                    b(new c2$b.a.a.a.a.a.g(notificationModel, bundle), launchActivity, mainComponent, notificationAndroidPressActionModelFromBundle.getLaunchActivityFlags());
                    if (c2$b.a.a.a.a.a.e.a.getApplicationInfo().targetSdkVersion < 31) {
                        c2$b.a.a.a.a.a.e.a.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                    }
                }
            }
        } else if (b2 == 1) {
            Bundle bundleExtra4 = intent.getBundleExtra("notification");
            if (bundleExtra4 != null) {
                c2$b.a.a.a.a.a.f.a(new NotificationEvent(0, new NotificationModel(bundleExtra4)));
            }
        } else if (b2 == 2 && (bundleExtra = intent.getBundleExtra("notification")) != null) {
            NotificationModel notificationModel2 = new NotificationModel(bundleExtra);
            Bundle bundleExtra5 = intent.getBundleExtra("pressAction");
            NotificationAndroidPressActionModel notificationAndroidPressActionModelFromBundle2 = null;
            Bundle bundle2 = new Bundle();
            if (bundleExtra5 != null) {
                notificationAndroidPressActionModelFromBundle2 = NotificationAndroidPressActionModel.fromBundle(bundleExtra5);
                bundle2.putBundle("pressAction", notificationAndroidPressActionModelFromBundle2.toBundle());
            }
            c2$b.a.a.a.a.a.f.a(new NotificationEvent(1, notificationModel2, bundle2));
            if (notificationAndroidPressActionModelFromBundle2 != null) {
                String launchActivity2 = notificationAndroidPressActionModelFromBundle2.getLaunchActivity();
                String mainComponent2 = notificationAndroidPressActionModelFromBundle2.getMainComponent();
                if (launchActivity2 != null || mainComponent2 != null) {
                    b(new c2$b.a.a.a.a.a.g(notificationModel2, bundle2), launchActivity2, mainComponent2, notificationAndroidPressActionModelFromBundle2.getLaunchActivityFlags());
                }
            }
        }
        return 2;
    }
}
