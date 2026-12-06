package org.webrtc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: EglRenderer.java */
/* JADX INFO: loaded from: classes4.dex */
public class q0 implements VideoSink {
    private final u0 A;
    private final Runnable B;
    private final c C;
    protected final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6881b;
    private Handler c;
    private final ArrayList<f> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile d f6882e;
    private final Object f;
    private long g;
    private long h;
    private m0 i;
    private final z1 j;
    private RendererCommon.b k;
    private boolean l;
    private final Matrix m;
    private final Object n;
    private VideoFrame o;
    private final Object p;
    private float q;
    private boolean r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f6883t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6884u;
    private int v;
    private int w;
    private long x;
    private long y;
    private long z;

    /* JADX INFO: compiled from: EglRenderer.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.this.t();
            synchronized (q0.this.f6881b) {
                if (q0.this.c != null) {
                    q0.this.c.removeCallbacks(q0.this.B);
                    q0.this.c.postDelayed(q0.this.B, TimeUnit.SECONDS.toMillis(4L));
                }
            }
        }
    }

    /* JADX INFO: compiled from: EglRenderer.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (q0.this.f6881b) {
                q0.this.c = null;
            }
        }
    }

    /* JADX INFO: compiled from: EglRenderer.java */
    private class c implements Runnable {
        private Object a;

        private c() {
        }

        public synchronized void a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            if (this.a != null && q0.this.i != null && !q0.this.i.k()) {
                if (this.a instanceof Surface) {
                    q0.this.i.b((Surface) this.a);
                } else {
                    if (!(this.a instanceof SurfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: " + this.a);
                    }
                    q0.this.i.e((SurfaceTexture) this.a);
                }
                q0.this.i.f();
                GLES20.glPixelStorei(3317, 1);
            }
        }

        /* synthetic */ c(q0 q0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: EglRenderer.java */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: EglRenderer.java */
    public interface e {
        void a(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: EglRenderer.java */
    private static class f {
        public final e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f6886b;
        public final RendererCommon.b c;
        public final boolean d;
    }

    /* JADX INFO: compiled from: EglRenderer.java */
    private static class g extends Handler {
        private final Runnable a;

        public g(Looper looper, Runnable runnable) {
            super(looper);
            this.a = runnable;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) throws Exception {
            try {
                super.dispatchMessage(message);
            } catch (Exception e2) {
                Logging.e("EglRenderer", "Exception on EglRenderer thread", e2);
                this.a.run();
                throw e2;
            }
        }
    }

    public q0(String str) {
        this(str, new z1());
    }

    private String h(long j, int i) {
        if (i <= 0) {
            return "NA";
        }
        return TimeUnit.NANOSECONDS.toMicros(j / ((long) i)) + " us";
    }

    private void j(Object obj) {
        this.C.a(obj);
        v(this.C);
    }

    private void r(String str) {
        Logging.b("EglRenderer", this.a + str);
    }

    private void s(String str, Throwable th) {
        Logging.e("EglRenderer", this.a + str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        synchronized (this.f6883t) {
            long j = jNanoTime - this.x;
            if (j > 0 && (this.h != Long.MAX_VALUE || this.f6884u != 0)) {
                r("Duration: " + TimeUnit.NANOSECONDS.toMillis(j) + " ms. Frames received: " + this.f6884u + ". Dropped: " + this.v + ". Rendered: " + this.w + ". Render fps: " + decimalFormat.format((((long) this.w) * TimeUnit.SECONDS.toNanos(1L)) / j) + ". Average render time: " + h(this.y, this.w) + ". Average swapBuffer time: " + h(this.z, this.w) + ".");
                z(jNanoTime);
            }
        }
    }

    private void u(VideoFrame videoFrame, boolean z) {
        if (this.d.isEmpty()) {
            return;
        }
        this.m.reset();
        this.m.preTranslate(0.5f, 0.5f);
        this.m.preScale(this.r ? -1.0f : 1.0f, this.s ? -1.0f : 1.0f);
        this.m.preScale(1.0f, -1.0f);
        this.m.preTranslate(-0.5f, -0.5f);
        Iterator<f> it = this.d.iterator();
        while (it.hasNext()) {
            f next = it.next();
            if (z || !next.d) {
                it.remove();
                int iC = (int) (next.f6886b * videoFrame.c());
                int iB = (int) (next.f6886b * videoFrame.b());
                if (iC == 0 || iB == 0) {
                    next.a.a(null);
                } else {
                    this.A.f(iC, iB);
                    GLES20.glBindFramebuffer(36160, this.A.a());
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.A.c(), 0);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    this.j.c(videoFrame, next.c, this.m, 0, 0, iC, iB);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iC * iB * 4);
                    GLES20.glViewport(0, 0, iC, iB);
                    GLES20.glReadPixels(0, 0, iC, iB, 6408, 5121, byteBufferAllocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    GlUtil.a("EglRenderer.notifyCallbacks");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iC, iB, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    next.a.a(bitmapCreateBitmap);
                }
            }
        }
    }

    private void v(Runnable runnable) {
        synchronized (this.f6881b) {
            if (this.c != null) {
                this.c.post(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        boolean z;
        float f3;
        float f4;
        float f5;
        synchronized (this.n) {
            if (this.o == null) {
                return;
            }
            VideoFrame videoFrame = this.o;
            this.o = null;
            m0 m0Var = this.i;
            if (m0Var == null || !m0Var.k()) {
                r("Dropping frame - No surface");
                videoFrame.f();
                return;
            }
            synchronized (this.f) {
                if (this.h != Long.MAX_VALUE) {
                    if (this.h > 0) {
                        long jNanoTime = System.nanoTime();
                        if (jNanoTime < this.g) {
                            r("Skipping frame rendering - fps reduction is active.");
                            z = false;
                        } else {
                            long j = this.g + this.h;
                            this.g = j;
                            this.g = Math.max(j, jNanoTime);
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
            }
            long jNanoTime2 = System.nanoTime();
            float fC = videoFrame.c() / videoFrame.b();
            synchronized (this.p) {
                f3 = this.q != 0.0f ? this.q : fC;
            }
            if (fC > f3) {
                f5 = f3 / fC;
                f4 = 1.0f;
            } else {
                f4 = fC / f3;
                f5 = 1.0f;
            }
            this.m.reset();
            this.m.preTranslate(0.5f, 0.5f);
            this.m.preScale(this.r ? -1.0f : 1.0f, this.s ? -1.0f : 1.0f);
            this.m.preScale(f5, f4);
            this.m.preTranslate(-0.5f, -0.5f);
            try {
                if (z) {
                    try {
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                        this.j.c(videoFrame, this.k, this.m, 0, 0, this.i.a(), this.i.h());
                        long jNanoTime3 = System.nanoTime();
                        if (this.l) {
                            this.i.i(videoFrame.e());
                        } else {
                            this.i.d();
                        }
                        long jNanoTime4 = System.nanoTime();
                        synchronized (this.f6883t) {
                            this.w++;
                            this.y += jNanoTime4 - jNanoTime2;
                            this.z += jNanoTime4 - jNanoTime3;
                        }
                    } catch (GlUtil.GlOutOfMemoryException e2) {
                        s("Error while drawing frame", e2);
                        d dVar = this.f6882e;
                        if (dVar != null) {
                            dVar.a();
                        }
                        this.k.release();
                        this.j.f();
                        this.A.e();
                    }
                }
                u(videoFrame, z);
                videoFrame.f();
            } catch (Throwable th) {
                videoFrame.f();
                throw th;
            }
        }
    }

    private void z(long j) {
        synchronized (this.f6883t) {
            this.x = j;
            this.f6884u = 0;
            this.v = 0;
            this.w = 0;
            this.y = 0L;
            this.z = 0L;
        }
    }

    public void A(float f3) {
        r("setFpsReduction: " + f3);
        synchronized (this.f) {
            long j = this.h;
            if (f3 <= 0.0f) {
                this.h = Long.MAX_VALUE;
            } else {
                this.h = (long) (TimeUnit.SECONDS.toNanos(1L) / f3);
            }
            if (this.h != j) {
                this.g = System.nanoTime();
            }
        }
    }

    public void B(float f3) {
        r("setLayoutAspectRatio: " + f3);
        synchronized (this.p) {
            this.q = f3;
        }
    }

    public void C(boolean z) {
        r("setMirrorHorizontally: " + z);
        synchronized (this.p) {
            this.r = z;
        }
    }

    @Override // org.webrtc.VideoSink
    public void a(VideoFrame videoFrame) {
        boolean z;
        synchronized (this.f6883t) {
            this.f6884u++;
        }
        synchronized (this.f6881b) {
            if (this.c == null) {
                r("Dropping frame - Not initialized or already released.");
                return;
            }
            synchronized (this.n) {
                z = this.o != null;
                if (z) {
                    this.o.f();
                }
                this.o = videoFrame;
                videoFrame.g();
                this.c.post(new Runnable() { // from class: org.webrtc.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.y();
                    }
                });
            }
            if (z) {
                synchronized (this.f6883t) {
                    this.v++;
                }
            }
        }
    }

    public void i(Surface surface) {
        j(surface);
    }

    public void k(m0.b bVar, int[] iArr, RendererCommon.b bVar2) {
        l(bVar, iArr, bVar2, false);
    }

    public void l(final m0.b bVar, final int[] iArr, RendererCommon.b bVar2, boolean z) {
        synchronized (this.f6881b) {
            if (this.c != null) {
                throw new IllegalStateException(this.a + "Already initialized");
            }
            r("Initializing EglRenderer");
            this.k = bVar2;
            this.l = z;
            HandlerThread handlerThread = new HandlerThread(this.a + "EglRenderer");
            handlerThread.start();
            g gVar = new g(handlerThread.getLooper(), new b());
            this.c = gVar;
            w1.f(gVar, new Runnable() { // from class: org.webrtc.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.m(bVar, iArr);
                }
            });
            this.c.post(this.C);
            z(System.nanoTime());
            this.c.postDelayed(this.B, TimeUnit.SECONDS.toMillis(4L));
        }
    }

    public /* synthetic */ void m(m0.b bVar, int[] iArr) {
        if (bVar == null) {
            r("EglBase10.create context");
            this.i = l0.e(iArr);
        } else {
            r("EglBase.create shared context");
            this.i = l0.c(bVar, iArr);
        }
    }

    public /* synthetic */ void n(CountDownLatch countDownLatch) {
        synchronized (m0.a) {
            GLES20.glUseProgram(0);
        }
        RendererCommon.b bVar = this.k;
        if (bVar != null) {
            bVar.release();
            this.k = null;
        }
        this.j.f();
        this.A.e();
        if (this.i != null) {
            r("eglBase detach and release.");
            this.i.g();
            this.i.release();
            this.i = null;
        }
        this.d.clear();
        countDownLatch.countDown();
    }

    public /* synthetic */ void o(Looper looper) {
        r("Quitting render thread.");
        looper.quit();
    }

    public /* synthetic */ void p(Runnable runnable) {
        m0 m0Var = this.i;
        if (m0Var != null) {
            m0Var.g();
            this.i.j();
        }
        runnable.run();
    }

    public void w() {
        r("Releasing.");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.f6881b) {
            if (this.c == null) {
                r("Already released");
                return;
            }
            this.c.removeCallbacks(this.B);
            this.c.postAtFrontOfQueue(new Runnable() { // from class: org.webrtc.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.n(countDownLatch);
                }
            });
            final Looper looper = this.c.getLooper();
            this.c.post(new Runnable() { // from class: org.webrtc.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.o(looper);
                }
            });
            this.c = null;
            w1.a(countDownLatch);
            synchronized (this.n) {
                if (this.o != null) {
                    this.o.f();
                    this.o = null;
                }
            }
            r("Releasing done.");
        }
    }

    public void x(final Runnable runnable) {
        this.C.a(null);
        synchronized (this.f6881b) {
            if (this.c == null) {
                runnable.run();
            } else {
                this.c.removeCallbacks(this.C);
                this.c.postAtFrontOfQueue(new Runnable() { // from class: org.webrtc.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p(runnable);
                    }
                });
            }
        }
    }

    public q0(String str, z1 z1Var) {
        this.f6881b = new Object();
        this.d = new ArrayList<>();
        this.f = new Object();
        this.m = new Matrix();
        this.n = new Object();
        this.p = new Object();
        this.f6883t = new Object();
        this.A = new u0(6408);
        this.B = new a();
        this.C = new c(this, null);
        this.a = str;
        this.j = z1Var;
    }
}
