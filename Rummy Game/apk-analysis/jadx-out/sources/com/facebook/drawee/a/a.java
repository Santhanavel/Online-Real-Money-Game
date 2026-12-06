package com.facebook.drawee.a;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.a.b.b;
import com.facebook.drawee.drawable.p;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DebugControllerOverlayDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements b {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2694b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2695e;
    private String f;
    private p.b g;
    private int i;
    private int j;
    private int p;
    private int q;
    private int r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2696t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f2697u;
    private String v;
    private HashMap<String, String> h = new HashMap<>();
    private int k = 80;
    private final Paint l = new Paint(1);
    private final Matrix m = new Matrix();
    private final Rect n = new Rect();
    private final RectF o = new RectF();
    private int w = -1;
    private int x = 0;

    public a() {
        h();
    }

    private void b(Canvas canvas, String str, Object obj) {
        d(canvas, str, String.valueOf(obj), -1);
    }

    private void c(Canvas canvas, String str, String str2) {
        d(canvas, str, str2, -1);
    }

    private void d(Canvas canvas, String str, String str2, int i) {
        String str3 = str + ": ";
        float fMeasureText = this.l.measureText(str3);
        float fMeasureText2 = this.l.measureText(str2);
        this.l.setColor(1711276032);
        int i2 = this.s;
        int i3 = this.f2696t;
        canvas.drawRect(i2 - 4, i3 + 8, i2 + fMeasureText + fMeasureText2 + 4.0f, i3 + this.r + 8, this.l);
        this.l.setColor(-1);
        canvas.drawText(str3, this.s, this.f2696t, this.l);
        this.l.setColor(i);
        canvas.drawText(str2, this.s + fMeasureText, this.f2696t, this.l);
        this.f2696t += this.r;
    }

    private static String f(String str, Object... objArr) {
        return objArr == null ? str : String.format(Locale.US, str, objArr);
    }

    private void g(Rect rect, int i, int i2) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i2, rect.height() / i)));
        this.l.setTextSize(iMin);
        int i3 = iMin + 8;
        this.r = i3;
        if (this.k == 80) {
            this.r = i3 * (-1);
        }
        this.p = rect.left + 10;
        this.q = this.k == 80 ? rect.bottom - 10 : rect.top + 10 + 10;
    }

    @Override // com.facebook.drawee.a.b.b
    public void a(long j) {
        this.f2697u = j;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(2.0f);
        this.l.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.l);
        this.l.setStyle(Paint.Style.FILL);
        this.l.setColor(this.x);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.l);
        this.l.setStyle(Paint.Style.FILL);
        this.l.setStrokeWidth(0.0f);
        this.l.setColor(-1);
        this.s = this.p;
        this.f2696t = this.q;
        String str = this.f2694b;
        if (str != null) {
            c(canvas, "IDs", f("%s, %s", this.a, str));
        } else {
            c(canvas, "ID", this.a);
        }
        c(canvas, "D", f("%dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height())));
        d(canvas, "I", f("%dx%d", Integer.valueOf(this.c), Integer.valueOf(this.d)), e(this.c, this.d, this.g));
        c(canvas, "I", f("%d KiB", Integer.valueOf(this.f2695e / 1024)));
        String str2 = this.f;
        if (str2 != null) {
            c(canvas, "i format", str2);
        }
        int i = this.i;
        if (i > 0) {
            c(canvas, "anim", f("f %d, l %d", Integer.valueOf(i), Integer.valueOf(this.j)));
        }
        p.b bVar = this.g;
        if (bVar != null) {
            b(canvas, "scale", bVar);
        }
        long j = this.f2697u;
        if (j >= 0) {
            c(canvas, "t", f("%d ms", Long.valueOf(j)));
        }
        String str3 = this.v;
        if (str3 != null) {
            d(canvas, "origin", str3, this.w);
        }
        for (Map.Entry<String, String> entry : this.h.entrySet()) {
            c(canvas, entry.getKey(), entry.getValue());
        }
    }

    int e(int i, int i2, p.b bVar) {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i > 0 && i2 > 0) {
            if (bVar != null) {
                Rect rect = this.n;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.m.reset();
                bVar.getTransform(this.m, this.n, i, i2, 0.0f, 0.0f);
                RectF rectF = this.o;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i;
                rectF.bottom = i2;
                this.m.mapRect(rectF);
                int iWidth2 = (int) this.o.width();
                int iHeight2 = (int) this.o.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            }
            float f = iWidth;
            float f3 = f * 0.1f;
            float f4 = f * 0.5f;
            float f5 = iHeight;
            float f6 = 0.1f * f5;
            float f7 = f5 * 0.5f;
            int iAbs = Math.abs(i - iWidth);
            int iAbs2 = Math.abs(i2 - iHeight);
            float f8 = iAbs;
            if (f8 < f3 && iAbs2 < f6) {
                return -16711936;
            }
            if (f8 < f4 && iAbs2 < f7) {
                return -256;
            }
        }
        return -65536;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h() {
        this.c = -1;
        this.d = -1;
        this.f2695e = -1;
        this.h = new HashMap<>();
        this.i = -1;
        this.j = -1;
        this.f = null;
        i(null);
        this.f2697u = -1L;
        this.v = null;
        this.w = -1;
        invalidateSelf();
    }

    public void i(String str) {
        if (str == null) {
            str = "none";
        }
        this.a = str;
        invalidateSelf();
    }

    public void j(int i, int i2) {
        this.c = i;
        this.d = i2;
        invalidateSelf();
    }

    public void k(int i) {
        this.f2695e = i;
    }

    public void l(String str, int i) {
        this.v = str;
        this.w = i;
        invalidateSelf();
    }

    public void m(p.b bVar) {
        this.g = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        g(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
