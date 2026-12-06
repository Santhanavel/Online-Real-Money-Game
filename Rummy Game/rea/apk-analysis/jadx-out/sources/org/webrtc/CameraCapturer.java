package org.webrtc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.logging.type.LogSeverity;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class CameraCapturer implements g0 {
    private final e0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0.a f6799b;
    private final Handler c;
    private Handler g;
    private Context h;
    private h0 i;
    private u1 j;
    private boolean l;
    private CameraSession m;
    private String n;
    private String o;
    private int p;
    private int q;
    private int r;
    private int s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g0.c f6802u;
    private g0.b v;
    private boolean w;
    private final CameraSession.a d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CameraSession.b f6800e = new b();
    private final Runnable f = new c();
    private final Object k = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SwitchState f6801t = SwitchState.IDLE;

    enum SwitchState {
        IDLE,
        PENDING,
        IN_PROGRESS
    }

    class a implements CameraSession.a {
        a() {
        }

        @Override // org.webrtc.CameraSession.a
        public void a(CameraSession cameraSession) {
            CameraCapturer.this.L();
            Logging.b("CameraCapturer", "Create session done. Switch state: " + CameraCapturer.this.f6801t);
            CameraCapturer.this.c.removeCallbacks(CameraCapturer.this.f);
            synchronized (CameraCapturer.this.k) {
                CameraCapturer.this.i.d(true);
                CameraCapturer.this.l = false;
                CameraCapturer.this.m = cameraSession;
                CameraCapturer.this.v = new g0.b(CameraCapturer.this.j, CameraCapturer.this.f6799b);
                CameraCapturer.this.w = false;
                CameraCapturer.this.k.notifyAll();
                if (CameraCapturer.this.f6801t == SwitchState.IN_PROGRESS) {
                    CameraCapturer.this.f6801t = SwitchState.IDLE;
                    if (CameraCapturer.this.f6802u != null) {
                        CameraCapturer.this.f6802u.a(CameraCapturer.this.a.d(CameraCapturer.this.n));
                        CameraCapturer.this.f6802u = null;
                    }
                } else if (CameraCapturer.this.f6801t == SwitchState.PENDING) {
                    String str = CameraCapturer.this.o;
                    CameraCapturer.this.o = null;
                    CameraCapturer.this.f6801t = SwitchState.IDLE;
                    CameraCapturer.this.P(CameraCapturer.this.f6802u, str);
                }
            }
        }

        @Override // org.webrtc.CameraSession.a
        public void b(CameraSession.FailureType failureType, String str) {
            CameraCapturer.this.L();
            CameraCapturer.this.c.removeCallbacks(CameraCapturer.this.f);
            synchronized (CameraCapturer.this.k) {
                CameraCapturer.this.i.d(false);
                CameraCapturer.t(CameraCapturer.this);
                if (CameraCapturer.this.s <= 0) {
                    Logging.i("CameraCapturer", "Opening camera failed, passing: " + str);
                    CameraCapturer.this.l = false;
                    CameraCapturer.this.k.notifyAll();
                    if (CameraCapturer.this.f6801t != SwitchState.IDLE) {
                        if (CameraCapturer.this.f6802u != null) {
                            CameraCapturer.this.f6802u.b(str);
                            CameraCapturer.this.f6802u = null;
                        }
                        CameraCapturer.this.f6801t = SwitchState.IDLE;
                    }
                    if (failureType == CameraSession.FailureType.DISCONNECTED) {
                        CameraCapturer.this.f6799b.f();
                    } else {
                        CameraCapturer.this.f6799b.e(str);
                    }
                } else {
                    Logging.i("CameraCapturer", "Opening camera failed, retry: " + str);
                    CameraCapturer.this.N(LogSeverity.ERROR_VALUE);
                }
            }
        }
    }

    class b implements CameraSession.b {
        b() {
        }

        @Override // org.webrtc.CameraSession.b
        public void a(CameraSession cameraSession) {
            CameraCapturer.this.L();
            synchronized (CameraCapturer.this.k) {
                if (cameraSession == CameraCapturer.this.m || CameraCapturer.this.m == null) {
                    CameraCapturer.this.f6799b.a();
                } else {
                    Logging.b("CameraCapturer", "onCameraClosed from another session.");
                }
            }
        }

        @Override // org.webrtc.CameraSession.b
        public void b(CameraSession cameraSession, String str) {
            CameraCapturer.this.L();
            synchronized (CameraCapturer.this.k) {
                if (cameraSession == CameraCapturer.this.m) {
                    CameraCapturer.this.f6799b.e(str);
                    CameraCapturer.this.d();
                } else {
                    Logging.i("CameraCapturer", "onCameraError from another session: " + str);
                }
            }
        }

        @Override // org.webrtc.CameraSession.b
        public void c(CameraSession cameraSession) {
            CameraCapturer.this.L();
            synchronized (CameraCapturer.this.k) {
                if (cameraSession != CameraCapturer.this.m) {
                    Logging.i("CameraCapturer", "onCameraDisconnected from another session.");
                } else {
                    CameraCapturer.this.f6799b.f();
                    CameraCapturer.this.d();
                }
            }
        }

        @Override // org.webrtc.CameraSession.b
        public void d() {
            CameraCapturer.this.L();
            synchronized (CameraCapturer.this.k) {
                if (CameraCapturer.this.m != null) {
                    Logging.i("CameraCapturer", "onCameraOpening while session was open.");
                } else {
                    CameraCapturer.this.f6799b.b(CameraCapturer.this.n);
                }
            }
        }

        @Override // org.webrtc.CameraSession.b
        public void e(CameraSession cameraSession, VideoFrame videoFrame) {
            CameraCapturer.this.L();
            synchronized (CameraCapturer.this.k) {
                if (cameraSession != CameraCapturer.this.m) {
                    Logging.i("CameraCapturer", "onFrameCaptured from another session.");
                    return;
                }
                if (!CameraCapturer.this.w) {
                    CameraCapturer.this.f6799b.c();
                    CameraCapturer.this.w = true;
                }
                CameraCapturer.this.v.h();
                CameraCapturer.this.i.a(videoFrame);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraCapturer.this.f6799b.e("Camera failed to start within timeout.");
        }
    }

    class d implements g0.a {
        d(CameraCapturer cameraCapturer) {
        }

        @Override // org.webrtc.g0.a
        public void a() {
        }

        @Override // org.webrtc.g0.a
        public void b(String str) {
        }

        @Override // org.webrtc.g0.a
        public void c() {
        }

        @Override // org.webrtc.g0.a
        public void d(String str) {
        }

        @Override // org.webrtc.g0.a
        public void e(String str) {
        }

        @Override // org.webrtc.g0.a
        public void f() {
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraCapturer cameraCapturer = CameraCapturer.this;
            cameraCapturer.M(cameraCapturer.d, CameraCapturer.this.f6800e, CameraCapturer.this.h, CameraCapturer.this.j, CameraCapturer.this.n, CameraCapturer.this.p, CameraCapturer.this.q, CameraCapturer.this.r);
        }
    }

    class f implements Runnable {
        final /* synthetic */ CameraSession a;

        f(CameraCapturer cameraCapturer, CameraSession cameraSession) {
            this.a = cameraSession;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.stop();
        }
    }

    class g implements Runnable {
        final /* synthetic */ g0.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6803b;

        g(g0.c cVar, String str) {
            this.a = cVar;
            this.f6803b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraCapturer.this.P(this.a, this.f6803b);
        }
    }

    class h implements Runnable {
        final /* synthetic */ CameraSession a;

        h(CameraCapturer cameraCapturer, CameraSession cameraSession) {
            this.a = cameraSession;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.stop();
        }
    }

    public CameraCapturer(String str, g0.a aVar, e0 e0Var) {
        this.f6799b = aVar == null ? new d(this) : aVar;
        this.a = e0Var;
        this.n = str;
        List listAsList = Arrays.asList(e0Var.a());
        this.c = new Handler(Looper.getMainLooper());
        if (listAsList.isEmpty()) {
            throw new RuntimeException("No cameras attached.");
        }
        if (listAsList.contains(this.n)) {
            return;
        }
        throw new IllegalArgumentException("Camera name " + this.n + " does not match any known camera device.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (Thread.currentThread() == this.g.getLooper().getThread()) {
            return;
        }
        Logging.d("CameraCapturer", "Check is on camera thread failed.");
        throw new RuntimeException("Not on camera thread.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(int i) {
        this.c.postDelayed(this.f, i + 10000);
        this.g.postDelayed(new e(), i);
    }

    private void O(String str, g0.c cVar) {
        Logging.d("CameraCapturer", str);
        if (cVar != null) {
            cVar.b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(g0.c cVar, String str) {
        Logging.b("CameraCapturer", "switchCamera internal");
        if (!Arrays.asList(this.a.a()).contains(str)) {
            O("Attempted to switch to unknown camera device " + str, cVar);
            return;
        }
        synchronized (this.k) {
            if (this.f6801t != SwitchState.IDLE) {
                O("Camera switch already in progress.", cVar);
                return;
            }
            if (!this.l && this.m == null) {
                O("switchCamera: camera is not running.", cVar);
                return;
            }
            this.f6802u = cVar;
            if (this.l) {
                this.f6801t = SwitchState.PENDING;
                this.o = str;
                return;
            }
            this.f6801t = SwitchState.IN_PROGRESS;
            Logging.b("CameraCapturer", "switchCamera: Stopping session");
            this.v.j();
            this.v = null;
            this.g.post(new h(this, this.m));
            this.m = null;
            this.n = str;
            this.l = true;
            this.s = 1;
            N(0);
            Logging.b("CameraCapturer", "switchCamera done");
        }
    }

    static /* synthetic */ int t(CameraCapturer cameraCapturer) {
        int i = cameraCapturer.s;
        cameraCapturer.s = i - 1;
        return i;
    }

    protected abstract void M(CameraSession.a aVar, CameraSession.b bVar, Context context, u1 u1Var, String str, int i, int i2, int i3);

    @Override // org.webrtc.g0
    public void b(g0.c cVar, String str) {
        Logging.b("CameraCapturer", "switchCamera");
        this.g.post(new g(cVar, str));
    }

    @Override // org.webrtc.x1
    public void c(int i, int i2, int i3) {
        Logging.b("CameraCapturer", "changeCaptureFormat: " + i + "x" + i2 + "@" + i3);
        synchronized (this.k) {
            d();
            e(i, i2, i3);
        }
    }

    @Override // org.webrtc.x1
    public void d() {
        Logging.b("CameraCapturer", "Stop capture");
        synchronized (this.k) {
            while (this.l) {
                Logging.b("CameraCapturer", "Stop capture: Waiting for session to open");
                try {
                    this.k.wait();
                } catch (InterruptedException unused) {
                    Logging.i("CameraCapturer", "Stop capture interrupted while waiting for the session to open.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (this.m != null) {
                Logging.b("CameraCapturer", "Stop capture: Nulling session");
                this.v.j();
                this.v = null;
                this.g.post(new f(this, this.m));
                this.m = null;
                this.i.c();
            } else {
                Logging.b("CameraCapturer", "Stop capture: No session open");
            }
        }
        Logging.b("CameraCapturer", "Stop capture done");
    }

    @Override // org.webrtc.x1
    public void e(int i, int i2, int i3) {
        Logging.b("CameraCapturer", "startCapture: " + i + "x" + i2 + "@" + i3);
        if (this.h == null) {
            throw new RuntimeException("CameraCapturer must be initialized before calling startCapture.");
        }
        synchronized (this.k) {
            if (!this.l && this.m == null) {
                this.p = i;
                this.q = i2;
                this.r = i3;
                this.l = true;
                this.s = 3;
                N(0);
                return;
            }
            Logging.i("CameraCapturer", "Session already open");
        }
    }

    @Override // org.webrtc.x1
    public void f(u1 u1Var, Context context, h0 h0Var) {
        this.h = context;
        this.i = h0Var;
        this.j = u1Var;
        this.g = u1Var.k();
    }
}
