package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: compiled from: FadeDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends com.facebook.drawee.drawable.a {
    private final Drawable[] i;
    private final boolean j;
    private final int k;
    private final int l;
    int m;
    int n;
    long o;
    int[] p;
    int[] q;
    int r;
    boolean[] s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f2745t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f2746u;
    private boolean v;
    private boolean w;
    private boolean x;

    /* JADX INFO: compiled from: FadeDrawable.java */
    public interface a {
        void a();

        void b();

        void c();
    }

    public f(Drawable[] drawableArr, boolean z, int i) {
        super(drawableArr);
        this.x = true;
        p1.b.d.c.k.j(drawableArr.length >= 1, "At least one layer required!");
        this.i = drawableArr;
        this.p = new int[drawableArr.length];
        this.q = new int[drawableArr.length];
        this.r = 255;
        this.s = new boolean[drawableArr.length];
        this.f2745t = 0;
        this.j = z;
        this.k = z ? 255 : 0;
        this.l = i;
        q();
    }

    private void g(Canvas canvas, Drawable drawable, int i) {
        if (drawable == null || i <= 0) {
            return;
        }
        this.f2745t++;
        if (this.x) {
            drawable.mutate();
        }
        drawable.setAlpha(i);
        this.f2745t--;
        drawable.draw(canvas);
    }

    private void n() {
        if (this.v) {
            this.v = false;
            a aVar = this.f2746u;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    private void o() {
        int i;
        if (!this.v && (i = this.l) >= 0) {
            boolean[] zArr = this.s;
            if (i < zArr.length && zArr[i]) {
                this.v = true;
                a aVar = this.f2746u;
                if (aVar != null) {
                    aVar.a();
                }
            }
        }
    }

    private void p() {
        if (this.w && this.m == 2 && this.s[this.l]) {
            a aVar = this.f2746u;
            if (aVar != null) {
                aVar.b();
            }
            this.w = false;
        }
    }

    private void q() {
        this.m = 2;
        Arrays.fill(this.p, this.k);
        this.p[0] = 255;
        Arrays.fill(this.q, this.k);
        this.q[0] = 255;
        Arrays.fill(this.s, this.j);
        this.s[0] = true;
    }

    private boolean t(float f) {
        boolean z = true;
        for (int i = 0; i < this.i.length; i++) {
            int i2 = this.s[i] ? 1 : -1;
            int[] iArr = this.q;
            iArr[i] = (int) (this.p[i] + (i2 * 255 * f));
            if (iArr[i] < 0) {
                iArr[i] = 0;
            }
            int[] iArr2 = this.q;
            if (iArr2[i] > 255) {
                iArr2[i] = 255;
            }
            if (this.s[i] && this.q[i] < 255) {
                z = false;
            }
            if (!this.s[i] && this.q[i] > 0) {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[LOOP:0: B:25:0x0051->B:27:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[EDGE_INSN: B:32:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0051->B:27:0x0056], SYNTHETIC] */
    @Override // com.facebook.drawee.drawable.a, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean zT;
        Drawable[] drawableArr;
        int i = this.m;
        int i2 = 0;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                p1.b.d.c.k.i(this.n > 0);
                zT = t((m() - this.o) / this.n);
                this.m = zT ? 2 : 1;
            }
            while (true) {
                drawableArr = this.i;
                if (i2 < drawableArr.length) {
                    break;
                }
                g(canvas, drawableArr[i2], (int) Math.ceil(((double) (this.q[i2] * this.r)) / 255.0d));
                i2++;
            }
            if (z) {
                invalidateSelf();
            } else {
                n();
                p();
            }
        }
        System.arraycopy(this.q, 0, this.p, 0, this.i.length);
        this.o = m();
        zT = t(this.n == 0 ? 1.0f : 0.0f);
        o();
        this.m = zT ? 2 : 1;
        z = zT;
        while (true) {
            drawableArr = this.i;
            if (i2 < drawableArr.length) {
                break;
                break;
            } else {
                g(canvas, drawableArr[i2], (int) Math.ceil(((double) (this.q[i2] * this.r)) / 255.0d));
                i2++;
            }
        }
        if (z) {
            invalidateSelf();
        } else {
            n();
            p();
        }
    }

    public void f() {
        this.f2745t++;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.r;
    }

    public void h() {
        this.f2745t--;
        invalidateSelf();
    }

    public void i() {
        this.m = 0;
        Arrays.fill(this.s, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f2745t == 0) {
            super.invalidateSelf();
        }
    }

    public void j(int i) {
        this.m = 0;
        this.s[i] = true;
        invalidateSelf();
    }

    public void k(int i) {
        this.m = 0;
        this.s[i] = false;
        invalidateSelf();
    }

    public void l() {
        this.m = 2;
        for (int i = 0; i < this.i.length; i++) {
            this.q[i] = this.s[i] ? 255 : 0;
        }
        invalidateSelf();
    }

    protected long m() {
        return SystemClock.uptimeMillis();
    }

    public void r(a aVar) {
        this.f2746u = aVar;
    }

    public void s(int i) {
        this.n = i;
        if (this.m == 1) {
            this.m = 0;
        }
    }

    @Override // com.facebook.drawee.drawable.a, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.r != i) {
            this.r = i;
            invalidateSelf();
        }
    }
}
