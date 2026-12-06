package c2$b.a.a.a.a.a;

import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import app.notifee.core.event.NotificationEvent;
import app.notifee.core.model.NotificationAndroidPressActionModel;
import app.notifee.core.model.NotificationModel;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public static void a(Context context, Intent intent) {
        CharSequence charSequence;
        if (intent.hasExtra("notification")) {
            if (e.a == null) {
                e.a(context.getApplicationContext());
            }
            int intExtra = intent.getIntExtra("notifee_event_type", 0);
            if (intExtra == 0) {
                return;
            }
            if (intExtra != 1) {
                if (intExtra != 2) {
                    return;
                }
                Bundle bundleExtra = intent.getBundleExtra("notification");
                Bundle bundleExtra2 = intent.getBundleExtra("pressAction");
                if (bundleExtra == null || bundleExtra2 == null) {
                    return;
                }
                NotificationModel notificationModel = new NotificationModel(bundleExtra);
                NotificationAndroidPressActionModel notificationAndroidPressActionModelFromBundle = NotificationAndroidPressActionModel.fromBundle(bundleExtra2);
                Bundle bundle = new Bundle();
                bundle.putBundle("pressAction", notificationAndroidPressActionModelFromBundle.toBundle());
                Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                if (resultsFromIntent != null && (charSequence = resultsFromIntent.getCharSequence("app.notifee.core.ReceiverService.REMOTE_INPUT_RECEIVER_KEY")) != null) {
                    bundle.putString("input", charSequence.toString());
                }
                androidx.core.app.l.i(context).b(intent.getIntExtra("notification_id", 0));
                f.a(new NotificationEvent(2, notificationModel, bundle));
                return;
            }
            Bundle bundleExtra3 = intent.getBundleExtra("notification");
            if (bundleExtra3 == null) {
                return;
            }
            NotificationModel notificationModel2 = new NotificationModel(bundleExtra3);
            Bundle bundleExtra4 = intent.getBundleExtra("pressAction");
            NotificationAndroidPressActionModel notificationAndroidPressActionModelFromBundle2 = null;
            Bundle bundle2 = new Bundle();
            if (bundleExtra4 != null) {
                notificationAndroidPressActionModelFromBundle2 = NotificationAndroidPressActionModel.fromBundle(bundleExtra4);
                bundle2.putBundle("pressAction", notificationAndroidPressActionModelFromBundle2.toBundle());
            }
            f.a(new NotificationEvent(1, notificationModel2, bundle2));
            if (notificationAndroidPressActionModelFromBundle2 == null) {
                return;
            }
            String mainComponent = notificationAndroidPressActionModelFromBundle2.getMainComponent();
            f.b(new g(notificationModel2, bundle2));
            if (mainComponent != null) {
                f.b(new i(mainComponent));
            }
        }
    }
}
