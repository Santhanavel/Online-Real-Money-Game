package com.clevertap.android.sdk.validation;

import android.app.Application;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.text.TextUtils;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.InAppNotificationActivity;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.inbox.CTInboxActivity;
import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.pushnotification.CTNotificationIntentService;
import com.clevertap.android.sdk.pushnotification.CTPushNotificationReceiver;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.clevertap.android.sdk.pushnotification.amp.CTBackgroundIntentService;
import com.clevertap.android.sdk.pushnotification.amp.CTBackgroundJobService;
import com.clevertap.android.sdk.pushnotification.k;
import com.clevertap.android.sdk.u;
import java.util.ArrayList;

/* JADX INFO: compiled from: ManifestValidator.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static void a(Context context) {
        String str = context.getApplicationInfo().className;
        if (str == null || str.isEmpty()) {
            d0.j("Unable to determine Application Class");
            return;
        }
        if (str.equals("com.clevertap.android.sdk.Application")) {
            d0.j("AndroidManifest.xml uses the CleverTap Application class, be sure you have properly added the CleverTap Account ID and Token to your AndroidManifest.xml, \nor set them programmatically in the onCreate method of your custom application class prior to calling super.onCreate()");
            return;
        }
        d0.j("Application Class is " + str);
    }

    private static void b(Context context, k kVar) {
        try {
            f((Application) context.getApplicationContext(), CTPushNotificationReceiver.class.getName());
            g((Application) context.getApplicationContext(), CTNotificationIntentService.class.getName());
            e((Application) context.getApplicationContext(), InAppNotificationActivity.class);
            e((Application) context.getApplicationContext(), CTInboxActivity.class);
            f((Application) context.getApplicationContext(), "com.clevertap.android.geofence.CTGeofenceReceiver");
            f((Application) context.getApplicationContext(), "com.clevertap.android.geofence.CTLocationUpdateReceiver");
            f((Application) context.getApplicationContext(), "com.clevertap.android.geofence.CTGeofenceBootReceiver");
            if (Build.VERSION.SDK_INT >= 21) {
                g((Application) context.getApplicationContext(), CTBackgroundJobService.class.getName());
            }
            g((Application) context.getApplicationContext(), CTBackgroundIntentService.class.getName());
        } catch (Exception e2) {
            d0.n("Receiver/Service issue : " + e2.toString());
        }
        ArrayList<PushConstants.PushType> arrayListC = kVar.C();
        if (arrayListC == null) {
            return;
        }
        for (PushConstants.PushType pushType : arrayListC) {
            if (pushType == PushConstants.PushType.FCM) {
                try {
                    g((Application) context.getApplicationContext(), "com.clevertap.android.sdk.pushnotification.fcm.FcmMessageListenerService");
                } catch (Error e3) {
                    d0.n("FATAL : " + e3.getMessage());
                } catch (Exception e4) {
                    d0.n("Receiver/Service issue : " + e4.toString());
                }
            } else if (pushType == PushConstants.PushType.HPS) {
                try {
                    g((Application) context.getApplicationContext(), "com.clevertap.android.hms.CTHmsMessageService");
                } catch (Error e5) {
                    d0.n("FATAL : " + e5.getMessage());
                } catch (Exception e6) {
                    d0.n("Receiver/Service issue : " + e6.toString());
                }
            } else if (pushType == PushConstants.PushType.XPS) {
                try {
                    f((Application) context.getApplicationContext(), "com.clevertap.android.xps.XiaomiMessageReceiver");
                } catch (Error e7) {
                    d0.n("FATAL : " + e7.getMessage());
                } catch (Exception e8) {
                    d0.n("Receiver/Service issue : " + e8.toString());
                }
            }
        }
    }

    private static void c(u uVar) {
        d0.j("SDK Version Code is " + uVar.N());
    }

    public static void d(Context context, u uVar, k kVar) {
        if (!j0.r(context, "android.permission.INTERNET")) {
            d0.a("Missing Permission: android.permission.INTERNET");
        }
        c(uVar);
        h(context);
        b(context, kVar);
        if (TextUtils.isEmpty(e0.h(context).g())) {
            return;
        }
        d0.j("We have noticed that your app is using a custom FCM Sender ID, this feature will be DISCONTINUED from the next version of the CleverTap Android SDK. With the next release, CleverTap Android SDK will only fetch the token using the google-services.json. Please reach out to CleverTap Support for any questions.");
    }

    private static void e(Application application, Class cls) throws PackageManager.NameNotFoundException {
        ActivityInfo[] activityInfoArr = application.getPackageManager().getPackageInfo(application.getPackageName(), 1).activities;
        String name = cls.getName();
        for (ActivityInfo activityInfo : activityInfoArr) {
            if (activityInfo.name.equals(name)) {
                d0.j(name.replaceFirst("com.clevertap.android.sdk.", "") + " is present");
                return;
            }
        }
        d0.j(name.replaceFirst("com.clevertap.android.sdk.", "") + " not present");
    }

    private static void f(Application application, String str) throws PackageManager.NameNotFoundException {
        for (ActivityInfo activityInfo : application.getPackageManager().getPackageInfo(application.getPackageName(), 2).receivers) {
            if (activityInfo.name.equals(str)) {
                d0.j(str.replaceFirst("com.clevertap.android.", "") + " is present");
                return;
            }
        }
        d0.j(str.replaceFirst("com.clevertap.android.", "") + " not present");
    }

    private static void g(Application application, String str) throws PackageManager.NameNotFoundException {
        for (ServiceInfo serviceInfo : application.getPackageManager().getPackageInfo(application.getPackageName(), 4).services) {
            if (serviceInfo.name.equals(str)) {
                d0.j(str.replaceFirst("com.clevertap.android.sdk.", "") + " is present");
                return;
            }
        }
        d0.j(str.replaceFirst("com.clevertap.android.sdk.", "") + " not present");
    }

    private static void h(Context context) {
        if (com.clevertap.android.sdk.b.a || CleverTapAPI.u0()) {
            return;
        }
        d0.j("Activity Lifecycle Callback not registered. Either set the android:name in your AndroidManifest.xml application tag to com.clevertap.android.sdk.Application, \n or, if you have a custom Application class, call ActivityLifecycleCallback.register(this); before super.onCreate() in your class");
        a(context);
    }
}
