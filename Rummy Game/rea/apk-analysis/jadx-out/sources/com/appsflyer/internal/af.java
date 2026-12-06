package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class af {
    public static a AFInAppEventParameterName = null;
    public static long valueOf = 500;

    /* JADX INFO: renamed from: com.appsflyer.internal.af$1, reason: invalid class name */
    final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        private /* synthetic */ Executor AFInAppEventParameterName;
        boolean AFInAppEventType;
        boolean AFKeystoreWrapper = true;

        AnonymousClass1(Executor executor) {
            this.AFInAppEventParameterName = executor;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(final Activity activity, Bundle bundle) {
            this.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.af.1.5
                @Override // java.lang.Runnable
                public final void run() {
                    i.AFInAppEventParameterName();
                    Intent intent = activity.getIntent();
                    if (i.AFInAppEventType(intent) == null || intent == i.AFKeystoreWrapper) {
                        return;
                    }
                    i.AFKeystoreWrapper = intent;
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(final Activity activity) {
            this.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.af.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass1.this.AFKeystoreWrapper = true;
                    final Context applicationContext = activity.getApplicationContext();
                    try {
                        new Timer().schedule(new TimerTask() { // from class: com.appsflyer.internal.af.1.1.3
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                if (anonymousClass1.AFInAppEventType && anonymousClass1.AFKeystoreWrapper) {
                                    anonymousClass1.AFInAppEventType = false;
                                    try {
                                        af.AFInAppEventParameterName.valueOf(applicationContext);
                                    } catch (Exception e2) {
                                        AFLogger.afErrorLog("Listener threw exception! ", e2);
                                    }
                                }
                            }
                        }, af.valueOf);
                    } catch (Throwable th) {
                        AFLogger.afErrorLog("Background task failed with a throwable: ", th);
                    }
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(final Activity activity) {
            this.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.af.1.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (!AnonymousClass1.this.AFInAppEventType) {
                        try {
                            af.AFInAppEventParameterName.AFInAppEventParameterName(activity);
                        } catch (Exception e2) {
                            AFLogger.afErrorLog("Listener thrown an exception: ", e2, true);
                        }
                    }
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    anonymousClass1.AFKeystoreWrapper = false;
                    anonymousClass1.AFInAppEventType = true;
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    public interface a {
        void AFInAppEventParameterName(Activity activity);

        void valueOf(Context context);
    }

    static void valueOf(Context context, a aVar, Executor executor) {
        AFInAppEventParameterName = aVar;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(executor);
        if (context instanceof Activity) {
            anonymousClass1.onActivityResumed((Activity) context);
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(anonymousClass1);
    }
}
