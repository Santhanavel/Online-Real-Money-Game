package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.w;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final boolean V;
    private static final Paint W;
    private boolean A;
    private Bitmap B;
    private Paint C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int[] H;
    private boolean I;
    private TimeInterpolator L;
    private TimeInterpolator M;
    private float N;
    private float O;
    private float P;
    private ColorStateList Q;
    private float R;
    private float S;
    private float T;
    private ColorStateList U;
    private final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4183b;
    private float c;
    private ColorStateList k;
    private ColorStateList l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private Typeface s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Typeface f4185t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Typeface f4186u;
    private com.google.android.material.n.a v;
    private com.google.android.material.n.a w;
    private CharSequence x;
    private CharSequence y;
    private boolean z;
    private int g = 16;
    private int h = 16;
    private float i = 15.0f;
    private float j = 15.0f;
    private final TextPaint J = new TextPaint(129);
    private final TextPaint K = new TextPaint(this.J);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f4184e = new Rect();
    private final Rect d = new Rect();
    private final RectF f = new RectF();

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class C0237a implements com.google.android.material.n.a.InterfaceC0238a {
        C0237a() {
        }

        @Override // com.google.android.material.n.a.InterfaceC0238a
        public void a(Typeface typeface) {
            a.this.G(typeface);
        }
    }

    static {
        V = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        W = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            W.setColor(-65281);
        }
    }

    public a(View view) {
        this.a = view;
    }

    private static boolean A(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    private boolean H(Typeface typeface) {
        com.google.android.material.n.a aVar = this.w;
        if (aVar != null) {
            aVar.c();
        }
        if (this.s == typeface) {
            return false;
        }
        this.s = typeface;
        return true;
    }

    private boolean N(Typeface typeface) {
        com.google.android.material.n.a aVar = this.v;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f4185t == typeface) {
            return false;
        }
        this.f4185t = typeface;
        return true;
    }

    private void P(float f) {
        g(f);
        boolean z = V && this.F != 1.0f;
        this.A = z;
        if (z) {
            j();
        }
        w.g0(this.a);
    }

    private static int a(int i, int i2, float f) {
        float f3 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f3) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f3) + (Color.red(i2) * f)), (int) ((Color.green(i) * f3) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f3) + (Color.blue(i2) * f)));
    }

    private void b() {
        float f = this.G;
        g(this.j);
        CharSequence charSequence = this.y;
        float fMeasureText = charSequence != null ? this.J.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        int iB = androidx.core.view.e.b(this.h, this.z ? 1 : 0);
        int i = iB & 112;
        if (i == 48) {
            this.n = this.f4184e.top - this.J.ascent();
        } else if (i != 80) {
            this.n = this.f4184e.centerY() + (((this.J.descent() - this.J.ascent()) / 2.0f) - this.J.descent());
        } else {
            this.n = this.f4184e.bottom;
        }
        int i2 = iB & 8388615;
        if (i2 == 1) {
            this.p = this.f4184e.centerX() - (fMeasureText / 2.0f);
        } else if (i2 != 5) {
            this.p = this.f4184e.left;
        } else {
            this.p = this.f4184e.right - fMeasureText;
        }
        g(this.i);
        CharSequence charSequence2 = this.y;
        float fMeasureText2 = charSequence2 != null ? this.J.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int iB2 = androidx.core.view.e.b(this.g, this.z ? 1 : 0);
        int i3 = iB2 & 112;
        if (i3 == 48) {
            this.m = this.d.top - this.J.ascent();
        } else if (i3 != 80) {
            this.m = this.d.centerY() + (((this.J.descent() - this.J.ascent()) / 2.0f) - this.J.descent());
        } else {
            this.m = this.d.bottom;
        }
        int i4 = iB2 & 8388615;
        if (i4 == 1) {
            this.o = this.d.centerX() - (fMeasureText2 / 2.0f);
        } else if (i4 != 5) {
            this.o = this.d.left;
        } else {
            this.o = this.d.right - fMeasureText2;
        }
        h();
        P(f);
    }

    private void d() {
        f(this.c);
    }

    private boolean e(CharSequence charSequence) {
        return (w.A(this.a) == 1 ? androidx.core.e.f.d : androidx.core.e.f.c).a(charSequence, 0, charSequence.length());
    }

    private void f(float f) {
        u(f);
        this.q = x(this.o, this.p, f, this.L);
        this.r = x(this.m, this.n, f, this.L);
        P(x(this.i, this.j, f, this.M));
        if (this.l != this.k) {
            this.J.setColor(a(p(), n(), f));
        } else {
            this.J.setColor(n());
        }
        this.J.setShadowLayer(x(this.R, this.N, f, null), x(this.S, this.O, f, null), x(this.T, this.P, f, null), a(o(this.U), o(this.Q), f));
        w.g0(this.a);
    }

    private void g(float f) {
        boolean z;
        float f3;
        boolean z2;
        if (this.x == null) {
            return;
        }
        float fWidth = this.f4184e.width();
        float fWidth2 = this.d.width();
        if (v(f, this.j)) {
            f3 = this.j;
            this.F = 1.0f;
            Typeface typeface = this.f4186u;
            Typeface typeface2 = this.s;
            if (typeface != typeface2) {
                this.f4186u = typeface2;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            float f4 = this.i;
            Typeface typeface3 = this.f4186u;
            Typeface typeface4 = this.f4185t;
            if (typeface3 != typeface4) {
                this.f4186u = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (v(f, this.i)) {
                this.F = 1.0f;
            } else {
                this.F = f / this.i;
            }
            float f5 = this.j / this.i;
            fWidth = fWidth2 * f5 > fWidth ? Math.min(fWidth / f5, fWidth2) : fWidth2;
            f3 = f4;
            z2 = z;
        }
        if (fWidth > 0.0f) {
            z2 = this.G != f3 || this.I || z2;
            this.G = f3;
            this.I = false;
        }
        if (this.y == null || z2) {
            this.J.setTextSize(this.G);
            this.J.setTypeface(this.f4186u);
            this.J.setLinearText(this.F != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.x, this.J, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.y)) {
                return;
            }
            this.y = charSequenceEllipsize;
            this.z = e(charSequenceEllipsize);
        }
    }

    private void h() {
        Bitmap bitmap = this.B;
        if (bitmap != null) {
            bitmap.recycle();
            this.B = null;
        }
    }

    private void j() {
        if (this.B != null || this.d.isEmpty() || TextUtils.isEmpty(this.y)) {
            return;
        }
        f(0.0f);
        this.D = this.J.ascent();
        this.E = this.J.descent();
        TextPaint textPaint = this.J;
        CharSequence charSequence = this.y;
        int iRound = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
        int iRound2 = Math.round(this.E - this.D);
        if (iRound <= 0 || iRound2 <= 0) {
            return;
        }
        this.B = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.B);
        CharSequence charSequence2 = this.y;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, iRound2 - this.J.descent(), this.J);
        if (this.C == null) {
            this.C = new Paint(3);
        }
    }

    private int o(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.H;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int p() {
        return o(this.k);
    }

    private void s(TextPaint textPaint) {
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
    }

    private void t(TextPaint textPaint) {
        textPaint.setTextSize(this.i);
        textPaint.setTypeface(this.f4185t);
    }

    private void u(float f) {
        this.f.left = x(this.d.left, this.f4184e.left, f, this.L);
        this.f.top = x(this.m, this.n, f, this.L);
        this.f.right = x(this.d.right, this.f4184e.right, f, this.L);
        this.f.bottom = x(this.d.bottom, this.f4184e.bottom, f, this.L);
    }

    private static boolean v(float f, float f3) {
        return Math.abs(f - f3) < 0.001f;
    }

    private static float x(float f, float f3, float f4, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f4 = timeInterpolator.getInterpolation(f4);
        }
        return com.google.android.material.a.a.a(f, f3, f4);
    }

    public void B(int i, int i2, int i3, int i4) {
        if (A(this.f4184e, i, i2, i3, i4)) {
            return;
        }
        this.f4184e.set(i, i2, i3, i4);
        this.I = true;
        y();
    }

    public void C(Rect rect) {
        B(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void D(int i) {
        com.google.android.material.n.d dVar = new com.google.android.material.n.d(this.a.getContext(), i);
        ColorStateList colorStateList = dVar.f4199b;
        if (colorStateList != null) {
            this.l = colorStateList;
        }
        float f = dVar.a;
        if (f != 0.0f) {
            this.j = f;
        }
        ColorStateList colorStateList2 = dVar.h;
        if (colorStateList2 != null) {
            this.Q = colorStateList2;
        }
        this.O = dVar.i;
        this.P = dVar.j;
        this.N = dVar.k;
        com.google.android.material.n.a aVar = this.w;
        if (aVar != null) {
            aVar.c();
        }
        this.w = new com.google.android.material.n.a(new C0237a(), dVar.e());
        dVar.h(this.a.getContext(), this.w);
        z();
    }

    public void E(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            z();
        }
    }

    public void F(int i) {
        if (this.h != i) {
            this.h = i;
            z();
        }
    }

    public void G(Typeface typeface) {
        if (H(typeface)) {
            z();
        }
    }

    public void I(int i, int i2, int i3, int i4) {
        if (A(this.d, i, i2, i3, i4)) {
            return;
        }
        this.d.set(i, i2, i3, i4);
        this.I = true;
        y();
    }

    public void J(Rect rect) {
        I(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void K(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            z();
        }
    }

    public void L(int i) {
        if (this.g != i) {
            this.g = i;
            z();
        }
    }

    public void M(float f) {
        if (this.i != f) {
            this.i = f;
            z();
        }
    }

    public void O(float f) {
        float fA = androidx.core.c.a.a(f, 0.0f, 1.0f);
        if (fA != this.c) {
            this.c = fA;
            d();
        }
    }

    public void Q(TimeInterpolator timeInterpolator) {
        this.L = timeInterpolator;
        z();
    }

    public final boolean R(int[] iArr) {
        this.H = iArr;
        if (!w()) {
            return false;
        }
        z();
        return true;
    }

    public void S(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.x, charSequence)) {
            this.x = charSequence;
            this.y = null;
            h();
            z();
        }
    }

    public void T(TimeInterpolator timeInterpolator) {
        this.M = timeInterpolator;
        z();
    }

    public void U(Typeface typeface) {
        boolean zH = H(typeface);
        boolean zN = N(typeface);
        if (zH || zN) {
            z();
        }
    }

    public float c() {
        if (this.x == null) {
            return 0.0f;
        }
        s(this.K);
        TextPaint textPaint = this.K;
        CharSequence charSequence = this.x;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void i(Canvas canvas) {
        float fAscent;
        int iSave = canvas.save();
        if (this.y != null && this.f4183b) {
            float f = this.q;
            float f3 = this.r;
            boolean z = this.A && this.B != null;
            if (z) {
                fAscent = this.D * this.F;
            } else {
                fAscent = this.J.ascent() * this.F;
                this.J.descent();
            }
            if (z) {
                f3 += fAscent;
            }
            float f4 = f3;
            float f5 = this.F;
            if (f5 != 1.0f) {
                canvas.scale(f5, f5, f, f4);
            }
            if (z) {
                canvas.drawBitmap(this.B, f, f4, this.C);
            } else {
                CharSequence charSequence = this.y;
                canvas.drawText(charSequence, 0, charSequence.length(), f, f4, this.J);
            }
        }
        canvas.restoreToCount(iSave);
    }

    public void k(RectF rectF) {
        boolean zE = e(this.x);
        Rect rect = this.f4184e;
        float fC = !zE ? rect.left : rect.right - c();
        rectF.left = fC;
        Rect rect2 = this.f4184e;
        rectF.top = rect2.top;
        rectF.right = !zE ? fC + c() : rect2.right;
        rectF.bottom = this.f4184e.top + m();
    }

    public ColorStateList l() {
        return this.l;
    }

    public float m() {
        s(this.K);
        return -this.K.ascent();
    }

    public int n() {
        return o(this.l);
    }

    public float q() {
        t(this.K);
        return -this.K.ascent();
    }

    public float r() {
        return this.c;
    }

    public final boolean w() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.l;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.k) != null && colorStateList.isStateful());
    }

    void y() {
        this.f4183b = this.f4184e.width() > 0 && this.f4184e.height() > 0 && this.d.width() > 0 && this.d.height() > 0;
    }

    public void z() {
        if (this.a.getHeight() <= 0 || this.a.getWidth() <= 0) {
            return;
        }
        b();
        d();
    }
}
