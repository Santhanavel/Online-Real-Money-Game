package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v1 implements Handler.Callback {
    final /* synthetic */ w1 a;

    /* synthetic */ v1(w1 w1Var, u1 u1Var) {
        this.a = w1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.a.f) {
                s1 s1Var = (s1) message.obj;
                t1 t1Var = (t1) this.a.f.get(s1Var);
                if (t1Var != null && t1Var.i()) {
                    if (t1Var.j()) {
                        t1Var.g("GmsClientSupervisor");
                    }
                    this.a.f.remove(s1Var);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.a.f) {
            s1 s1Var2 = (s1) message.obj;
            t1 t1Var2 = (t1) this.a.f.get(s1Var2);
            if (t1Var2 != null && t1Var2.a() == 3) {
                String strValueOf = String.valueOf(s1Var2);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentNameB = t1Var2.b();
                if (componentNameB == null) {
                    componentNameB = s1Var2.b();
                }
                if (componentNameB == null) {
                    String strD = s1Var2.d();
                    r.k(strD);
                    componentNameB = new ComponentName(strD, "unknown");
                }
                t1Var2.onServiceDisconnected(componentNameB);
            }
        }
        return true;
    }
}
