package com.facebook.drawee.backends.pipeline.i.j;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.facebook.drawee.backends.pipeline.i.h;
import com.facebook.drawee.backends.pipeline.i.i;
import com.facebook.imagepipeline.image.f;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX WARN: Unexpected interfaces in signature: [java.io.Closeable] */
/* JADX INFO: compiled from: ImagePerfControllerListener2.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.facebook.fresco.ui.common.a<f> implements Object<f> {
    private final com.facebook.common.time.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f2717b;
    private final h c;
    private final n<Boolean> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n<Boolean> f2718e;
    private Handler f;

    /* JADX INFO: renamed from: com.facebook.drawee.backends.pipeline.i.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImagePerfControllerListener2.java */
    static class HandlerC0164a extends Handler {
        private final h a;

        public HandlerC0164a(Looper looper, h hVar) {
            super(looper);
            this.a = hVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj = message.obj;
            k.g(obj);
            i iVar = (i) obj;
            int i = message.what;
            if (i == 1) {
                this.a.b(iVar, message.arg1);
            } else {
                if (i != 2) {
                    return;
                }
                this.a.a(iVar, message.arg1);
            }
        }
    }

    public a(com.facebook.common.time.b bVar, i iVar, h hVar, n<Boolean> nVar, n<Boolean> nVar2) {
        this.a = bVar;
        this.f2717b = iVar;
        this.c = hVar;
        this.d = nVar;
        this.f2718e = nVar2;
    }

    private void D(i iVar, int i) {
        if (!z()) {
            this.c.b(iVar, i);
            return;
        }
        Handler handler = this.f;
        k.g(handler);
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.arg1 = i;
        messageObtainMessage.obj = iVar;
        this.f.sendMessage(messageObtainMessage);
    }

    private void E(i iVar, int i) {
        if (!z()) {
            this.c.a(iVar, i);
            return;
        }
        Handler handler = this.f;
        k.g(handler);
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 2;
        messageObtainMessage.arg1 = i;
        messageObtainMessage.obj = iVar;
        this.f.sendMessage(messageObtainMessage);
    }

    private synchronized void l() {
        if (this.f != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("ImagePerfControllerListener2Thread");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        k.g(looper);
        this.f = new HandlerC0164a(looper, this.c);
    }

    private i m() {
        return this.f2718e.get().booleanValue() ? new i() : this.f2717b;
    }

    private void w(i iVar, long j) {
        iVar.A(false);
        iVar.t(j);
        E(iVar, 2);
    }

    private boolean z() {
        boolean zBooleanValue = this.d.get().booleanValue();
        if (zBooleanValue && this.f == null) {
            l();
        }
        return zBooleanValue;
    }

    @Override // com.facebook.fresco.ui.common.b
    public void a(String str, Object obj, com.facebook.fresco.ui.common.b.a aVar) {
        long jNow = this.a.now();
        i iVarM = m();
        iVarM.c();
        iVarM.k(jNow);
        iVarM.h(str);
        iVarM.d(obj);
        iVarM.m(aVar);
        D(iVarM, 0);
        x(iVarM, jNow);
    }

    @Override // com.facebook.fresco.ui.common.b
    public void c(String str, Throwable th, com.facebook.fresco.ui.common.b.a aVar) {
        long jNow = this.a.now();
        i iVarM = m();
        iVarM.m(aVar);
        iVarM.f(jNow);
        iVarM.h(str);
        iVarM.l(th);
        D(iVarM, 5);
        w(iVarM, jNow);
    }

    public void close() {
        y();
    }

    @Override // com.facebook.fresco.ui.common.b
    public void f(String str, com.facebook.fresco.ui.common.b.a aVar) {
        long jNow = this.a.now();
        i iVarM = m();
        iVarM.m(aVar);
        iVarM.h(str);
        int iA = iVarM.a();
        if (iA != 3 && iA != 5 && iA != 6) {
            iVarM.e(jNow);
            D(iVarM, 4);
        }
        w(iVarM, jNow);
    }

    @Override // com.facebook.fresco.ui.common.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void g(String str, f fVar, com.facebook.fresco.ui.common.b.a aVar) {
        long jNow = this.a.now();
        i iVarM = m();
        iVarM.m(aVar);
        iVarM.g(jNow);
        iVarM.r(jNow);
        iVarM.h(str);
        iVarM.n(fVar);
        D(iVarM, 3);
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onIntermediateImageSet(String str, f fVar) {
        long jNow = this.a.now();
        i iVarM = m();
        iVarM.j(jNow);
        iVarM.h(str);
        iVarM.n(fVar);
        D(iVarM, 2);
    }

    public void x(i iVar, long j) {
        iVar.A(true);
        iVar.z(j);
        E(iVar, 1);
    }

    public void y() {
        m().b();
    }
}
