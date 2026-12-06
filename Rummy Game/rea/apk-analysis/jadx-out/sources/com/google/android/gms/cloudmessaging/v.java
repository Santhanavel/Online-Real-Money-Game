package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static v f3448e;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f3449b;
    private q c = new q(this, null);
    private int d = 1;

    v(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f3449b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized v b(Context context) {
        if (f3448e == null) {
            p1.c.a.c.b.e.e.a();
            f3448e = new v(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new com.google.android.gms.common.util.r.b("MessengerIpcClient"))));
        }
        return f3448e;
    }

    private final synchronized int f() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    private final synchronized <T> Task<T> g(t<T> tVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(tVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 9);
            sb.append("Queueing ");
            sb.append(strValueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.c.g(tVar)) {
            q qVar = new q(this, null);
            this.c = qVar;
            qVar.g(tVar);
        }
        return tVar.f3447b.a();
    }

    public final Task<Void> c(int i, Bundle bundle) {
        return g(new s(f(), 2, bundle));
    }

    public final Task<Bundle> d(int i, Bundle bundle) {
        return g(new u(f(), 1, bundle));
    }
}
