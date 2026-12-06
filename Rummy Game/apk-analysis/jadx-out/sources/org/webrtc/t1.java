package org.webrtc;

import android.view.SurfaceHolder;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: SurfaceEglRenderer.java */
/* JADX INFO: loaded from: classes4.dex */
public class t1 extends q0 implements SurfaceHolder.Callback {
    private RendererCommon.c S;
    private final Object T;
    private boolean U;
    private boolean V;
    private int W;
    private int X;
    private int Y;

    public t1(String str) {
        super(str);
        this.T = new Object();
    }

    private void E(VideoFrame videoFrame) {
        synchronized (this.T) {
            if (this.U) {
                return;
            }
            if (!this.V) {
                this.V = true;
                r("Reporting first rendered frame.");
                if (this.S != null) {
                    this.S.b();
                }
            }
            if (this.W != videoFrame.c() || this.X != videoFrame.b() || this.Y != videoFrame.d()) {
                r("Reporting frame resolution changed to " + videoFrame.a().b() + "x" + videoFrame.a().a() + " with rotation " + videoFrame.d());
                if (this.S != null) {
                    this.S.c(videoFrame.a().b(), videoFrame.a().a(), videoFrame.d());
                }
                this.W = videoFrame.c();
                this.X = videoFrame.b();
                this.Y = videoFrame.d();
            }
        }
    }

    private void r(String str) {
        Logging.b("SurfaceEglRenderer", this.a + ": " + str);
    }

    @Override // org.webrtc.q0
    public void A(float f) {
        synchronized (this.T) {
            this.U = f == 0.0f;
        }
        super.A(f);
    }

    public void D(m0.b bVar, RendererCommon.c cVar, int[] iArr, RendererCommon.b bVar2) {
        w1.b();
        this.S = cVar;
        synchronized (this.T) {
            this.V = false;
            this.W = 0;
            this.X = 0;
            this.Y = 0;
        }
        super.k(bVar, iArr, bVar2);
    }

    @Override // org.webrtc.q0, org.webrtc.VideoSink
    public void a(VideoFrame videoFrame) {
        E(videoFrame);
        super.a(videoFrame);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        w1.b();
        r("surfaceChanged: format: " + i + " size: " + i2 + "x" + i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        w1.b();
        i(surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        w1.b();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        x(new Runnable() { // from class: org.webrtc.a
            @Override // java.lang.Runnable
            public final void run() {
                countDownLatch.countDown();
            }
        });
        w1.a(countDownLatch);
    }
}
