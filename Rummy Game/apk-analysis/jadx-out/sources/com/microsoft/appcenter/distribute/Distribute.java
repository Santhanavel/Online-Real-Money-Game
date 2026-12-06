package com.microsoft.appcenter.distribute;

import android.app.Activity;
import com.microsoft.appcenter.a;

/* JADX INFO: loaded from: classes2.dex */
public class Distribute extends a {
    private static Distribute a;

    public static synchronized Distribute getInstance() {
        if (a == null) {
            a = new Distribute();
        }
        return a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
    }
}
