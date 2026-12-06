package org.webrtc;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes4.dex */
public class SurfaceViewRenderer extends SurfaceView implements SurfaceHolder.Callback, VideoSink, RendererCommon.c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RendererCommon.d f6835b;
    private final t1 c;
    private RendererCommon.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6836e;
    private int f;
    private boolean g;
    private int h;
    private int i;

    public SurfaceViewRenderer(Context context) {
        super(context);
        this.f6835b = new RendererCommon.d();
        String resourceName = getResourceName();
        this.a = resourceName;
        this.c = new t1(resourceName);
        getHolder().addCallback(this);
        getHolder().addCallback(this.c);
    }

    private void g(String str) {
        Logging.b("SurfaceViewRenderer", this.a + ": " + str);
    }

    private String getResourceName() {
        try {
            return getResources().getResourceEntryName(getId());
        } catch (Resources.NotFoundException unused) {
            return "";
        }
    }

    private void h(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    private void j() {
        w1.b();
        if (!this.g || this.f6836e == 0 || this.f == 0 || getWidth() == 0 || getHeight() == 0) {
            this.i = 0;
            this.h = 0;
            getHolder().setSizeFromLayout();
            return;
        }
        float width = getWidth() / getHeight();
        int i = this.f6836e;
        int i2 = this.f;
        if (i / i2 > width) {
            i = (int) (i2 * width);
        } else {
            i2 = (int) (i / width);
        }
        int iMin = Math.min(getWidth(), i);
        int iMin2 = Math.min(getHeight(), i2);
        g("updateSurfaceSize. Layout size: " + getWidth() + "x" + getHeight() + ", frame size: " + this.f6836e + "x" + this.f + ", requested surface size: " + iMin + "x" + iMin2 + ", old surface size: " + this.h + "x" + this.i);
        if (iMin == this.h && iMin2 == this.i) {
            return;
        }
        this.h = iMin;
        this.i = iMin2;
        getHolder().setFixedSize(iMin, iMin2);
    }

    @Override // org.webrtc.VideoSink
    public void a(VideoFrame videoFrame) {
        this.c.a(videoFrame);
    }

    @Override // org.webrtc.RendererCommon.c
    public void b() {
        RendererCommon.c cVar = this.d;
        if (cVar != null) {
            cVar.b();
        }
    }

    @Override // org.webrtc.RendererCommon.c
    public void c(final int i, int i2, int i3) {
        RendererCommon.c cVar = this.d;
        if (cVar != null) {
            cVar.c(i, i2, i3);
        }
        final int i4 = (i3 == 0 || i3 == 180) ? i : i2;
        if (i3 == 0 || i3 == 180) {
            i = i2;
        }
        h(new Runnable() { // from class: org.webrtc.q
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f(i4, i);
            }
        });
    }

    public void d(m0.b bVar, RendererCommon.c cVar) {
        e(bVar, cVar, m0.f6871b, new s0());
    }

    public void e(m0.b bVar, RendererCommon.c cVar, int[] iArr, RendererCommon.b bVar2) {
        w1.b();
        this.d = cVar;
        this.f6836e = 0;
        this.f = 0;
        this.c.D(bVar, this, iArr, bVar2);
    }

    public /* synthetic */ void f(int i, int i2) {
        this.f6836e = i;
        this.f = i2;
        j();
        requestLayout();
    }

    public void i() {
        this.c.w();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w1.b();
        this.c.B((i3 - i) / (i4 - i2));
        j();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        w1.b();
        Point pointA = this.f6835b.a(i, i2, this.f6836e, this.f);
        setMeasuredDimension(pointA.x, pointA.y);
        g("onMeasure(). New size: " + pointA.x + "x" + pointA.y);
    }

    public void setEnableHardwareScaler(boolean z) {
        w1.b();
        this.g = z;
        j();
    }

    public void setFpsReduction(float f) {
        this.c.A(f);
    }

    public void setMirror(boolean z) {
        this.c.C(z);
    }

    public void setScalingType(RendererCommon.ScalingType scalingType) {
        w1.b();
        this.f6835b.b(scalingType);
        requestLayout();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        w1.b();
        this.i = 0;
        this.h = 0;
        j();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public SurfaceViewRenderer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6835b = new RendererCommon.d();
        String resourceName = getResourceName();
        this.a = resourceName;
        this.c = new t1(resourceName);
        getHolder().addCallback(this);
        getHolder().addCallback(this.c);
    }
}
