package com.clevertap.android.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: ActivityLifecycleCallback.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean a = false;

    /* JADX INFO: compiled from: ActivityLifecycleCallback.java */
    class a implements android.app.Application.ActivityLifecycleCallbacks {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            String str = this.a;
            if (str != null) {
                CleverTapAPI.A0(activity, str);
            } else {
                CleverTapAPI.z0(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            CleverTapAPI.B0();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            String str = this.a;
            if (str != null) {
                CleverTapAPI.D0(activity, str);
            } else {
                CleverTapAPI.C0(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    @TargetApi(14)
    public static synchronized void a(android.app.Application application) {
        b(application, null);
    }

    @TargetApi(14)
    public static synchronized void b(android.app.Application application, String str) {
        try {
            if (application == null) {
                d0.j("Application instance is null/system API is too old");
            } else {
                if (a) {
                    d0.n("Lifecycle callbacks have already been registered");
                    return;
                }
                a = true;
                application.registerActivityLifecycleCallbacks(new a(str));
                d0.j("Activity Lifecycle Callback successfully registered");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
