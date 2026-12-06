package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: HandlerPoster.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends Handler implements k {
    private final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6780b;
    private final c c;
    private boolean d;

    protected e(c cVar, Looper looper, int i) {
        super(looper);
        this.c = cVar;
        this.f6780b = i;
        this.a = new j();
    }

    @Override // org.greenrobot.eventbus.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            this.a.a(iVarA);
            if (!this.d) {
                this.d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                i iVarB = this.a.b();
                if (iVarB == null) {
                    synchronized (this) {
                        iVarB = this.a.b();
                        if (iVarB == null) {
                            this.d = false;
                            this.d = false;
                            return;
                        }
                    }
                }
                this.c.g(iVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f6780b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.d = true;
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }
}
