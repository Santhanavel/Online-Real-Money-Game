package com.clevertap.android.sdk.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class GifImageView extends AppCompatImageView implements Runnable {
    private boolean c;
    private c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f2496e;
    private Thread f;
    private e g;
    private long h;
    private com.clevertap.android.sdk.gif.a i;
    private final Handler j;
    private boolean k;
    private boolean l;
    private Bitmap m;
    private final Runnable n;
    private final Runnable o;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GifImageView.this.m = null;
            GifImageView.this.i = null;
            GifImageView.this.f = null;
            GifImageView.this.l = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GifImageView.this.m == null || GifImageView.this.m.isRecycled()) {
                return;
            }
            GifImageView gifImageView = GifImageView.this;
            gifImageView.setImageBitmap(gifImageView.m);
            GifImageView.this.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    public interface c {
        void a();
    }

    public interface d {
        void a();
    }

    public interface e {
        Bitmap a(Bitmap bitmap);
    }

    public GifImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = null;
        this.f2496e = null;
        this.g = null;
        this.h = -1L;
        this.j = new Handler(Looper.getMainLooper());
        this.n = new a();
        this.o = new b();
    }

    private boolean h() {
        return (this.c || this.k) && this.i != null && this.f == null;
    }

    private void l() {
        if (h()) {
            Thread thread = new Thread(this);
            this.f = thread;
            thread.start();
        }
    }

    public int getFrameCount() {
        return this.i.g();
    }

    public long getFramesDisplayDuration() {
        return this.h;
    }

    public int getGifHeight() {
        return this.i.i();
    }

    public int getGifWidth() {
        return this.i.m();
    }

    public d getOnAnimationStop() {
        return this.f2496e;
    }

    public e getOnFrameAvailable() {
        return this.g;
    }

    public void i() {
        this.c = false;
        this.k = false;
        this.l = true;
        m();
        this.j.post(this.n);
    }

    public void j(int i) {
        if (this.i.e() == i || !this.i.w(i - 1) || this.c) {
            return;
        }
        this.k = true;
        l();
    }

    public void k() {
        this.c = true;
        l();
    }

    public void m() {
        this.c = false;
        Thread thread = this.f;
        if (thread != null) {
            thread.interrupt();
            this.f = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jNanoTime;
        c cVar = this.d;
        if (cVar != null) {
            cVar.a();
        }
        do {
            if (!this.c && !this.k) {
                break;
            }
            boolean zA = this.i.a();
            try {
                long jNanoTime2 = System.nanoTime();
                Bitmap bitmapL = this.i.l();
                this.m = bitmapL;
                if (this.g != null) {
                    this.m = this.g.a(bitmapL);
                }
                jNanoTime = (System.nanoTime() - jNanoTime2) / 1000000;
                try {
                    this.j.post(this.o);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused) {
                }
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused2) {
                jNanoTime = 0;
            }
            this.k = false;
            if (!this.c || !zA) {
                this.c = false;
                break;
            } else {
                try {
                    int iK = (int) (((long) this.i.k()) - jNanoTime);
                    if (iK > 0) {
                        Thread.sleep(this.h > 0 ? this.h : iK);
                    }
                } catch (InterruptedException unused3) {
                }
            }
        } while (this.c);
        if (this.l) {
            this.j.post(this.n);
        }
        this.f = null;
        d dVar = this.f2496e;
        if (dVar != null) {
            dVar.a();
        }
    }

    public void setBytes(byte[] bArr) {
        com.clevertap.android.sdk.gif.a aVar = new com.clevertap.android.sdk.gif.a();
        this.i = aVar;
        try {
            aVar.n(bArr);
            if (this.c) {
                l();
            } else {
                j(0);
            }
        } catch (Exception unused) {
            this.i = null;
        }
    }

    public void setFramesDisplayDuration(long j) {
        this.h = j;
    }

    public void setOnAnimationStart(c cVar) {
        this.d = cVar;
    }

    public void setOnAnimationStop(d dVar) {
        this.f2496e = dVar;
    }

    public void setOnFrameAvailable(e eVar) {
        this.g = eVar;
    }
}
