package com.google.android.material.q;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import com.google.android.material.R$attr;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends Drawable implements androidx.core.graphics.drawable.b, n {
    private static final Paint v = new Paint(1);
    private c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m.g[] f4209b;
    private final m.g[] c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Matrix f4210e;
    private final Path f;
    private final Path g;
    private final RectF h;
    private final RectF i;
    private final Region j;
    private final Region k;
    private k l;
    private final Paint m;
    private final Paint n;
    private final com.google.android.material.p.a o;
    private final l.a p;
    private final l q;
    private PorterDuffColorFilter r;
    private PorterDuffColorFilter s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Rect f4211t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final RectF f4212u;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class a implements l.a {
        a() {
        }

        @Override // com.google.android.material.q.l.a
        public void a(m mVar, Matrix matrix, int i) {
            g.this.f4209b[i] = mVar.e(matrix);
        }

        @Override // com.google.android.material.q.l.a
        public void b(m mVar, Matrix matrix, int i) {
            g.this.c[i] = mVar.e(matrix);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class b implements k.c {
        final /* synthetic */ float a;

        b(g gVar, float f) {
            this.a = f;
        }

        @Override // com.google.android.material.q.k.c
        public com.google.android.material.q.c a(com.google.android.material.q.c cVar) {
            return cVar instanceof i ? cVar : new com.google.android.material.q.b(this.a, cVar);
        }
    }

    /* synthetic */ g(c cVar, a aVar) {
        this(cVar);
    }

    private float C() {
        if (K()) {
            return this.n.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean I() {
        c cVar = this.a;
        int i = cVar.q;
        return i != 1 && cVar.r > 0 && (i == 2 || R());
    }

    private boolean J() {
        Paint.Style style = this.a.v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean K() {
        Paint.Style style = this.a.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.n.getStrokeWidth() > 0.0f;
    }

    private void M() {
        super.invalidateSelf();
    }

    private static int P(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void Q(Canvas canvas) {
        int iY = y();
        int iZ = z();
        if (Build.VERSION.SDK_INT < 21) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.a.r;
            clipBounds.inset(-i, -i);
            clipBounds.offset(iY, iZ);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(iY, iZ);
    }

    private boolean R() {
        return Build.VERSION.SDK_INT < 21 || !(O() || this.f.isConvex());
    }

    private boolean d0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.a.d == null || color2 == (colorForState2 = this.a.d.getColorForState(iArr, (color2 = this.m.getColor())))) {
            z = false;
        } else {
            this.m.setColor(colorForState2);
            z = true;
        }
        if (this.a.f4214e == null || color == (colorForState = this.a.f4214e.getColorForState(iArr, (color = this.n.getColor())))) {
            return z;
        }
        this.n.setColor(colorForState);
        return true;
    }

    private PorterDuffColorFilter e(Paint paint, boolean z) {
        int color;
        int iK;
        if (!z || (iK = k((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(iK, PorterDuff.Mode.SRC_IN);
    }

    private boolean e0() {
        PorterDuffColorFilter porterDuffColorFilter = this.r;
        PorterDuffColorFilter porterDuffColorFilter2 = this.s;
        c cVar = this.a;
        this.r = j(cVar.g, cVar.h, this.m, true);
        c cVar2 = this.a;
        this.s = j(cVar2.f, cVar2.h, this.n, false);
        c cVar3 = this.a;
        if (cVar3.f4216u) {
            this.o.d(cVar3.g.getColorForState(getState(), 0));
        }
        return (androidx.core.util.c.a(porterDuffColorFilter, this.r) && androidx.core.util.c.a(porterDuffColorFilter2, this.s)) ? false : true;
    }

    private void f(RectF rectF, Path path) {
        g(rectF, path);
        if (this.a.j != 1.0f) {
            this.f4210e.reset();
            Matrix matrix = this.f4210e;
            float f = this.a.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f4210e);
        }
        path.computeBounds(this.f4212u, true);
    }

    private void f0() {
        float fH = H();
        this.a.r = (int) Math.ceil(0.75f * fH);
        this.a.s = (int) Math.ceil(fH * 0.25f);
        e0();
        M();
    }

    private void h() {
        k kVarX = B().x(new b(this, -C()));
        this.l = kVarX;
        this.q.d(kVarX, this.a.k, u(), this.g);
    }

    private PorterDuffColorFilter i(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = k(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? e(paint, z) : i(colorStateList, mode, z);
    }

    private int k(int i) {
        float fH = H() + x();
        com.google.android.material.j.a aVar = this.a.f4213b;
        return aVar != null ? aVar.c(i, fH) : i;
    }

    public static g l(Context context, float f) {
        int iB = com.google.android.material.g.a.b(context, R$attr.colorSurface, g.class.getSimpleName());
        g gVar = new g();
        gVar.L(context);
        gVar.U(ColorStateList.valueOf(iB));
        gVar.T(f);
        return gVar;
    }

    private void m(Canvas canvas) {
        if (this.a.s != 0) {
            canvas.drawPath(this.f, this.o.c());
        }
        for (int i = 0; i < 4; i++) {
            this.f4209b[i].b(this.o, this.a.r, canvas);
            this.c[i].b(this.o, this.a.r, canvas);
        }
        int iY = y();
        int iZ = z();
        canvas.translate(-iY, -iZ);
        canvas.drawPath(this.f, v);
        canvas.translate(iY, iZ);
    }

    private void n(Canvas canvas) {
        p(canvas, this.m, this.f, this.a.a, t());
    }

    private void p(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF);
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private void q(Canvas canvas) {
        p(canvas, this.n, this.g, this.l, u());
    }

    private RectF u() {
        RectF rectFT = t();
        float fC = C();
        this.i.set(rectFT.left + fC, rectFT.top + fC, rectFT.right - fC, rectFT.bottom - fC);
        return this.i;
    }

    public int A() {
        return this.a.r;
    }

    public k B() {
        return this.a.a;
    }

    public ColorStateList D() {
        return this.a.g;
    }

    public float E() {
        return this.a.a.r().a(t());
    }

    public float F() {
        return this.a.a.t().a(t());
    }

    public float G() {
        return this.a.p;
    }

    public float H() {
        return v() + G();
    }

    public void L(Context context) {
        this.a.f4213b = new com.google.android.material.j.a(context);
        f0();
    }

    public boolean N() {
        com.google.android.material.j.a aVar = this.a.f4213b;
        return aVar != null && aVar.d();
    }

    public boolean O() {
        return this.a.a.u(t());
    }

    public void S(float f) {
        setShapeAppearanceModel(this.a.a.w(f));
    }

    public void T(float f) {
        c cVar = this.a;
        if (cVar.o != f) {
            cVar.o = f;
            f0();
        }
    }

    public void U(ColorStateList colorStateList) {
        c cVar = this.a;
        if (cVar.d != colorStateList) {
            cVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public void V(float f) {
        c cVar = this.a;
        if (cVar.k != f) {
            cVar.k = f;
            this.d = true;
            invalidateSelf();
        }
    }

    public void W(int i, int i2, int i3, int i4) {
        c cVar = this.a;
        if (cVar.i == null) {
            cVar.i = new Rect();
        }
        this.a.i.set(i, i2, i3, i4);
        this.f4211t = this.a.i;
        invalidateSelf();
    }

    public void X(float f) {
        c cVar = this.a;
        if (cVar.n != f) {
            cVar.n = f;
            f0();
        }
    }

    public void Y(int i) {
        c cVar = this.a;
        if (cVar.f4215t != i) {
            cVar.f4215t = i;
            M();
        }
    }

    public void Z(float f, int i) {
        c0(f);
        b0(ColorStateList.valueOf(i));
    }

    public void a0(float f, ColorStateList colorStateList) {
        c0(f);
        b0(colorStateList);
    }

    public void b0(ColorStateList colorStateList) {
        c cVar = this.a;
        if (cVar.f4214e != colorStateList) {
            cVar.f4214e = colorStateList;
            onStateChange(getState());
        }
    }

    public void c0(float f) {
        this.a.l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.m.setColorFilter(this.r);
        int alpha = this.m.getAlpha();
        this.m.setAlpha(P(alpha, this.a.m));
        this.n.setColorFilter(this.s);
        this.n.setStrokeWidth(this.a.l);
        int alpha2 = this.n.getAlpha();
        this.n.setAlpha(P(alpha2, this.a.m));
        if (this.d) {
            h();
            f(t(), this.f);
            this.d = false;
        }
        if (I()) {
            canvas.save();
            Q(canvas);
            int iWidth = (int) (this.f4212u.width() - getBounds().width());
            int iHeight = (int) (this.f4212u.height() - getBounds().height());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f4212u.width()) + (this.a.r * 2) + iWidth, ((int) this.f4212u.height()) + (this.a.r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.a.r) - iWidth;
            float f3 = (getBounds().top - this.a.r) - iHeight;
            canvas2.translate(-f, -f3);
            m(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f3, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
        if (J()) {
            n(canvas);
        }
        if (K()) {
            q(canvas);
        }
        this.m.setAlpha(alpha);
        this.n.setAlpha(alpha2);
    }

    protected final void g(RectF rectF, Path path) {
        l lVar = this.q;
        c cVar = this.a;
        lVar.e(cVar.a, cVar.k, rectF, this.p, path);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.a.q == 2) {
            return;
        }
        if (O()) {
            outline.setRoundRect(getBounds(), E());
        } else {
            f(t(), this.f);
            if (this.f.isConvex()) {
                outline.setConvexPath(this.f);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f4211t;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.j.set(getBounds());
        f(t(), this.f);
        this.k.setPath(this.f, this.j);
        this.j.op(this.k, Region.Op.DIFFERENCE);
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.d = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.a.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.a.f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.a.f4214e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.a.d) != null && colorStateList4.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.a = new c(this.a);
        return this;
    }

    protected void o(Canvas canvas, Paint paint, Path path, RectF rectF) {
        p(canvas, paint, path, this.a.a, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.d = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.f.b
    protected boolean onStateChange(int[] iArr) {
        boolean z = d0(iArr) || e0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public float r() {
        return this.a.a.j().a(t());
    }

    public float s() {
        return this.a.a.l().a(t());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        c cVar = this.a;
        if (cVar.m != i) {
            cVar.m = i;
            M();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.c = colorFilter;
        M();
    }

    @Override // com.google.android.material.q.n
    public void setShapeAppearanceModel(k kVar) {
        this.a.a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        this.a.g = colorStateList;
        e0();
        M();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.a;
        if (cVar.h != mode) {
            cVar.h = mode;
            e0();
            M();
        }
    }

    protected RectF t() {
        Rect bounds = getBounds();
        this.h.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        return this.h;
    }

    public float v() {
        return this.a.o;
    }

    public ColorStateList w() {
        return this.a.d;
    }

    public float x() {
        return this.a.n;
    }

    public int y() {
        c cVar = this.a;
        return (int) (((double) cVar.s) * Math.sin(Math.toRadians(cVar.f4215t)));
    }

    public int z() {
        c cVar = this.a;
        return (int) (((double) cVar.s) * Math.cos(Math.toRadians(cVar.f4215t)));
    }

    public g() {
        this(new k());
    }

    public g(Context context, AttributeSet attributeSet, int i, int i2) {
        this(k.e(context, attributeSet, i, i2).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    private g(c cVar) {
        this.f4209b = new m.g[4];
        this.c = new m.g[4];
        this.f4210e = new Matrix();
        this.f = new Path();
        this.g = new Path();
        this.h = new RectF();
        this.i = new RectF();
        this.j = new Region();
        this.k = new Region();
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new com.google.android.material.p.a();
        this.q = new l();
        this.f4212u = new RectF();
        this.a = cVar;
        this.n.setStyle(Paint.Style.STROKE);
        this.m.setStyle(Paint.Style.FILL);
        v.setColor(-1);
        v.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        e0();
        d0(getState());
        this.p = new a();
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    static final class c extends Drawable.ConstantState {
        public k a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.google.android.material.j.a f4213b;
        public ColorFilter c;
        public ColorStateList d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f4214e;
        public ColorStateList f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f4215t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f4216u;
        public Paint.Style v;

        public c(k kVar, com.google.android.material.j.a aVar) {
            this.d = null;
            this.f4214e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.f4215t = 0;
            this.f4216u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = kVar;
            this.f4213b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this, null);
            gVar.d = true;
            return gVar;
        }

        public c(c cVar) {
            this.d = null;
            this.f4214e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.f4215t = 0;
            this.f4216u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = cVar.a;
            this.f4213b = cVar.f4213b;
            this.l = cVar.l;
            this.c = cVar.c;
            this.d = cVar.d;
            this.f4214e = cVar.f4214e;
            this.h = cVar.h;
            this.g = cVar.g;
            this.m = cVar.m;
            this.j = cVar.j;
            this.s = cVar.s;
            this.q = cVar.q;
            this.f4216u = cVar.f4216u;
            this.k = cVar.k;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
            this.r = cVar.r;
            this.f4215t = cVar.f4215t;
            this.f = cVar.f;
            this.v = cVar.v;
            if (cVar.i != null) {
                this.i = new Rect(cVar.i);
            }
        }
    }
}
