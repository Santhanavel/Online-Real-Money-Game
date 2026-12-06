package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.b;
import com.google.android.material.R$styleable;
import com.google.android.material.a.h;
import com.google.android.material.internal.f;
import com.google.android.material.n.c;
import com.google.android.material.n.d;
import com.google.android.material.q.g;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends g implements b, Drawable.Callback, f.b {
    private static final int[] U0 = {R.attr.state_enabled};
    private static final ShapeDrawable V0 = new ShapeDrawable(new OvalShape());
    private ColorStateList A;
    private int A0;
    private float B;
    private int B0;
    private ColorStateList C;
    private int C0;
    private int D0;
    private int E0;
    private boolean F0;
    private int G0;
    private int H0;
    private ColorFilter I0;
    private PorterDuffColorFilter J0;
    private ColorStateList K0;
    private PorterDuff.Mode L0;
    private int[] M0;
    private boolean N0;
    private ColorStateList O0;
    private WeakReference<InterfaceC0231a> P0;
    private TextUtils.TruncateAt Q0;
    private boolean R0;
    private CharSequence S;
    private int S0;
    private boolean T;
    private boolean T0;
    private Drawable U;
    private ColorStateList V;
    private float W;
    private boolean X;
    private boolean Y;
    private Drawable Z;
    private Drawable a0;
    private ColorStateList b0;
    private float c0;
    private CharSequence d0;
    private boolean e0;
    private boolean f0;
    private Drawable g0;
    private h h0;
    private h i0;
    private float j0;
    private float k0;
    private float l0;
    private float m0;
    private float n0;
    private float o0;
    private float p0;
    private float q0;
    private final Context r0;
    private final Paint s0;
    private final Paint t0;
    private final Paint.FontMetrics u0;
    private final RectF v0;
    private ColorStateList w;
    private final PointF w0;
    private ColorStateList x;
    private final Path x0;
    private float y;
    private final f y0;
    private float z;
    private int z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0231a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.s0 = new Paint(1);
        this.u0 = new Paint.FontMetrics();
        this.v0 = new RectF();
        this.w0 = new PointF();
        this.x0 = new Path();
        this.H0 = 255;
        this.L0 = PorterDuff.Mode.SRC_IN;
        Paint paint = null;
        this.P0 = new WeakReference<>(null);
        L(context);
        this.r0 = context;
        f fVar = new f(this);
        this.y0 = fVar;
        this.S = "";
        fVar.e().density = context.getResources().getDisplayMetrics().density;
        this.t0 = null;
        if (0 != 0) {
            paint.setStyle(Paint.Style.STROKE);
        }
        setState(U0);
        c2(U0);
        this.R0 = true;
        if (com.google.android.material.o.b.a) {
            V0.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (this.S != null) {
            Paint.Align alignP0 = p0(rect, this.w0);
            n0(rect, this.v0);
            if (this.y0.d() != null) {
                this.y0.e().drawableState = getState();
                this.y0.j(this.r0);
            }
            this.y0.e().setTextAlign(alignP0);
            int iSave = 0;
            boolean z = Math.round(this.y0.f(a1().toString())) > Math.round(this.v0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.v0);
            }
            CharSequence charSequenceEllipsize = this.S;
            if (z && this.Q0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.y0.e(), this.v0.width(), this.Q0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.w0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.y0.e());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean D2() {
        return this.f0 && this.g0 != null && this.F0;
    }

    private boolean E2() {
        return this.T && this.U != null;
    }

    private boolean F2() {
        return this.Y && this.Z != null;
    }

    private void G2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void H2() {
        this.O0 = this.N0 ? com.google.android.material.o.b.d(this.C) : null;
    }

    @TargetApi(21)
    private void I2() {
        this.a0 = new RippleDrawable(com.google.android.material.o.b.d(Y0()), this.Z, V0);
    }

    private void S1(ColorStateList colorStateList) {
        if (this.w != colorStateList) {
            this.w = colorStateList;
            onStateChange(getState());
        }
    }

    private ColorFilter e1() {
        ColorFilter colorFilter = this.I0;
        return colorFilter != null ? colorFilter : this.J0;
    }

    private void g0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.Z) {
            if (drawable.isStateful()) {
                drawable.setState(R0());
            }
            androidx.core.graphics.drawable.a.o(drawable, this.b0);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.U;
        if (drawable == drawable2 && this.X) {
            androidx.core.graphics.drawable.a.o(drawable2, this.V);
        }
    }

    private static boolean g1(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void h0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (E2() || D2()) {
            float f = this.j0 + this.k0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.W;
            } else {
                float f4 = rect.right - f;
                rectF.right = f4;
                rectF.left = f4 - this.W;
            }
            float fExactCenterY = rect.exactCenterY();
            float f5 = this.W;
            float f6 = fExactCenterY - (f5 / 2.0f);
            rectF.top = f6;
            rectF.bottom = f6 + f5;
        }
    }

    private void j0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (F2()) {
            float f = this.q0 + this.p0 + this.c0 + this.o0 + this.n0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private void k0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (F2()) {
            float f = this.q0 + this.p0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - this.c0;
            } else {
                float f4 = rect.left + f;
                rectF.left = f4;
                rectF.right = f4 + this.c0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f5 = this.c0;
            float f6 = fExactCenterY - (f5 / 2.0f);
            rectF.top = f6;
            rectF.bottom = f6 + f5;
        }
    }

    private static boolean k1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private void l0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (F2()) {
            float f = this.q0 + this.p0 + this.c0 + this.o0 + this.n0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f3 = rect.right;
                rectF.right = f3;
                rectF.left = f3 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean l1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean m1(d dVar) {
        ColorStateList colorStateList;
        return (dVar == null || (colorStateList = dVar.f4199b) == null || !colorStateList.isStateful()) ? false : true;
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.S != null) {
            float fI0 = this.j0 + i0() + this.m0;
            float fM0 = this.q0 + m0() + this.n0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.left = rect.left + fI0;
                rectF.right = rect.right - fM0;
            } else {
                rectF.left = rect.left + fM0;
                rectF.right = rect.right - fI0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void n1(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayK = com.google.android.material.internal.g.k(this.r0, attributeSet, R$styleable.Chip, i, i2, new int[0]);
        this.T0 = typedArrayK.hasValue(R$styleable.Chip_shapeAppearance);
        S1(c.a(this.r0, typedArrayK, R$styleable.Chip_chipSurfaceColor));
        w1(c.a(this.r0, typedArrayK, R$styleable.Chip_chipBackgroundColor));
        K1(typedArrayK.getDimension(R$styleable.Chip_chipMinHeight, 0.0f));
        if (typedArrayK.hasValue(R$styleable.Chip_chipCornerRadius)) {
            y1(typedArrayK.getDimension(R$styleable.Chip_chipCornerRadius, 0.0f));
        }
        O1(c.a(this.r0, typedArrayK, R$styleable.Chip_chipStrokeColor));
        Q1(typedArrayK.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        p2(c.a(this.r0, typedArrayK, R$styleable.Chip_rippleColor));
        u2(typedArrayK.getText(R$styleable.Chip_android_text));
        v2(c.f(this.r0, typedArrayK, R$styleable.Chip_android_textAppearance));
        int i3 = typedArrayK.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i3 == 1) {
            h2(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            h2(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            h2(TextUtils.TruncateAt.END);
        }
        J1(typedArrayK.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            J1(typedArrayK.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        C1(c.d(this.r0, typedArrayK, R$styleable.Chip_chipIcon));
        if (typedArrayK.hasValue(R$styleable.Chip_chipIconTint)) {
            G1(c.a(this.r0, typedArrayK, R$styleable.Chip_chipIconTint));
        }
        E1(typedArrayK.getDimension(R$styleable.Chip_chipIconSize, 0.0f));
        f2(typedArrayK.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            f2(typedArrayK.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        T1(c.d(this.r0, typedArrayK, R$styleable.Chip_closeIcon));
        d2(c.a(this.r0, typedArrayK, R$styleable.Chip_closeIconTint));
        Y1(typedArrayK.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        q1(typedArrayK.getBoolean(R$styleable.Chip_android_checkable, false));
        v1(typedArrayK.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            v1(typedArrayK.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        s1(c.d(this.r0, typedArrayK, R$styleable.Chip_checkedIcon));
        s2(h.b(this.r0, typedArrayK, R$styleable.Chip_showMotionSpec));
        i2(h.b(this.r0, typedArrayK, R$styleable.Chip_hideMotionSpec));
        M1(typedArrayK.getDimension(R$styleable.Chip_chipStartPadding, 0.0f));
        m2(typedArrayK.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        k2(typedArrayK.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        z2(typedArrayK.getDimension(R$styleable.Chip_textStartPadding, 0.0f));
        x2(typedArrayK.getDimension(R$styleable.Chip_textEndPadding, 0.0f));
        a2(typedArrayK.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        V1(typedArrayK.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        A1(typedArrayK.getDimension(R$styleable.Chip_chipEndPadding, 0.0f));
        o2(typedArrayK.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayK.recycle();
    }

    private float o0() {
        this.y0.e().getFontMetrics(this.u0);
        Paint.FontMetrics fontMetrics = this.u0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private boolean p1(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.w;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, this.z0) : 0;
        boolean state = true;
        if (this.z0 != colorForState) {
            this.z0 = colorForState;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.x;
        int colorForState2 = colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.A0) : 0;
        if (this.A0 != colorForState2) {
            this.A0 = colorForState2;
            zOnStateChange = true;
        }
        int iE = com.google.android.material.g.a.e(colorForState, colorForState2);
        if ((this.B0 != iE) | (w() == null)) {
            this.B0 = iE;
            U(ColorStateList.valueOf(iE));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.A;
        int colorForState3 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.C0) : 0;
        if (this.C0 != colorForState3) {
            this.C0 = colorForState3;
            zOnStateChange = true;
        }
        int colorForState4 = (this.O0 == null || !com.google.android.material.o.b.e(iArr)) ? 0 : this.O0.getColorForState(iArr, this.D0);
        if (this.D0 != colorForState4) {
            this.D0 = colorForState4;
            if (this.N0) {
                zOnStateChange = true;
            }
        }
        int colorForState5 = (this.y0.d() == null || this.y0.d().f4199b == null) ? 0 : this.y0.d().f4199b.getColorForState(iArr, this.E0);
        if (this.E0 != colorForState5) {
            this.E0 = colorForState5;
            zOnStateChange = true;
        }
        boolean z2 = g1(getState(), R.attr.state_checked) && this.e0;
        if (this.F0 == z2 || this.g0 == null) {
            z = false;
        } else {
            float fI0 = i0();
            this.F0 = z2;
            if (fI0 != i0()) {
                zOnStateChange = true;
                z = true;
            } else {
                zOnStateChange = true;
                z = false;
            }
        }
        ColorStateList colorStateList4 = this.K0;
        int colorForState6 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.G0) : 0;
        if (this.G0 != colorForState6) {
            this.G0 = colorForState6;
            this.J0 = com.google.android.material.i.a.a(this, this.K0, this.L0);
        } else {
            state = zOnStateChange;
        }
        if (l1(this.U)) {
            state |= this.U.setState(iArr);
        }
        if (l1(this.g0)) {
            state |= this.g0.setState(iArr);
        }
        if (l1(this.Z)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.Z.setState(iArr3);
        }
        if (com.google.android.material.o.b.a && l1(this.a0)) {
            state |= this.a0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            o1();
        }
        return state;
    }

    private boolean q0() {
        return this.f0 && this.g0 != null && this.e0;
    }

    public static a r0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.n1(attributeSet, i, i2);
        return aVar;
    }

    private void s0(Canvas canvas, Rect rect) {
        if (D2()) {
            h0(rect, this.v0);
            RectF rectF = this.v0;
            float f = rectF.left;
            float f3 = rectF.top;
            canvas.translate(f, f3);
            this.g0.setBounds(0, 0, (int) this.v0.width(), (int) this.v0.height());
            this.g0.draw(canvas);
            canvas.translate(-f, -f3);
        }
    }

    private void t0(Canvas canvas, Rect rect) {
        if (this.T0) {
            return;
        }
        this.s0.setColor(this.A0);
        this.s0.setStyle(Paint.Style.FILL);
        this.s0.setColorFilter(e1());
        this.v0.set(rect);
        canvas.drawRoundRect(this.v0, D0(), D0(), this.s0);
    }

    private void u0(Canvas canvas, Rect rect) {
        if (E2()) {
            h0(rect, this.v0);
            RectF rectF = this.v0;
            float f = rectF.left;
            float f3 = rectF.top;
            canvas.translate(f, f3);
            this.U.setBounds(0, 0, (int) this.v0.width(), (int) this.v0.height());
            this.U.draw(canvas);
            canvas.translate(-f, -f3);
        }
    }

    private void v0(Canvas canvas, Rect rect) {
        if (this.B <= 0.0f || this.T0) {
            return;
        }
        this.s0.setColor(this.C0);
        this.s0.setStyle(Paint.Style.STROKE);
        if (!this.T0) {
            this.s0.setColorFilter(e1());
        }
        RectF rectF = this.v0;
        float f = rect.left;
        float f3 = this.B;
        rectF.set(f + (f3 / 2.0f), rect.top + (f3 / 2.0f), rect.right - (f3 / 2.0f), rect.bottom - (f3 / 2.0f));
        float f4 = this.z - (this.B / 2.0f);
        canvas.drawRoundRect(this.v0, f4, f4, this.s0);
    }

    private void w0(Canvas canvas, Rect rect) {
        if (this.T0) {
            return;
        }
        this.s0.setColor(this.z0);
        this.s0.setStyle(Paint.Style.FILL);
        this.v0.set(rect);
        canvas.drawRoundRect(this.v0, D0(), D0(), this.s0);
    }

    private void x0(Canvas canvas, Rect rect) {
        if (F2()) {
            k0(rect, this.v0);
            RectF rectF = this.v0;
            float f = rectF.left;
            float f3 = rectF.top;
            canvas.translate(f, f3);
            this.Z.setBounds(0, 0, (int) this.v0.width(), (int) this.v0.height());
            if (com.google.android.material.o.b.a) {
                this.a0.setBounds(this.Z.getBounds());
                this.a0.jumpToCurrentState();
                this.a0.draw(canvas);
            } else {
                this.Z.draw(canvas);
            }
            canvas.translate(-f, -f3);
        }
    }

    private void y0(Canvas canvas, Rect rect) {
        this.s0.setColor(this.D0);
        this.s0.setStyle(Paint.Style.FILL);
        this.v0.set(rect);
        if (!this.T0) {
            canvas.drawRoundRect(this.v0, D0(), D0(), this.s0);
        } else {
            g(new RectF(rect), this.x0);
            super.o(canvas, this.s0, this.x0, t());
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        Paint paint = this.t0;
        if (paint != null) {
            paint.setColor(androidx.core.graphics.a.i(-16777216, 127));
            canvas.drawRect(rect, this.t0);
            if (E2() || D2()) {
                h0(rect, this.v0);
                canvas.drawRect(this.v0, this.t0);
            }
            if (this.S != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.t0);
            }
            if (F2()) {
                k0(rect, this.v0);
                canvas.drawRect(this.v0, this.t0);
            }
            this.t0.setColor(androidx.core.graphics.a.i(-65536, 127));
            j0(rect, this.v0);
            canvas.drawRect(this.v0, this.t0);
            this.t0.setColor(androidx.core.graphics.a.i(-16711936, 127));
            l0(rect, this.v0);
            canvas.drawRect(this.v0, this.t0);
        }
    }

    public void A1(float f) {
        if (this.q0 != f) {
            this.q0 = f;
            invalidateSelf();
            o1();
        }
    }

    public void A2(int i) {
        z2(this.r0.getResources().getDimension(i));
    }

    public Drawable B0() {
        return this.g0;
    }

    public void B1(int i) {
        A1(this.r0.getResources().getDimension(i));
    }

    public void B2(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            H2();
            onStateChange(getState());
        }
    }

    public ColorStateList C0() {
        return this.x;
    }

    public void C1(Drawable drawable) {
        Drawable drawableF0 = F0();
        if (drawableF0 != drawable) {
            float fI0 = i0();
            this.U = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            float fI1 = i0();
            G2(drawableF0);
            if (E2()) {
                g0(this.U);
            }
            invalidateSelf();
            if (fI0 != fI1) {
                o1();
            }
        }
    }

    boolean C2() {
        return this.R0;
    }

    public float D0() {
        return this.T0 ? E() : this.z;
    }

    public void D1(int i) {
        C1(androidx.appcompat.a.a.a.d(this.r0, i));
    }

    public float E0() {
        return this.q0;
    }

    public void E1(float f) {
        if (this.W != f) {
            float fI0 = i0();
            this.W = f;
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                o1();
            }
        }
    }

    public Drawable F0() {
        Drawable drawable = this.U;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void F1(int i) {
        E1(this.r0.getResources().getDimension(i));
    }

    public float G0() {
        return this.W;
    }

    public void G1(ColorStateList colorStateList) {
        this.X = true;
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (E2()) {
                androidx.core.graphics.drawable.a.o(this.U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public ColorStateList H0() {
        return this.V;
    }

    public void H1(int i) {
        G1(androidx.appcompat.a.a.a.c(this.r0, i));
    }

    public float I0() {
        return this.y;
    }

    public void I1(int i) {
        J1(this.r0.getResources().getBoolean(i));
    }

    public float J0() {
        return this.j0;
    }

    public void J1(boolean z) {
        if (this.T != z) {
            boolean zE2 = E2();
            this.T = z;
            boolean zE3 = E2();
            if (zE2 != zE3) {
                if (zE3) {
                    g0(this.U);
                } else {
                    G2(this.U);
                }
                invalidateSelf();
                o1();
            }
        }
    }

    public ColorStateList K0() {
        return this.A;
    }

    public void K1(float f) {
        if (this.y != f) {
            this.y = f;
            invalidateSelf();
            o1();
        }
    }

    public float L0() {
        return this.B;
    }

    public void L1(int i) {
        K1(this.r0.getResources().getDimension(i));
    }

    public Drawable M0() {
        Drawable drawable = this.Z;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void M1(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidateSelf();
            o1();
        }
    }

    public CharSequence N0() {
        return this.d0;
    }

    public void N1(int i) {
        M1(this.r0.getResources().getDimension(i));
    }

    public float O0() {
        return this.p0;
    }

    public void O1(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            if (this.T0) {
                b0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float P0() {
        return this.c0;
    }

    public void P1(int i) {
        O1(androidx.appcompat.a.a.a.c(this.r0, i));
    }

    public float Q0() {
        return this.o0;
    }

    public void Q1(float f) {
        if (this.B != f) {
            this.B = f;
            this.s0.setStrokeWidth(f);
            if (this.T0) {
                super.c0(f);
            }
            invalidateSelf();
        }
    }

    public int[] R0() {
        return this.M0;
    }

    public void R1(int i) {
        Q1(this.r0.getResources().getDimension(i));
    }

    public ColorStateList S0() {
        return this.b0;
    }

    public void T0(RectF rectF) {
        l0(getBounds(), rectF);
    }

    public void T1(Drawable drawable) {
        Drawable drawableM0 = M0();
        if (drawableM0 != drawable) {
            float fM0 = m0();
            this.Z = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            if (com.google.android.material.o.b.a) {
                I2();
            }
            float fM1 = m0();
            G2(drawableM0);
            if (F2()) {
                g0(this.Z);
            }
            invalidateSelf();
            if (fM0 != fM1) {
                o1();
            }
        }
    }

    public TextUtils.TruncateAt U0() {
        return this.Q0;
    }

    public void U1(CharSequence charSequence) {
        if (this.d0 != charSequence) {
            this.d0 = androidx.core.e.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public h V0() {
        return this.i0;
    }

    public void V1(float f) {
        if (this.p0 != f) {
            this.p0 = f;
            invalidateSelf();
            if (F2()) {
                o1();
            }
        }
    }

    public float W0() {
        return this.l0;
    }

    public void W1(int i) {
        V1(this.r0.getResources().getDimension(i));
    }

    public float X0() {
        return this.k0;
    }

    public void X1(int i) {
        T1(androidx.appcompat.a.a.a.d(this.r0, i));
    }

    public ColorStateList Y0() {
        return this.C;
    }

    public void Y1(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            if (F2()) {
                o1();
            }
        }
    }

    public h Z0() {
        return this.h0;
    }

    public void Z1(int i) {
        Y1(this.r0.getResources().getDimension(i));
    }

    @Override // com.google.android.material.internal.f.b
    public void a() {
        o1();
        invalidateSelf();
    }

    public CharSequence a1() {
        return this.S;
    }

    public void a2(float f) {
        if (this.o0 != f) {
            this.o0 = f;
            invalidateSelf();
            if (F2()) {
                o1();
            }
        }
    }

    public d b1() {
        return this.y0.d();
    }

    public void b2(int i) {
        a2(this.r0.getResources().getDimension(i));
    }

    public float c1() {
        return this.n0;
    }

    public boolean c2(int[] iArr) {
        if (Arrays.equals(this.M0, iArr)) {
            return false;
        }
        this.M0 = iArr;
        if (F2()) {
            return p1(getState(), iArr);
        }
        return false;
    }

    public float d1() {
        return this.m0;
    }

    public void d2(ColorStateList colorStateList) {
        if (this.b0 != colorStateList) {
            this.b0 = colorStateList;
            if (F2()) {
                androidx.core.graphics.drawable.a.o(this.Z, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.H0;
        int iA = i < 255 ? com.google.android.material.c.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        w0(canvas, bounds);
        t0(canvas, bounds);
        if (this.T0) {
            super.draw(canvas);
        }
        v0(canvas, bounds);
        y0(canvas, bounds);
        u0(canvas, bounds);
        s0(canvas, bounds);
        if (this.R0) {
            A0(canvas, bounds);
        }
        x0(canvas, bounds);
        z0(canvas, bounds);
        if (this.H0 < 255) {
            canvas.restoreToCount(iA);
        }
    }

    public void e2(int i) {
        d2(androidx.appcompat.a.a.a.c(this.r0, i));
    }

    public boolean f1() {
        return this.N0;
    }

    public void f2(boolean z) {
        if (this.Y != z) {
            boolean zF2 = F2();
            this.Y = z;
            boolean zF3 = F2();
            if (zF2 != zF3) {
                if (zF3) {
                    g0(this.Z);
                } else {
                    G2(this.Z);
                }
                invalidateSelf();
                o1();
            }
        }
    }

    public void g2(InterfaceC0231a interfaceC0231a) {
        this.P0 = new WeakReference<>(interfaceC0231a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.H0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.I0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.y;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.j0 + i0() + this.m0 + this.y0.f(a1().toString()) + this.n0 + m0() + this.q0), this.S0);
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.T0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.z);
        } else {
            outline.setRoundRect(bounds, this.z);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public boolean h1() {
        return this.e0;
    }

    public void h2(TextUtils.TruncateAt truncateAt) {
        this.Q0 = truncateAt;
    }

    float i0() {
        if (E2() || D2()) {
            return this.k0 + this.W + this.l0;
        }
        return 0.0f;
    }

    public boolean i1() {
        return l1(this.Z);
    }

    public void i2(h hVar) {
        this.i0 = hVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return k1(this.w) || k1(this.x) || k1(this.A) || (this.N0 && k1(this.O0)) || m1(this.y0.d()) || q0() || l1(this.U) || l1(this.g0) || k1(this.K0);
    }

    public boolean j1() {
        return this.Y;
    }

    public void j2(int i) {
        i2(h.c(this.r0, i));
    }

    public void k2(float f) {
        if (this.l0 != f) {
            float fI0 = i0();
            this.l0 = f;
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                o1();
            }
        }
    }

    public void l2(int i) {
        k2(this.r0.getResources().getDimension(i));
    }

    float m0() {
        if (F2()) {
            return this.o0 + this.c0 + this.p0;
        }
        return 0.0f;
    }

    public void m2(float f) {
        if (this.k0 != f) {
            float fI0 = i0();
            this.k0 = f;
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                o1();
            }
        }
    }

    public void n2(int i) {
        m2(this.r0.getResources().getDimension(i));
    }

    protected void o1() {
        InterfaceC0231a interfaceC0231a = this.P0.get();
        if (interfaceC0231a != null) {
            interfaceC0231a.a();
        }
    }

    public void o2(int i) {
        this.S0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (E2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.U, i);
        }
        if (D2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.g0, i);
        }
        if (F2()) {
            zOnLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.Z, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (E2()) {
            zOnLevelChange |= this.U.setLevel(i);
        }
        if (D2()) {
            zOnLevelChange |= this.g0.setLevel(i);
        }
        if (F2()) {
            zOnLevelChange |= this.Z.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable, com.google.android.material.internal.f.b
    public boolean onStateChange(int[] iArr) {
        if (this.T0) {
            super.onStateChange(iArr);
        }
        return p1(iArr, R0());
    }

    Paint.Align p0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.S != null) {
            float fI0 = this.j0 + i0() + this.m0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                pointF.x = rect.left + fI0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - fI0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - o0();
        }
        return align;
    }

    public void p2(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            H2();
            onStateChange(getState());
        }
    }

    public void q1(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            float fI0 = i0();
            if (!z && this.F0) {
                this.F0 = false;
            }
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                o1();
            }
        }
    }

    public void q2(int i) {
        p2(androidx.appcompat.a.a.a.c(this.r0, i));
    }

    public void r1(int i) {
        q1(this.r0.getResources().getBoolean(i));
    }

    void r2(boolean z) {
        this.R0 = z;
    }

    public void s1(Drawable drawable) {
        if (this.g0 != drawable) {
            float fI0 = i0();
            this.g0 = drawable;
            float fI1 = i0();
            G2(this.g0);
            g0(this.g0);
            invalidateSelf();
            if (fI0 != fI1) {
                o1();
            }
        }
    }

    public void s2(h hVar) {
        this.h0 = hVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.H0 != i) {
            this.H0 = i;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.I0 != colorFilter) {
            this.I0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        if (this.K0 != colorStateList) {
            this.K0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.L0 != mode) {
            this.L0 = mode;
            this.J0 = com.google.android.material.i.a.a(this, this.K0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (E2()) {
            visible |= this.U.setVisible(z, z2);
        }
        if (D2()) {
            visible |= this.g0.setVisible(z, z2);
        }
        if (F2()) {
            visible |= this.Z.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t1(int i) {
        s1(androidx.appcompat.a.a.a.d(this.r0, i));
    }

    public void t2(int i) {
        s2(h.c(this.r0, i));
    }

    public void u1(int i) {
        v1(this.r0.getResources().getBoolean(i));
    }

    public void u2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.S, charSequence)) {
            return;
        }
        this.S = charSequence;
        this.y0.i(true);
        invalidateSelf();
        o1();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(boolean z) {
        if (this.f0 != z) {
            boolean zD2 = D2();
            this.f0 = z;
            boolean zD3 = D2();
            if (zD2 != zD3) {
                if (zD3) {
                    g0(this.g0);
                } else {
                    G2(this.g0);
                }
                invalidateSelf();
                o1();
            }
        }
    }

    public void v2(d dVar) {
        this.y0.h(dVar, this.r0);
    }

    public void w1(ColorStateList colorStateList) {
        if (this.x != colorStateList) {
            this.x = colorStateList;
            onStateChange(getState());
        }
    }

    public void w2(int i) {
        v2(new d(this.r0, i));
    }

    public void x1(int i) {
        w1(androidx.appcompat.a.a.a.c(this.r0, i));
    }

    public void x2(float f) {
        if (this.n0 != f) {
            this.n0 = f;
            invalidateSelf();
            o1();
        }
    }

    @Deprecated
    public void y1(float f) {
        if (this.z != f) {
            this.z = f;
            setShapeAppearanceModel(B().w(f));
        }
    }

    public void y2(int i) {
        x2(this.r0.getResources().getDimension(i));
    }

    @Deprecated
    public void z1(int i) {
        y1(this.r0.getResources().getDimension(i));
    }

    public void z2(float f) {
        if (this.m0 != f) {
            this.m0 = f;
            invalidateSelf();
            o1();
        }
    }
}
