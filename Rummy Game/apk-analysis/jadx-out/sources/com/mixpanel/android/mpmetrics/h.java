package com.mixpanel.android.mpmetrics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MixpanelActivityLifecycleCallbacks.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(14)
class h implements Application.ActivityLifecycleCallbacks {
    private static Double g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f5061b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f5062e;
    private final f f;
    private final Handler a = new Handler(Looper.getMainLooper());
    private boolean c = false;
    private boolean d = true;

    /* JADX INFO: compiled from: MixpanelActivityLifecycleCallbacks.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.c && h.this.d) {
                h.this.c = false;
                try {
                    double dCurrentTimeMillis = System.currentTimeMillis() - h.g.doubleValue();
                    if (dCurrentTimeMillis >= h.this.f.n() && dCurrentTimeMillis < h.this.f.r()) {
                        double dRound = Math.round((dCurrentTimeMillis / 1000.0d) * 10.0d) / 10.0d;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("$ae_session_length", dRound);
                        h.this.f5062e.B().k("$ae_total_app_sessions", 1.0d);
                        h.this.f5062e.B().k("$ae_total_app_session_length", dRound);
                        h.this.f5062e.i0("$ae_session", jSONObject, true);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                h.this.f5062e.L();
            }
        }
    }

    public h(g gVar, f fVar) {
        this.f5062e = gVar;
        this.f = fVar;
        if (g == null) {
            g = Double.valueOf(System.currentTimeMillis());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.d = true;
        Runnable runnable = this.f5061b;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
        Handler handler = this.a;
        a aVar = new a();
        this.f5061b = aVar;
        handler.postDelayed(aVar, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        new WeakReference(activity);
        this.d = false;
        boolean z = !this.c;
        this.c = true;
        Runnable runnable = this.f5061b;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
        if (z) {
            g = Double.valueOf(System.currentTimeMillis());
            this.f5062e.M();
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
