package org.webrtc;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class Camera1Session implements CameraSession {
    private static final Histogram m = Histogram.b("WebRTC.Android.Camera1.StartTimeMs", 1, 10000, 50);
    private static final Histogram n = Histogram.b("WebRTC.Android.Camera1.StopTimeMs", 1, 10000, 50);
    private static final Histogram o = Histogram.c("WebRTC.Android.Camera1.Resolution", d0.a.size());
    private final Handler a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraSession.b f6793b;
    private final boolean c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u1 f6794e;
    private final int f;
    private final Camera g;
    private final Camera.CameraInfo h;
    private final d0.c i;
    private final long j;
    private SessionState k;
    private boolean l;

    private enum SessionState {
        RUNNING,
        STOPPED
    }

    class a implements Camera.ErrorCallback {
        a() {
        }

        @Override // android.hardware.Camera.ErrorCallback
        public void onError(int i, Camera camera) {
            String str;
            if (i == 100) {
                str = "Camera server died!";
            } else {
                str = "Camera error: " + i;
            }
            Logging.d("Camera1Session", str);
            Camera1Session.this.v();
            if (i == 2) {
                Camera1Session.this.f6793b.c(Camera1Session.this);
            } else {
                Camera1Session.this.f6793b.b(Camera1Session.this, str);
            }
        }
    }

    class b implements Camera.PreviewCallback {
        b() {
        }

        public /* synthetic */ void a(byte[] bArr) {
            if (Camera1Session.this.k == SessionState.RUNNING) {
                Camera1Session.this.g.addCallbackBuffer(bArr);
            }
        }

        public /* synthetic */ void b(final byte[] bArr) {
            Camera1Session.this.a.post(new Runnable() { // from class: org.webrtc.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(bArr);
                }
            });
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(final byte[] bArr, Camera camera) {
            Camera1Session.this.m();
            if (camera != Camera1Session.this.g) {
                Logging.d("Camera1Session", "Callback from a different camera. This should never happen.");
                return;
            }
            if (Camera1Session.this.k != SessionState.RUNNING) {
                Logging.b("Camera1Session", "Bytebuffer frame captured but camera is no longer running.");
                return;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
            if (!Camera1Session.this.l) {
                Camera1Session.m.a((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera1Session.this.j));
                Camera1Session.this.l = true;
            }
            VideoFrame videoFrame = new VideoFrame(new NV21Buffer(bArr, Camera1Session.this.i.a, Camera1Session.this.i.f6855b, new Runnable() { // from class: org.webrtc.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(bArr);
                }
            }), Camera1Session.this.q(), nanos);
            Camera1Session.this.f6793b.e(Camera1Session.this, videoFrame);
            videoFrame.f();
        }
    }

    private Camera1Session(CameraSession.b bVar, boolean z, Context context, u1 u1Var, int i, Camera camera, Camera.CameraInfo cameraInfo, d0.c cVar, long j) {
        Logging.b("Camera1Session", "Create new camera1 session on camera " + i);
        this.a = new Handler();
        this.f6793b = bVar;
        this.c = z;
        this.d = context;
        this.f6794e = u1Var;
        this.f = i;
        this.g = camera;
        this.h = cameraInfo;
        this.i = cVar;
        this.j = j;
        u1Var.u(cVar.a, cVar.f6855b);
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (Thread.currentThread() != this.a.getLooper().getThread()) {
            throw new IllegalStateException("Wrong thread");
        }
    }

    public static void n(CameraSession.a aVar, CameraSession.b bVar, boolean z, Context context, u1 u1Var, String str, int i, int i2, int i3) {
        long jNanoTime = System.nanoTime();
        Logging.b("Camera1Session", "Open camera " + str);
        bVar.d();
        try {
            int i4 = a0.i(str);
            try {
                Camera cameraOpen = Camera.open(i4);
                if (cameraOpen == null) {
                    aVar.b(CameraSession.FailureType.ERROR, "Camera.open returned null for camera id = " + i4);
                    return;
                }
                try {
                    cameraOpen.setPreviewTexture(u1Var.l());
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i4, cameraInfo);
                    try {
                        Camera.Parameters parameters = cameraOpen.getParameters();
                        d0.c cVarO = o(parameters, i, i2, i3);
                        w(cameraOpen, parameters, cVarO, p(parameters, i, i2), z);
                        if (!z) {
                            int iA = cVarO.a();
                            for (int i5 = 0; i5 < 3; i5++) {
                                cameraOpen.addCallbackBuffer(ByteBuffer.allocateDirect(iA).array());
                            }
                        }
                        try {
                            cameraOpen.setDisplayOrientation(0);
                            aVar.a(new Camera1Session(bVar, z, context, u1Var, i4, cameraOpen, cameraInfo, cVarO, jNanoTime));
                        } catch (RuntimeException e2) {
                            cameraOpen.release();
                            aVar.b(CameraSession.FailureType.ERROR, e2.getMessage());
                        }
                    } catch (RuntimeException e3) {
                        cameraOpen.release();
                        aVar.b(CameraSession.FailureType.ERROR, e3.getMessage());
                    }
                } catch (IOException | RuntimeException e4) {
                    cameraOpen.release();
                    aVar.b(CameraSession.FailureType.ERROR, e4.getMessage());
                }
            } catch (RuntimeException e5) {
                aVar.b(CameraSession.FailureType.ERROR, e5.getMessage());
            }
        } catch (IllegalArgumentException e6) {
            aVar.b(CameraSession.FailureType.ERROR, e6.getMessage());
        }
    }

    private static d0.c o(Camera.Parameters parameters, int i, int i2, int i3) {
        List<d0.c.a> listF = a0.f(parameters.getSupportedPreviewFpsRange());
        Logging.b("Camera1Session", "Available fps ranges: " + listF);
        d0.c.a aVarA = d0.a(listF, i3);
        q1 q1VarB = d0.b(a0.g(parameters.getSupportedPreviewSizes()), i, i2);
        d0.c(o, q1VarB);
        return new d0.c(q1VarB.a, q1VarB.f6887b, aVarA);
    }

    private static q1 p(Camera.Parameters parameters, int i, int i2) {
        return d0.b(a0.g(parameters.getSupportedPictureSizes()), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q() {
        int iB = f0.b(this.d);
        if (this.h.facing == 0) {
            iB = 360 - iB;
        }
        return (this.h.orientation + iB) % 360;
    }

    private void s() {
        this.g.setPreviewCallbackWithBuffer(new b());
    }

    private void t() {
        this.f6794e.v(new VideoSink() { // from class: org.webrtc.d
            @Override // org.webrtc.VideoSink
            public final void a(VideoFrame videoFrame) {
                this.a.r(videoFrame);
            }
        });
    }

    private void u() {
        Logging.b("Camera1Session", "Start capturing");
        m();
        this.k = SessionState.RUNNING;
        this.g.setErrorCallback(new a());
        if (this.c) {
            t();
        } else {
            s();
        }
        try {
            this.g.startPreview();
        } catch (RuntimeException e2) {
            v();
            this.f6793b.b(this, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Logging.b("Camera1Session", "Stop internal");
        m();
        SessionState sessionState = this.k;
        SessionState sessionState2 = SessionState.STOPPED;
        if (sessionState == sessionState2) {
            Logging.b("Camera1Session", "Camera is already stopped");
            return;
        }
        this.k = sessionState2;
        this.f6794e.w();
        this.g.stopPreview();
        this.g.release();
        this.f6793b.a(this);
        Logging.b("Camera1Session", "Stop done");
    }

    private static void w(Camera camera, Camera.Parameters parameters, d0.c cVar, q1 q1Var, boolean z) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        d0.c.a aVar = cVar.c;
        parameters.setPreviewFpsRange(aVar.a, aVar.f6856b);
        parameters.setPreviewSize(cVar.a, cVar.f6855b);
        parameters.setPictureSize(q1Var.a, q1Var.f6887b);
        if (!z) {
            Objects.requireNonNull(cVar);
            parameters.setPreviewFormat(17);
        }
        if (parameters.isVideoStabilizationSupported()) {
            parameters.setVideoStabilization(true);
        }
        if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
        }
        camera.setParameters(parameters);
    }

    public /* synthetic */ void r(VideoFrame videoFrame) {
        m();
        if (this.k != SessionState.RUNNING) {
            Logging.b("Camera1Session", "Texture frame captured but camera is no longer running.");
            return;
        }
        if (!this.l) {
            m.a((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.j));
            this.l = true;
        }
        VideoFrame videoFrame2 = new VideoFrame(f0.a((v1) videoFrame.a(), this.h.facing == 1, 0), q(), videoFrame.e());
        this.f6793b.e(this, videoFrame2);
        videoFrame2.f();
    }

    @Override // org.webrtc.CameraSession
    public void stop() {
        Logging.b("Camera1Session", "Stop camera1 session on camera " + this.f);
        m();
        if (this.k != SessionState.STOPPED) {
            long jNanoTime = System.nanoTime();
            v();
            n.a((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime));
        }
    }
}
