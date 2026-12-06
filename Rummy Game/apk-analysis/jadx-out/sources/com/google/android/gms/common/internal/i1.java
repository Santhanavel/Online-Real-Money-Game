package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i1 extends p1.c.a.c.b.f.e {
    final /* synthetic */ c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(c cVar, Looper looper) {
        super(looper);
        this.a = cVar;
    }

    private static final void a(Message message) {
        j1 j1Var = (j1) message.obj;
        j1Var.b();
        j1Var.e();
    }

    private static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.a.B.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.a.x()) || message.what == 5)) && !this.a.f()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.a.y = new com.google.android.gms.common.b(message.arg2);
            if (c.l0(this.a)) {
                c cVar = this.a;
                if (!cVar.z) {
                    cVar.m0(3, null);
                    return;
                }
            }
            c cVar2 = this.a;
            com.google.android.gms.common.b bVar = cVar2.y != null ? cVar2.y : new com.google.android.gms.common.b(8);
            this.a.o.a(bVar);
            this.a.P(bVar);
            return;
        }
        if (i2 == 5) {
            c cVar3 = this.a;
            com.google.android.gms.common.b bVar2 = cVar3.y != null ? cVar3.y : new com.google.android.gms.common.b(8);
            this.a.o.a(bVar2);
            this.a.P(bVar2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            com.google.android.gms.common.b bVar3 = new com.google.android.gms.common.b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.a.o.a(bVar3);
            this.a.P(bVar3);
            return;
        }
        if (i2 == 6) {
            this.a.m0(5, null);
            c cVar4 = this.a;
            if (cVar4.f3565t != null) {
                cVar4.f3565t.j(message.arg2);
            }
            this.a.Q(message.arg2);
            c.k0(this.a, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.a.isConnected()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((j1) message.obj).c();
            return;
        }
        int i3 = message.what;
        StringBuilder sb = new StringBuilder(45);
        sb.append("Don't know how to handle message: ");
        sb.append(i3);
        Log.wtf("GmsClient", sb.toString(), new Exception());
    }
}
