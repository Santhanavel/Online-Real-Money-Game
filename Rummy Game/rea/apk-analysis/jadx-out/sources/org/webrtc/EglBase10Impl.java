package org.webrtc;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLException;
import android.view.Surface;
import android.view.SurfaceHolder;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes4.dex */
class EglBase10Impl implements n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EGLContext f6805e;
    private EGLConfig f;
    private EGLDisplay g;
    private EGLSurface h = EGL10.EGL_NO_SURFACE;
    private final EGL10 d = (EGL10) EGLContext.getEGL();

    class a implements SurfaceHolder {
        private final Surface a;

        a(EglBase10Impl eglBase10Impl, Surface surface) {
            this.a = surface;
        }

        @Override // android.view.SurfaceHolder
        public void addCallback(SurfaceHolder.Callback callback) {
        }

        @Override // android.view.SurfaceHolder
        public Surface getSurface() {
            return this.a;
        }

        @Override // android.view.SurfaceHolder
        public Rect getSurfaceFrame() {
            return null;
        }

        @Override // android.view.SurfaceHolder
        public boolean isCreating() {
            return false;
        }

        @Override // android.view.SurfaceHolder
        public Canvas lockCanvas() {
            return null;
        }

        @Override // android.view.SurfaceHolder
        public Canvas lockCanvas(Rect rect) {
            return null;
        }

        @Override // android.view.SurfaceHolder
        public void removeCallback(SurfaceHolder.Callback callback) {
        }

        @Override // android.view.SurfaceHolder
        public void setFixedSize(int i, int i2) {
        }

        @Override // android.view.SurfaceHolder
        public void setFormat(int i) {
        }

        @Override // android.view.SurfaceHolder
        public void setKeepScreenOn(boolean z) {
        }

        @Override // android.view.SurfaceHolder
        public void setSizeFromLayout() {
        }

        @Override // android.view.SurfaceHolder
        @Deprecated
        public void setType(int i) {
        }

        @Override // android.view.SurfaceHolder
        public void unlockCanvasAndPost(Canvas canvas) {
        }
    }

    private static class b implements n0.a {
        private final EGLContext a;

        public b(EGL10 egl10, EGLContext eGLContext, EGLConfig eGLConfig) {
            this.a = eGLContext;
        }

        @Override // org.webrtc.n0.a
        public EGLContext a() {
            return this.a;
        }
    }

    public EglBase10Impl(EGLContext eGLContext, int[] iArr) {
        EGLDisplay eGLDisplayR = r();
        this.g = eGLDisplayR;
        this.f = q(this.d, eGLDisplayR, iArr);
        int iH = l0.h(iArr);
        Logging.b("EglBase10Impl", "Using OpenGL ES version " + iH);
        this.f6805e = n(eGLContext, this.g, this.f, iH);
    }

    private void m() {
        if (this.g == EGL10.EGL_NO_DISPLAY || this.f6805e == EGL10.EGL_NO_CONTEXT || this.f == null) {
            throw new RuntimeException("This object has been released");
        }
    }

    private EGLContext n(EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eGLContextEglCreateContext;
        if (eGLContext != null && eGLContext == EGL10.EGL_NO_CONTEXT) {
            throw new RuntimeException("Invalid sharedContext");
        }
        int[] iArr = {12440, i, 12344};
        if (eGLContext == null) {
            eGLContext = EGL10.EGL_NO_CONTEXT;
        }
        synchronized (m0.a) {
            eGLContextEglCreateContext = this.d.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }
        if (eGLContextEglCreateContext != EGL10.EGL_NO_CONTEXT) {
            return eGLContextEglCreateContext;
        }
        throw new GLException(this.d.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(this.d.eglGetError()));
    }

    private static native long nativeGetCurrentNativeEGLContext();

    private void p(Object obj) {
        if (!(obj instanceof SurfaceHolder) && !(obj instanceof SurfaceTexture)) {
            throw new IllegalStateException("Input must be either a SurfaceHolder or SurfaceTexture");
        }
        m();
        if (this.h != EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("Already has an EGLSurface");
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = this.d.eglCreateWindowSurface(this.g, this.f, obj, new int[]{12344});
        this.h = eGLSurfaceEglCreateWindowSurface;
        if (eGLSurfaceEglCreateWindowSurface != EGL10.EGL_NO_SURFACE) {
            return;
        }
        throw new GLException(this.d.eglGetError(), "Failed to create window surface: 0x" + Integer.toHexString(this.d.eglGetError()));
    }

    private static EGLConfig q(EGL10 egl10, EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, 1, iArr2)) {
            throw new GLException(egl10.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(egl10.eglGetError()));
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

    private EGLDisplay r() {
        EGLDisplay eGLDisplayEglGetDisplay = this.d.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            throw new GLException(this.d.eglGetError(), "Unable to get EGL10 display: 0x" + Integer.toHexString(this.d.eglGetError()));
        }
        if (this.d.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            return eGLDisplayEglGetDisplay;
        }
        throw new GLException(this.d.eglGetError(), "Unable to initialize EGL10: 0x" + Integer.toHexString(this.d.eglGetError()));
    }

    @Override // org.webrtc.m0
    public int a() {
        int[] iArr = new int[1];
        this.d.eglQuerySurface(this.g, this.h, 12375, iArr);
        return iArr[0];
    }

    @Override // org.webrtc.m0
    public void b(Surface surface) {
        p(new a(this, surface));
    }

    @Override // org.webrtc.m0
    public m0.b c() {
        return new b(this.d, this.f6805e, this.f);
    }

    @Override // org.webrtc.m0
    public void d() {
        m();
        if (this.h == EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't swap buffers");
        }
        synchronized (m0.a) {
            this.d.eglSwapBuffers(this.g, this.h);
        }
    }

    @Override // org.webrtc.m0
    public void e(SurfaceTexture surfaceTexture) {
        p(surfaceTexture);
    }

    @Override // org.webrtc.m0
    public void f() {
        m();
        if (this.h == EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't make current");
        }
        synchronized (m0.a) {
            if (!this.d.eglMakeCurrent(this.g, this.h, this.h, this.f6805e)) {
                throw new GLException(this.d.eglGetError(), "eglMakeCurrent failed: 0x" + Integer.toHexString(this.d.eglGetError()));
            }
        }
    }

    @Override // org.webrtc.m0
    public void g() {
        synchronized (m0.a) {
            if (!this.d.eglMakeCurrent(this.g, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT)) {
                throw new GLException(this.d.eglGetError(), "eglDetachCurrent failed: 0x" + Integer.toHexString(this.d.eglGetError()));
            }
        }
    }

    @Override // org.webrtc.m0
    public int h() {
        int[] iArr = new int[1];
        this.d.eglQuerySurface(this.g, this.h, 12374, iArr);
        return iArr[0];
    }

    @Override // org.webrtc.m0
    public void i(long j) {
        d();
    }

    @Override // org.webrtc.m0
    public void j() {
        EGLSurface eGLSurface = this.h;
        if (eGLSurface != EGL10.EGL_NO_SURFACE) {
            this.d.eglDestroySurface(this.g, eGLSurface);
            this.h = EGL10.EGL_NO_SURFACE;
        }
    }

    @Override // org.webrtc.m0
    public boolean k() {
        return this.h != EGL10.EGL_NO_SURFACE;
    }

    @Override // org.webrtc.m0
    public void l() {
        o(1, 1);
    }

    public void o(int i, int i2) {
        m();
        if (this.h != EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("Already has an EGLSurface");
        }
        EGLSurface eGLSurfaceEglCreatePbufferSurface = this.d.eglCreatePbufferSurface(this.g, this.f, new int[]{12375, i, 12374, i2, 12344});
        this.h = eGLSurfaceEglCreatePbufferSurface;
        if (eGLSurfaceEglCreatePbufferSurface != EGL10.EGL_NO_SURFACE) {
            return;
        }
        throw new GLException(this.d.eglGetError(), "Failed to create pixel buffer surface with size " + i + "x" + i2 + ": 0x" + Integer.toHexString(this.d.eglGetError()));
    }

    @Override // org.webrtc.m0
    public void release() {
        m();
        j();
        g();
        this.d.eglDestroyContext(this.g, this.f6805e);
        this.d.eglTerminate(this.g);
        this.f6805e = EGL10.EGL_NO_CONTEXT;
        this.g = EGL10.EGL_NO_DISPLAY;
        this.f = null;
    }
}
