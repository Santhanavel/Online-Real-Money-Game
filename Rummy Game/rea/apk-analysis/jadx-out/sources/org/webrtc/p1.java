package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.view.Surface;
import com.google.logging.type.LogSeverity;

/* JADX INFO: compiled from: ScreenCapturerAndroid.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class p1 implements x1, VideoSink {
    private final Intent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaProjection.Callback f6878b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VirtualDisplay f6879e;
    private u1 f;
    private h0 g;
    private long h;
    private MediaProjection i;
    private boolean j;
    private MediaProjectionManager k;

    /* JADX INFO: compiled from: ScreenCapturerAndroid.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p1.this.f.w();
            p1.this.g.c();
            if (p1.this.f6879e != null) {
                p1.this.f6879e.release();
                p1.this.f6879e = null;
            }
            if (p1.this.i != null) {
                p1.this.i.unregisterCallback(p1.this.f6878b);
                p1.this.i.stop();
                p1.this.i = null;
            }
        }
    }

    /* JADX INFO: compiled from: ScreenCapturerAndroid.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p1.this.f6879e.release();
            p1.this.p();
        }
    }

    public p1(Intent intent, MediaProjection.Callback callback) {
        this.a = intent;
        this.f6878b = callback;
    }

    private void o() {
        if (this.j) {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.f.u(this.c, this.d);
        this.f6879e = this.i.createVirtualDisplay("WebRTC_ScreenCapture", this.c, this.d, LogSeverity.WARNING_VALUE, 3, new Surface(this.f.l()), null, null);
    }

    @Override // org.webrtc.VideoSink
    public void a(VideoFrame videoFrame) {
        this.h++;
        this.g.a(videoFrame);
    }

    @Override // org.webrtc.x1
    public synchronized void c(int i, int i2, int i3) {
        o();
        this.c = i;
        this.d = i2;
        if (this.f6879e == null) {
            return;
        }
        w1.f(this.f.k(), new b());
    }

    @Override // org.webrtc.x1
    public synchronized void d() {
        o();
        w1.f(this.f.k(), new a());
    }

    @Override // org.webrtc.x1
    public synchronized void e(int i, int i2, int i3) {
        o();
        this.c = i;
        this.d = i2;
        MediaProjection mediaProjection = this.k.getMediaProjection(-1, this.a);
        this.i = mediaProjection;
        mediaProjection.registerCallback(this.f6878b, this.f.k());
        p();
        this.g.d(true);
        this.f.v(this);
    }

    @Override // org.webrtc.x1
    public synchronized void f(u1 u1Var, Context context, h0 h0Var) {
        o();
        if (h0Var == null) {
            throw new RuntimeException("capturerObserver not set.");
        }
        this.g = h0Var;
        if (u1Var == null) {
            throw new RuntimeException("surfaceTextureHelper not set.");
        }
        this.f = u1Var;
        this.k = (MediaProjectionManager) context.getSystemService("media_projection");
    }
}
