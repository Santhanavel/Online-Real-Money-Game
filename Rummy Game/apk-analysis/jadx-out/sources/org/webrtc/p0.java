package org.webrtc;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: EglBase14Impl.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
class p0 implements o0 {
    private static final int h = Build.VERSION.SDK_INT;
    private EGLContext d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EGLConfig f6877e;
    private EGLDisplay f;
    private EGLSurface g = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: compiled from: EglBase14Impl.java */
    public static class a implements o0.a {
        private final EGLContext a;

        public a(EGLContext eGLContext) {
            this.a = eGLContext;
        }

        @Override // org.webrtc.o0.a
        public EGLContext a() {
            return this.a;
        }
    }

    public p0(EGLContext eGLContext, int[] iArr) {
        EGLDisplay eGLDisplayS = s();
        this.f = eGLDisplayS;
        this.f6877e = r(eGLDisplayS, iArr);
        int iH = l0.h(iArr);
        Logging.b("EglBase14Impl", "Using OpenGL ES version " + iH);
        this.d = n(eGLContext, this.f, this.f6877e, iH);
    }

    private void m() {
        if (this.f == EGL14.EGL_NO_DISPLAY || this.d == EGL14.EGL_NO_CONTEXT || this.f6877e == null) {
            throw new RuntimeException("This object has been released");
        }
    }

    private static EGLContext n(EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eGLContextEglCreateContext;
        if (eGLContext != null && eGLContext == EGL14.EGL_NO_CONTEXT) {
            throw new RuntimeException("Invalid sharedContext");
        }
        int[] iArr = {12440, i, 12344};
        if (eGLContext == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        synchronized (m0.a) {
            eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr, 0);
        }
        if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
            return eGLContextEglCreateContext;
        }
        throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    private void p(Object obj) {
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw new IllegalStateException("Input must be either a Surface or SurfaceTexture");
        }
        m();
        if (this.g != EGL14.EGL_NO_SURFACE) {
            throw new RuntimeException("Already has an EGLSurface");
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.f, this.f6877e, obj, new int[]{12344}, 0);
        this.g = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface != EGL14.EGL_NO_SURFACE) {
            return;
        }
        throw new GLException(EGL14.eglGetError(), "Failed to create window surface: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    private static EGLConfig r(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
            throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
        }
        if (iArr2[0] <= 0) {
            throw new RuntimeException("Unable to find any matching EGL config");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig != null) {
            return eGLConfig;
        }
        throw new RuntimeException("eglChooseConfig returned null");
    }

    private static EGLDisplay s() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    public static boolean t() {
        StringBuilder sb = new StringBuilder();
        sb.append("SDK version: ");
        sb.append(h);
        sb.append(". isEGL14Supported: ");
        sb.append(h >= 18);
        Logging.b("EglBase14Impl", sb.toString());
        return h >= 18;
    }

    @Override // org.webrtc.m0
    public int a() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.f, this.g, 12375, iArr, 0);
        return iArr[0];
    }

    @Override // org.webrtc.m0
    public void b(Surface surface) {
        p(surface);
    }

    @Override // org.webrtc.m0
    public void d() {
        m();
        if (this.g == EGL14.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't swap buffers");
        }
        synchronized (m0.a) {
            EGL14.eglSwapBuffers(this.f, this.g);
        }
    }

    @Override // org.webrtc.m0
    public void e(SurfaceTexture surfaceTexture) {
        p(surfaceTexture);
    }

    @Override // org.webrtc.m0
    public void f() {
        m();
        if (this.g == EGL14.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't make current");
        }
        synchronized (m0.a) {
            if (!EGL14.eglMakeCurrent(this.f, this.g, this.g, this.d)) {
                throw new GLException(EGL14.eglGetError(), "eglMakeCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
            }
        }
    }

    @Override // org.webrtc.m0
    public void g() {
        synchronized (m0.a) {
            if (!EGL14.eglMakeCurrent(this.f, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)) {
                throw new GLException(EGL14.eglGetError(), "eglDetachCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
            }
        }
    }

    @Override // org.webrtc.m0
    public int h() {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.f, this.g, 12374, iArr, 0);
        return iArr[0];
    }

    @Override // org.webrtc.m0
    public void i(long j) {
        m();
        if (this.g == EGL14.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't swap buffers");
        }
        synchronized (m0.a) {
            EGLExt.eglPresentationTimeANDROID(this.f, this.g, j);
            EGL14.eglSwapBuffers(this.f, this.g);
        }
    }

    @Override // org.webrtc.m0
    public void j() {
        EGLSurface eGLSurface = this.g;
        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.f, eGLSurface);
            this.g = EGL14.EGL_NO_SURFACE;
        }
    }

    @Override // org.webrtc.m0
    public boolean k() {
        return this.g != EGL14.EGL_NO_SURFACE;
    }

    @Override // org.webrtc.m0
    public void l() {
        o(1, 1);
    }

    public void o(int i, int i2) {
        m();
        if (this.g != EGL14.EGL_NO_SURFACE) {
            throw new RuntimeException("Already has an EGLSurface");
        }
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.f, this.f6877e, new int[]{12375, i, 12374, i2, 12344}, 0);
        this.g = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
            return;
        }
        throw new GLException(EGL14.eglGetError(), "Failed to create pixel buffer surface with size " + i + "x" + i2 + ": 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    @Override // org.webrtc.m0
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a c() {
        return new a(this.d);
    }

    @Override // org.webrtc.m0
    public void release() {
        m();
        j();
        g();
        synchronized (m0.a) {
            EGL14.eglDestroyContext(this.f, this.d);
        }
        EGL14.eglReleaseThread();
        EGL14.eglTerminate(this.f);
        this.d = EGL14.EGL_NO_CONTEXT;
        this.f = EGL14.EGL_NO_DISPLAY;
        this.f6877e = null;
    }
}
