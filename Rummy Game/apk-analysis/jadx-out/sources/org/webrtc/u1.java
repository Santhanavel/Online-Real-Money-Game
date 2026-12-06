package org.webrtc;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SurfaceTextureHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class u1 {
    private final v1.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f6891b;
    private final m0 c;
    private final SurfaceTexture d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6892e;
    private final e2 f;
    private final TimestampAligner g;
    private final d h;
    private VideoSink i;
    private boolean j;
    private volatile boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private VideoSink p;
    final Runnable q;

    /* JADX INFO: compiled from: SurfaceTextureHelper.java */
    class a implements Callable<u1> {
        final /* synthetic */ m0.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handler f6893b;
        final /* synthetic */ boolean c;
        final /* synthetic */ e2 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6894e;
        final /* synthetic */ String f;

        a(m0.b bVar, Handler handler, boolean z, e2 e2Var, d dVar, String str) {
            this.a = bVar;
            this.f6893b = handler;
            this.c = z;
            this.d = e2Var;
            this.f6894e = dVar;
            this.f = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u1 call() {
            try {
                return new u1(this.a, this.f6893b, this.c, this.d, this.f6894e, null);
            } catch (RuntimeException e2) {
                Logging.e("SurfaceTextureHelper", this.f + " create failure", e2);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceTextureHelper.java */
    class b implements v1.b {
        b() {
        }

        @Override // org.webrtc.v1.b
        public void a(v1 v1Var) {
            u1.this.s();
            if (u1.this.h != null) {
                u1.this.h.c(v1Var);
            }
        }

        @Override // org.webrtc.v1.b
        public void b(v1 v1Var) {
            if (u1.this.h != null) {
                u1.this.h.a(v1Var);
            }
        }

        @Override // org.webrtc.v1.b
        public void c(v1 v1Var) {
            if (u1.this.h != null) {
                u1.this.h.b(v1Var);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceTextureHelper.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Logging.b("SurfaceTextureHelper", "Setting listener to " + u1.this.p);
            u1 u1Var = u1.this;
            u1Var.i = u1Var.p;
            u1.this.p = null;
            if (u1.this.j) {
                u1.this.y();
                u1.this.j = false;
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceTextureHelper.java */
    public interface d {
        void a(VideoFrame.TextureBuffer textureBuffer);

        void b(VideoFrame.TextureBuffer textureBuffer);

        void c(VideoFrame.TextureBuffer textureBuffer);

        void d(VideoFrame.TextureBuffer textureBuffer);
    }

    /* synthetic */ u1(m0.b bVar, Handler handler, boolean z, e2 e2Var, d dVar, a aVar) {
        this(bVar, handler, z, e2Var, dVar);
    }

    public static u1 i(String str, m0.b bVar) {
        return j(str, bVar, false, new e2(), null);
    }

    public static u1 j(String str, m0.b bVar, boolean z, e2 e2Var, d dVar) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        return (u1) w1.e(handler, new a(bVar, handler, z, e2Var, dVar, str));
    }

    private void r() {
        if (this.f6891b.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.k || !this.l) {
            throw new IllegalStateException("Unexpected release.");
        }
        this.f.d();
        GLES20.glDeleteTextures(1, new int[]{this.f6892e}, 0);
        this.d.release();
        this.c.release();
        this.f6891b.getLooper().quit();
        TimestampAligner timestampAligner = this.g;
        if (timestampAligner != null) {
            timestampAligner.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f6891b.post(new Runnable() { // from class: org.webrtc.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o();
            }
        });
    }

    @TargetApi(21)
    private static void t(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        if (Build.VERSION.SDK_INT >= 21) {
            surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener, handler);
        } else {
            surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener);
        }
    }

    private void x() {
        if (this.f6891b.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.l || !this.j || this.k || this.i == null) {
            return;
        }
        if (this.n == 0 || this.o == 0) {
            Logging.i("SurfaceTextureHelper", "Texture size has not been set.");
            return;
        }
        this.k = true;
        this.j = false;
        y();
        float[] fArr = new float[16];
        this.d.getTransformMatrix(fArr);
        long timestamp = this.d.getTimestamp();
        TimestampAligner timestampAligner = this.g;
        if (timestampAligner != null) {
            timestamp = timestampAligner.c(timestamp);
        }
        v1 v1Var = new v1(this.n, this.o, VideoFrame.TextureBuffer.Type.OES, this.f6892e, RendererCommon.c(fArr), this.f6891b, this.f, this.a);
        d dVar = this.h;
        if (dVar != null) {
            dVar.d(v1Var);
        }
        VideoFrame videoFrame = new VideoFrame(v1Var, this.m, timestamp);
        this.i.a(videoFrame);
        videoFrame.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        synchronized (m0.a) {
            this.d.updateTexImage();
        }
    }

    public Handler k() {
        return this.f6891b;
    }

    public SurfaceTexture l() {
        return this.d;
    }

    public boolean m() {
        return this.k;
    }

    public /* synthetic */ void n(SurfaceTexture surfaceTexture) {
        if (this.j) {
            Logging.b("SurfaceTextureHelper", "A frame is already pending, dropping frame.");
        }
        this.j = true;
        x();
    }

    public /* synthetic */ void o() {
        this.k = false;
        if (this.l) {
            r();
        } else {
            x();
        }
    }

    public /* synthetic */ void p(int i, int i2) {
        this.n = i;
        this.o = i2;
        x();
    }

    public /* synthetic */ void q() {
        this.i = null;
        this.p = null;
    }

    public void u(final int i, final int i2) {
        if (i <= 0) {
            throw new IllegalArgumentException("Texture width must be positive, but was " + i);
        }
        if (i2 > 0) {
            this.d.setDefaultBufferSize(i, i2);
            this.f6891b.post(new Runnable() { // from class: org.webrtc.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.p(i, i2);
                }
            });
        } else {
            throw new IllegalArgumentException("Texture height must be positive, but was " + i2);
        }
    }

    public void v(VideoSink videoSink) {
        if (this.i != null || this.p != null) {
            throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
        }
        this.p = videoSink;
        this.f6891b.post(this.q);
    }

    public void w() {
        Logging.b("SurfaceTextureHelper", "stopListening()");
        this.f6891b.removeCallbacks(this.q);
        w1.f(this.f6891b, new Runnable() { // from class: org.webrtc.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        });
    }

    private u1(m0.b bVar, Handler handler, boolean z, e2 e2Var, d dVar) {
        this.a = new b();
        this.q = new c();
        if (handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
        }
        this.f6891b = handler;
        this.g = z ? new TimestampAligner() : null;
        this.f = e2Var;
        this.h = dVar;
        m0 m0VarC = l0.c(bVar, m0.c);
        this.c = m0VarC;
        try {
            m0VarC.l();
            this.c.f();
            this.f6892e = GlUtil.c(36197);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6892e);
            this.d = surfaceTexture;
            t(surfaceTexture, new SurfaceTexture.OnFrameAvailableListener() { // from class: org.webrtc.m
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    this.a.n(surfaceTexture2);
                }
            }, handler);
        } catch (RuntimeException e2) {
            this.c.release();
            handler.getLooper().quit();
            throw e2;
        }
    }
}
