package com.google.firebase.messaging;

import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CommonNotificationBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 {
    private static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: compiled from: CommonNotificationBuilder.java */
    public static class a {
        public final androidx.core.app.i.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4770b;
        public final int c;

        a(androidx.core.app.i.e eVar, String str, int i) {
            this.a = eVar;
            this.f4770b = str;
            this.c = i;
        }
    }

    private static PendingIntent a(Context context, r0 r0Var, String str, PackageManager packageManager) {
        Intent intentG = g(str, r0Var, packageManager);
        if (intentG == null) {
            return null;
        }
        intentG.addFlags(67108864);
        intentG.putExtras(r0Var.y());
        if (r(r0Var)) {
            intentG.putExtra("gcm.n.analytics_data", r0Var.x());
        }
        return PendingIntent.getActivity(context, h(), intentG, m(1073741824));
    }

    private static PendingIntent b(Context context, Context context2, r0 r0Var) {
        if (r(r0Var)) {
            return c(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(r0Var.x()));
        }
        return null;
    }

    private static PendingIntent c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, h(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(context2, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", intent), m(1073741824));
    }

    public static a d(Context context, Context context2, r0 r0Var, String str, Bundle bundle) {
        return e(context, context2, r0Var, str, bundle, context2.getPackageName(), context2.getResources(), context2.getPackageManager());
    }

    public static a e(Context context, Context context2, r0 r0Var, String str, Bundle bundle, String str2, Resources resources, PackageManager packageManager) {
        androidx.core.app.i.e eVar = new androidx.core.app.i.e(context2, str);
        String strN = r0Var.n(resources, str2, "gcm.n.title");
        if (!TextUtils.isEmpty(strN)) {
            eVar.r(strN);
        }
        String strN2 = r0Var.n(resources, str2, "gcm.n.body");
        if (!TextUtils.isEmpty(strN2)) {
            eVar.q(strN2);
            androidx.core.app.i.c cVar = new androidx.core.app.i.c();
            cVar.h(strN2);
            eVar.R(cVar);
        }
        eVar.N(n(packageManager, resources, str2, r0Var.p("gcm.n.icon"), bundle));
        Uri uriO = o(str2, r0Var, resources);
        if (uriO != null) {
            eVar.Q(uriO);
        }
        eVar.p(a(context, r0Var, str2, packageManager));
        PendingIntent pendingIntentB = b(context, context2, r0Var);
        if (pendingIntentB != null) {
            eVar.v(pendingIntentB);
        }
        Integer numI = i(context2, r0Var.p("gcm.n.color"), bundle);
        if (numI != null) {
            eVar.n(numI.intValue());
        }
        eVar.i(!r0Var.a("gcm.n.sticky"));
        eVar.E(r0Var.a("gcm.n.local_only"));
        String strP = r0Var.p("gcm.n.ticker");
        if (strP != null) {
            eVar.T(strP);
        }
        Integer numM = r0Var.m();
        if (numM != null) {
            eVar.I(numM.intValue());
        }
        Integer numR = r0Var.r();
        if (numR != null) {
            eVar.X(numR.intValue());
        }
        Integer numL = r0Var.l();
        if (numL != null) {
            eVar.F(numL.intValue());
        }
        Long lJ = r0Var.j("gcm.n.event_time");
        if (lJ != null) {
            eVar.M(true);
            eVar.Y(lJ.longValue());
        }
        long[] jArrQ = r0Var.q();
        if (jArrQ != null) {
            eVar.W(jArrQ);
        }
        int[] iArrE = r0Var.e();
        if (iArrE != null) {
            eVar.D(iArrE[0], iArrE[1], iArrE[2]);
        }
        eVar.u(j(r0Var));
        return new a(eVar, p(r0Var), 0);
    }

    static a f(Context context, r0 r0Var) {
        Bundle bundleK = k(context.getPackageManager(), context.getPackageName());
        return d(context, context, r0Var, l(context, r0Var.k(), bundleK), bundleK);
    }

    private static Intent g(String str, r0 r0Var, PackageManager packageManager) {
        String strP = r0Var.p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strP)) {
            Intent intent = new Intent(strP);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriF = r0Var.f();
        if (uriF != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriF);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static int h() {
        return a.incrementAndGet();
    }

    private static Integer i(Context context, String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i != 0) {
            try {
                return Integer.valueOf(androidx.core.content.b.d(context, i));
            } catch (Resources.NotFoundException unused2) {
                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            }
        }
        return null;
    }

    private static int j(r0 r0Var) {
        int i = r0Var.a("gcm.n.default_sound") ? 1 : 0;
        if (r0Var.a("gcm.n.default_vibrate_timings")) {
            i |= 2;
        }
        return r0Var.a("gcm.n.default_light_settings") ? i | 4 : i;
    }

    private static Bundle k(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                return applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e2);
        }
        return Bundle.EMPTY;
    }

    @TargetApi(26)
    public static String l(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (notificationManager.getNotificationChannel(string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static int m(int i) {
        return Build.VERSION.SDK_INT >= 23 ? i | 67108864 : i;
    }

    private static int n(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && q(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && q(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i == 0 || !q(resources, i)) {
            try {
                i = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e2) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e2);
            }
        }
        return (i == 0 || !q(resources, i)) ? R.drawable.sym_def_app_icon : i;
    }

    private static Uri o(String str, r0 r0Var, Resources resources) {
        String strO = r0Var.o();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        if ("default".equals(strO) || resources.getIdentifier(strO, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strO);
    }

    private static String p(r0 r0Var) {
        String strP = r0Var.p("gcm.n.tag");
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    @TargetApi(26)
    private static boolean q(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i + ", treating it as an invalid icon");
            return false;
        }
    }

    static boolean r(r0 r0Var) {
        return r0Var.a("google.c.a.e");
    }
}
