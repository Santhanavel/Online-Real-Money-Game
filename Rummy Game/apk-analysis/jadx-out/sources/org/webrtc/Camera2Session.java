package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Range;
import android.view.Surface;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
class Camera2Session implements CameraSession {
    private static final Histogram v = Histogram.b("WebRTC.Android.Camera2.StartTimeMs", 1, 10000, 50);
    private static final Histogram w = Histogram.b("WebRTC.Android.Camera2.StopTimeMs", 1, 10000, 50);
    private static final Histogram x = Histogram.c("WebRTC.Android.Camera2.Resolution", d0.a.size());
    private final Handler a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraSession.a f6795b;
    private final CameraSession.b c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CameraManager f6796e;
    private final u1 f;
    private final String g;
    private final int h;
    private final int i;
    private final int j;
    private CameraCharacteristics k;
    private int l;
    private boolean m;
    private int n;
    private d0.c o;
    private CameraDevice p;
    private Surface q;
    private CameraCaptureSession r;
    private SessionState s = SessionState.RUNNING;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6797t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f6798u;

    private enum SessionState {
        RUNNING,
        STOPPED
    }

    private static class b extends CameraCaptureSession.CaptureCallback {
        private b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            Logging.b("Camera2Session", "Capture failed: " + captureFailure);
        }
    }

    private class c extends CameraDevice.StateCallback {
        private c() {
        }

        private String a(int i) {
            if (i == 1) {
                return "Camera device is in use already.";
            }
            if (i == 2) {
                return "Camera device could not be opened because there are too many other open camera devices.";
            }
            if (i == 3) {
                return "Camera device could not be opened due to a device policy.";
            }
            if (i == 4) {
                return "Camera device has encountered a fatal error.";
            }
            if (i == 5) {
                return "Camera service has encountered a fatal error.";
            }
            return "Unknown camera error: " + i;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Camera2Session.this.z();
            Logging.b("Camera2Session", "Camera device closed.");
            Camera2Session.this.c.a(Camera2Session.this);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Camera2Session.this.z();
            boolean z = Camera2Session.this.r == null && Camera2Session.this.s != SessionState.STOPPED;
            Camera2Session.this.s = SessionState.STOPPED;
            Camera2Session.this.G();
            if (z) {
                Camera2Session.this.f6795b.b(CameraSession.FailureType.DISCONNECTED, "Camera disconnected / evicted.");
            } else {
                Camera2Session.this.c.c(Camera2Session.this);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            Camera2Session.this.z();
            Camera2Session.this.E(a(i));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Camera2Session.this.z();
            Logging.b("Camera2Session", "Camera opened.");
            Camera2Session.this.p = cameraDevice;
            Camera2Session.this.f.u(Camera2Session.this.o.a, Camera2Session.this.o.f6855b);
            Camera2Session.this.q = new Surface(Camera2Session.this.f.l());
            try {
                cameraDevice.createCaptureSession(Arrays.asList(Camera2Session.this.q), new d(), Camera2Session.this.a);
            } catch (CameraAccessException e2) {
                Camera2Session.this.E("Failed to create capture session. " + e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class d extends CameraCaptureSession.StateCallback {
        private d() {
        }

        private void a(CaptureRequest.Builder builder) {
            for (int i : (int[]) Camera2Session.this.k.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES)) {
                if (i == 3) {
                    builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                    Logging.b("Camera2Session", "Using continuous video auto-focus.");
                    return;
                }
            }
            Logging.b("Camera2Session", "Auto-focus is not available.");
        }

        private void b(CaptureRequest.Builder builder) {
            int[] iArr = (int[]) Camera2Session.this.k.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 1) {
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                        Logging.b("Camera2Session", "Using optical stabilization.");
                        return;
                    }
                }
            }
            int[] iArr2 = (int[]) Camera2Session.this.k.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
            if (iArr2 != null) {
                for (int i2 : iArr2) {
                    if (i2 == 1) {
                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                        Logging.b("Camera2Session", "Using video stabilization.");
                        return;
                    }
                }
            }
            Logging.b("Camera2Session", "Stabilization not available.");
        }

        public /* synthetic */ void c(VideoFrame videoFrame) {
            Camera2Session.this.z();
            if (Camera2Session.this.s != SessionState.RUNNING) {
                Logging.b("Camera2Session", "Texture frame captured but camera is no longer running.");
                return;
            }
            if (!Camera2Session.this.f6797t) {
                Camera2Session.this.f6797t = true;
                Camera2Session.v.a((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera2Session.this.f6798u));
            }
            VideoFrame videoFrame2 = new VideoFrame(f0.a((v1) videoFrame.a(), Camera2Session.this.m, -Camera2Session.this.l), Camera2Session.this.C(), videoFrame.e());
            Camera2Session.this.c.e(Camera2Session.this, videoFrame2);
            videoFrame2.f();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Camera2Session.this.z();
            cameraCaptureSession.close();
            Camera2Session.this.E("Failed to configure capture session.");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Camera2Session.this.z();
            Logging.b("Camera2Session", "Camera capture session configured.");
            Camera2Session.this.r = cameraCaptureSession;
            try {
                CaptureRequest.Builder builderCreateCaptureRequest = Camera2Session.this.p.createCaptureRequest(3);
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(Camera2Session.this.o.c.a / Camera2Session.this.n), Integer.valueOf(Camera2Session.this.o.c.f6856b / Camera2Session.this.n)));
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
                b(builderCreateCaptureRequest);
                a(builderCreateCaptureRequest);
                builderCreateCaptureRequest.addTarget(Camera2Session.this.q);
                cameraCaptureSession.setRepeatingRequest(builderCreateCaptureRequest.build(), new b(), Camera2Session.this.a);
                Camera2Session.this.f.v(new VideoSink() { // from class: org.webrtc.e
                    @Override // org.webrtc.VideoSink
                    public final void a(VideoFrame videoFrame) {
                        this.a.c(videoFrame);
                    }
                });
                Logging.b("Camera2Session", "Camera device successfully started.");
                Camera2Session.this.f6795b.a(Camera2Session.this);
            } catch (CameraAccessException e2) {
                Camera2Session.this.E("Failed to start capture request. " + e2);
            }
        }
    }

    private Camera2Session(CameraSession.a aVar, CameraSession.b bVar, Context context, CameraManager cameraManager, u1 u1Var, String str, int i, int i2, int i3) {
        Logging.b("Camera2Session", "Create new camera2 session on camera " + str);
        this.f6798u = System.nanoTime();
        this.a = new Handler();
        this.f6795b = aVar;
        this.c = bVar;
        this.d = context;
        this.f6796e = cameraManager;
        this.f = u1Var;
        this.g = str;
        this.h = i;
        this.i = i2;
        this.j = i3;
        F();
    }

    public static void A(CameraSession.a aVar, CameraSession.b bVar, Context context, CameraManager cameraManager, u1 u1Var, String str, int i, int i2, int i3) {
        new Camera2Session(aVar, bVar, context, cameraManager, u1Var, str, i, i2, i3);
    }

    private void B() {
        z();
        Range[] rangeArr = (Range[]) this.k.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        int i = c0.i(rangeArr);
        this.n = i;
        List<d0.c.a> listF = c0.f(rangeArr, i);
        List<q1> listL = c0.l(this.k);
        Logging.b("Camera2Session", "Available preview sizes: " + listL);
        Logging.b("Camera2Session", "Available fps ranges: " + listF);
        if (listF.isEmpty() || listL.isEmpty()) {
            E("No supported capture formats.");
            return;
        }
        d0.c.a aVarA = d0.a(listF, this.j);
        q1 q1VarB = d0.b(listL, this.h, this.i);
        d0.c(x, q1VarB);
        this.o = new d0.c(q1VarB.a, q1VarB.f6887b, aVarA);
        Logging.b("Camera2Session", "Using capture format: " + this.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C() {
        int iB = f0.b(this.d);
        if (!this.m) {
            iB = 360 - iB;
        }
        return (this.l + iB) % 360;
    }

    private void D() {
        z();
        Logging.b("Camera2Session", "Opening camera " + this.g);
        this.c.d();
        try {
            this.f6796e.openCamera(this.g, new c(), this.a);
        } catch (CameraAccessException | IllegalArgumentException e2) {
            E("Failed to open camera: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(String str) {
        z();
        Logging.d("Camera2Session", "Error: " + str);
        boolean z = this.r == null && this.s != SessionState.STOPPED;
        this.s = SessionState.STOPPED;
        G();
        if (z) {
            this.f6795b.b(CameraSession.FailureType.ERROR, str);
        } else {
            this.c.b(this, str);
        }
    }

    private void F() {
        z();
        Logging.b("Camera2Session", "start");
        try {
            CameraCharacteristics cameraCharacteristics = this.f6796e.getCameraCharacteristics(this.g);
            this.k = cameraCharacteristics;
            this.l = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            this.m = ((Integer) this.k.get(CameraCharacteristics.LENS_FACING)).intValue() == 0;
            B();
            if (this.o == null) {
                return;
            }
            D();
        } catch (CameraAccessException | IllegalArgumentException e2) {
            E("getCameraCharacteristics(): " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        Logging.b("Camera2Session", "Stop internal");
        z();
        this.f.w();
        CameraCaptureSession cameraCaptureSession = this.r;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.r = null;
        }
        Surface surface = this.q;
        if (surface != null) {
            surface.release();
            this.q = null;
        }
        CameraDevice cameraDevice = this.p;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.p = null;
        }
        Logging.b("Camera2Session", "Stop done");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (Thread.currentThread() != this.a.getLooper().getThread()) {
            throw new IllegalStateException("Wrong thread");
        }
    }

    @Override // org.webrtc.CameraSession
    public void stop() {
        Logging.b("Camera2Session", "Stop camera2 session on camera " + this.g);
        z();
        if (this.s != SessionState.STOPPED) {
            long jNanoTime = System.nanoTime();
            this.s = SessionState.STOPPED;
            G();
            w.a((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime));
        }
    }
}
