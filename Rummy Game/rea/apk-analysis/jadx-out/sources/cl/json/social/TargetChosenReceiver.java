package cl.json.social;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.os.Build;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: loaded from: classes.dex */
public class TargetChosenReceiver extends BroadcastReceiver {
    private static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1949b;
    private static TargetChosenReceiver c;
    private static Callback d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Callback f1950e;

    @TargetApi(22)
    public static IntentSender a(ReactContext reactContext) {
        synchronized (a) {
            if (f1949b == null) {
                f1949b = reactContext.getPackageName() + "/" + TargetChosenReceiver.class.getName() + "_ACTION";
            }
            Context applicationContext = reactContext.getApplicationContext();
            if (c != null) {
                applicationContext.unregisterReceiver(c);
            }
            TargetChosenReceiver targetChosenReceiver = new TargetChosenReceiver();
            c = targetChosenReceiver;
            applicationContext.registerReceiver(targetChosenReceiver, new IntentFilter(f1949b));
        }
        Intent intent = new Intent(f1949b);
        intent.setPackage(reactContext.getPackageName());
        intent.setClass(reactContext.getApplicationContext(), TargetChosenReceiver.class);
        intent.putExtra("receiver_token", c.hashCode());
        return PendingIntent.getBroadcast(reactContext, 0, intent, Build.VERSION.SDK_INT >= 23 ? 1409286144 : 1342177280).getIntentSender();
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 22;
    }

    public static void c(Callback callback, Callback callback2) {
        d = callback;
        f1950e = callback2;
    }

    public static void d(boolean z, Object... objArr) {
        if (z) {
            Callback callback = d;
            if (callback != null) {
                callback.invoke(objArr);
            }
        } else {
            Callback callback2 = f1950e;
            if (callback2 != null) {
                callback2.invoke(objArr);
            }
        }
        d = null;
        f1950e = null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        synchronized (a) {
            if (c != this) {
                return;
            }
            context.getApplicationContext().unregisterReceiver(c);
            c = null;
            if (intent.hasExtra("receiver_token") && intent.getIntExtra("receiver_token", 0) == hashCode()) {
                ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
                if (componentName != null) {
                    d(true, Boolean.TRUE, componentName.flattenToString());
                } else {
                    d(true, Boolean.TRUE, "OK");
                }
            }
        }
    }
}
