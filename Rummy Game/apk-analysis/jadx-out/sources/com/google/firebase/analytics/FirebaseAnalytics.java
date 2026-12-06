package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.measurement.a3;
import com.google.android.gms.measurement.internal.x7;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.h;
import com.google.firebase.installations.g;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseAnalytics {
    private static volatile FirebaseAnalytics c;
    private final a3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f4433b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
    public enum ConsentStatus {
        GRANTED,
        DENIED
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
    public enum ConsentType {
        AD_STORAGE,
        ANALYTICS_STORAGE
    }

    public FirebaseAnalytics(a3 a3Var) {
        r.k(a3Var);
        this.a = a3Var;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (c == null) {
            synchronized (FirebaseAnalytics.class) {
                if (c == null) {
                    c = new FirebaseAnalytics(a3.x(context, null, null, null, null));
                }
            }
        }
        return c;
    }

    @Keep
    public static x7 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        a3 a3VarX = a3.x(context, null, null, null, bundle);
        if (a3VarX == null) {
            return null;
        }
        return new d(a3VarX);
    }

    public Task<String> a() {
        ExecutorService executorService;
        try {
            synchronized (FirebaseAnalytics.class) {
                if (this.f4433b == null) {
                    this.f4433b = new b(this, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                executorService = this.f4433b;
            }
            return h.d(executorService, new c(this));
        } catch (RuntimeException e2) {
            this.a.a(5, "Failed to schedule task for getAppInstanceId", null, null, null);
            return h.e(e2);
        }
    }

    public void b(String str, Bundle bundle) {
        this.a.M(str, bundle);
    }

    public void c() {
        this.a.c();
    }

    public void d(boolean z) {
        this.a.h(Boolean.valueOf(z));
    }

    public void e(Bundle bundle) {
        this.a.g(bundle);
    }

    public void f(long j) {
        this.a.i(j);
    }

    public void g(String str) {
        this.a.j(str);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) h.b(g.l().a(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    public void h(String str, String str2) {
        this.a.k(null, str, str2, false);
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.a.e(activity, str, str2);
    }
}
