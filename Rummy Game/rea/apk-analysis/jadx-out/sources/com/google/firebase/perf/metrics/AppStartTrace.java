package com.google.firebase.perf.metrics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.provider.FirebasePerfProvider;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks {
    private static final long l = TimeUnit.MINUTES.toMicros(1);
    private static volatile AppStartTrace m;
    private static ExecutorService n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f4840b;
    private final com.google.firebase.perf.util.a c;
    private Context d;
    private com.google.firebase.perf.session.b j;
    private boolean a = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4841e = false;
    private f f = null;
    private f g = null;
    private f h = null;
    private f i = null;
    private boolean k = false;

    public static class a implements Runnable {
        private final AppStartTrace a;

        public a(AppStartTrace appStartTrace) {
            this.a = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.g == null) {
                this.a.k = true;
            }
        }
    }

    AppStartTrace(k kVar, com.google.firebase.perf.util.a aVar, ExecutorService executorService) {
        this.f4840b = kVar;
        this.c = aVar;
        n = executorService;
    }

    public static AppStartTrace c() {
        return m != null ? m : d(k.e(), new com.google.firebase.perf.util.a());
    }

    static AppStartTrace d(k kVar, com.google.firebase.perf.util.a aVar) {
        if (m == null) {
            synchronized (AppStartTrace.class) {
                if (m == null) {
                    m = new AppStartTrace(kVar, aVar, new ThreadPoolExecutor(0, 1, l + 10, TimeUnit.SECONDS, new LinkedBlockingQueue(1)));
                }
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        j.b bVarX0 = j.x0();
        bVarX0.Q(Constants$TraceNames.APP_START_TRACE_NAME.toString());
        bVarX0.O(e().d());
        bVarX0.P(e().c(this.i));
        ArrayList arrayList = new ArrayList(3);
        j.b bVarX1 = j.x0();
        bVarX1.Q(Constants$TraceNames.ON_CREATE_TRACE_NAME.toString());
        bVarX1.O(e().d());
        bVarX1.P(e().c(this.g));
        arrayList.add(bVarX1.F());
        j.b bVarX2 = j.x0();
        bVarX2.Q(Constants$TraceNames.ON_START_TRACE_NAME.toString());
        bVarX2.O(this.g.d());
        bVarX2.P(this.g.c(this.h));
        arrayList.add(bVarX2.F());
        j.b bVarX3 = j.x0();
        bVarX3.Q(Constants$TraceNames.ON_RESUME_TRACE_NAME.toString());
        bVarX3.O(this.h.d());
        bVarX3.P(this.h.c(this.i));
        arrayList.add(bVarX3.F());
        bVarX0.E(arrayList);
        bVarX0.I(this.j.a());
        this.f4840b.x((j) bVarX0.F(), ApplicationProcessState.FOREGROUND_BACKGROUND);
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    f e() {
        return this.f;
    }

    public synchronized void h(Context context) {
        if (this.a) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.a = true;
            this.d = applicationContext;
        }
    }

    public synchronized void i() {
        if (this.a) {
            ((Application) this.d).unregisterActivityLifecycleCallbacks(this);
            this.a = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        if (!this.k && this.g == null) {
            new WeakReference(activity);
            this.g = this.c.a();
            if (FirebasePerfProvider.getAppStartTime().c(this.g) > l) {
                this.f4841e = true;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (!this.k && this.i == null && !this.f4841e) {
            new WeakReference(activity);
            this.i = this.c.a();
            this.f = FirebasePerfProvider.getAppStartTime();
            this.j = SessionManager.getInstance().perfSession();
            com.google.firebase.perf.g.a.e().a("onResume(): " + activity.getClass().getName() + ": " + this.f.c(this.i) + " microseconds");
            n.execute(new Runnable() { // from class: com.google.firebase.perf.metrics.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g();
                }
            });
            if (this.a) {
                i();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.k && this.h == null && !this.f4841e) {
            this.h = this.c.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
    }
}
