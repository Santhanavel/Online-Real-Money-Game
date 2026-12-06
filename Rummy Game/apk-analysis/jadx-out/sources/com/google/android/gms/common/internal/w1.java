package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class w1 extends i {
    private final Context g;
    private volatile Handler h;
    private final HashMap<s1, t1> f = new HashMap<>();
    private final v1 i = new v1(this, null);
    private final com.google.android.gms.common.k.a j = com.google.android.gms.common.k.a.b();
    private final long k = 5000;
    private final long l = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    w1(Context context, Looper looper) {
        this.g = context.getApplicationContext();
        this.h = new p1.c.a.c.b.f.e(looper, this.i);
    }

    @Override // com.google.android.gms.common.internal.i
    protected final void d(s1 s1Var, ServiceConnection serviceConnection, String str) {
        r.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            t1 t1Var = this.f.get(s1Var);
            if (t1Var == null) {
                String string = s1Var.toString();
                StringBuilder sb = new StringBuilder(string.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            if (!t1Var.h(serviceConnection)) {
                String string2 = s1Var.toString();
                StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(string2);
                throw new IllegalStateException(sb2.toString());
            }
            t1Var.f(serviceConnection, str);
            if (t1Var.i()) {
                this.h.sendMessageDelayed(this.h.obtainMessage(0, s1Var), this.k);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.i
    protected final boolean f(s1 s1Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        r.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            t1 t1Var = this.f.get(s1Var);
            if (t1Var == null) {
                t1Var = new t1(this, s1Var);
                t1Var.d(serviceConnection, serviceConnection, str);
                t1Var.e(str, executor);
                this.f.put(s1Var, t1Var);
            } else {
                this.h.removeMessages(0, s1Var);
                if (t1Var.h(serviceConnection)) {
                    String string = s1Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                t1Var.d(serviceConnection, serviceConnection, str);
                int iA = t1Var.a();
                if (iA == 1) {
                    serviceConnection.onServiceConnected(t1Var.b(), t1Var.c());
                } else if (iA == 2) {
                    t1Var.e(str, executor);
                }
            }
            zJ = t1Var.j();
        }
        return zJ;
    }
}
