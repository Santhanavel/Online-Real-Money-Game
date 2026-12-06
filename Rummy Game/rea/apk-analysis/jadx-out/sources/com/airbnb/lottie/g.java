package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.t.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.airbnb.lottie.e f2009b;
    private final ArrayList<p> g;
    private final ValueAnimator.AnimatorUpdateListener h;
    private ImageView.ScaleType i;
    private com.airbnb.lottie.s.b j;
    private String k;
    private com.airbnb.lottie.b l;
    private com.airbnb.lottie.s.a m;
    com.airbnb.lottie.a n;
    q o;
    private boolean p;
    private com.airbnb.lottie.model.layer.b q;
    private int r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2011t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2012u;
    private boolean v;
    private final Matrix a = new Matrix();
    private final com.airbnb.lottie.u.e c = new com.airbnb.lottie.u.e();
    private float d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2010e = true;
    private boolean f = false;

    /* JADX INFO: compiled from: LottieDrawable.java */
    class a implements p {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.W(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class b implements p {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2014b;

        b(int i, int i2) {
            this.a = i;
            this.f2014b = i2;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.V(this.a, this.f2014b);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class c implements p {
        final /* synthetic */ float a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f2015b;

        c(float f, float f3) {
            this.a = f;
            this.f2015b = f3;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.X(this.a, this.f2015b);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class d implements p {
        final /* synthetic */ int a;

        d(int i) {
            this.a = i;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.P(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class e implements p {
        final /* synthetic */ float a;

        e(float f) {
            this.a = f;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.c0(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class f implements p {
        final /* synthetic */ com.airbnb.lottie.model.d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f2018b;
        final /* synthetic */ com.airbnb.lottie.v.c c;

        f(com.airbnb.lottie.model.d dVar, Object obj, com.airbnb.lottie.v.c cVar) {
            this.a = dVar;
            this.f2018b = obj;
            this.c = cVar;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.d(this.a, this.f2018b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieDrawable.java */
    class C0107g implements ValueAnimator.AnimatorUpdateListener {
        C0107g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (g.this.q != null) {
                g.this.q.G(g.this.c.h());
            }
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class h implements p {
        h() {
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.I();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class i implements p {
        i() {
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.K();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class j implements p {
        final /* synthetic */ int a;

        j(int i) {
            this.a = i;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.Y(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class k implements p {
        final /* synthetic */ float a;

        k(float f) {
            this.a = f;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.a0(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class l implements p {
        final /* synthetic */ int a;

        l(int i) {
            this.a = i;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.S(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class m implements p {
        final /* synthetic */ float a;

        m(float f) {
            this.a = f;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.U(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class n implements p {
        final /* synthetic */ String a;

        n(String str) {
            this.a = str;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.Z(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class o implements p {
        final /* synthetic */ String a;

        o(String str) {
            this.a = str;
        }

        @Override // com.airbnb.lottie.g.p
        public void a(com.airbnb.lottie.e eVar) {
            g.this.T(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private interface p {
        void a(com.airbnb.lottie.e eVar);
    }

    public g() {
        new HashSet();
        this.g = new ArrayList<>();
        C0107g c0107g = new C0107g();
        this.h = c0107g;
        this.r = 255;
        this.f2012u = true;
        this.v = false;
        this.c.addUpdateListener(c0107g);
    }

    private void e() {
        this.q = new com.airbnb.lottie.model.layer.b(this, s.a(this.f2009b), this.f2009b.j(), this.f2009b);
    }

    private void h(Canvas canvas) {
        if (ImageView.ScaleType.FIT_XY == this.i) {
            i(canvas);
        } else {
            j(canvas);
        }
    }

    private void i(Canvas canvas) {
        float f3;
        if (this.q == null) {
            return;
        }
        int iSave = -1;
        Rect bounds = getBounds();
        float fWidth = bounds.width() / this.f2009b.b().width();
        float fHeight = bounds.height() / this.f2009b.b().height();
        if (this.f2012u) {
            float fMin = Math.min(fWidth, fHeight);
            if (fMin < 1.0f) {
                f3 = 1.0f / fMin;
                fWidth /= f3;
                fHeight /= f3;
            } else {
                f3 = 1.0f;
            }
            if (f3 > 1.0f) {
                iSave = canvas.save();
                float fWidth2 = bounds.width() / 2.0f;
                float fHeight2 = bounds.height() / 2.0f;
                float f4 = fWidth2 * fMin;
                float f5 = fMin * fHeight2;
                canvas.translate(fWidth2 - f4, fHeight2 - f5);
                canvas.scale(f3, f3, f4, f5);
            }
        }
        this.a.reset();
        this.a.preScale(fWidth, fHeight);
        this.q.f(canvas, this.a, this.r);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private void j(Canvas canvas) {
        float f3;
        if (this.q == null) {
            return;
        }
        float f4 = this.d;
        float fV = v(canvas);
        if (f4 > fV) {
            f3 = this.d / fV;
        } else {
            fV = f4;
            f3 = 1.0f;
        }
        int iSave = -1;
        if (f3 > 1.0f) {
            iSave = canvas.save();
            float fWidth = this.f2009b.b().width() / 2.0f;
            float fHeight = this.f2009b.b().height() / 2.0f;
            float f5 = fWidth * fV;
            float f6 = fHeight * fV;
            canvas.translate((B() * fWidth) - f5, (B() * fHeight) - f6);
            canvas.scale(f3, f3, f5, f6);
        }
        this.a.reset();
        this.a.preScale(fV, fV);
        this.q.f(canvas, this.a, this.r);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private void l0() {
        if (this.f2009b == null) {
            return;
        }
        float fB = B();
        setBounds(0, 0, (int) (this.f2009b.b().width() * fB), (int) (this.f2009b.b().height() * fB));
    }

    private Context o() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private com.airbnb.lottie.s.a p() {
        if (getCallback() == null) {
            return null;
        }
        if (this.m == null) {
            this.m = new com.airbnb.lottie.s.a(getCallback(), this.n);
        }
        return this.m;
    }

    private com.airbnb.lottie.s.b s() {
        if (getCallback() == null) {
            return null;
        }
        com.airbnb.lottie.s.b bVar = this.j;
        if (bVar != null && !bVar.b(o())) {
            this.j = null;
        }
        if (this.j == null) {
            this.j = new com.airbnb.lottie.s.b(getCallback(), this.k, this.l, this.f2009b.i());
        }
        return this.j;
    }

    private float v(Canvas canvas) {
        return Math.min(canvas.getWidth() / this.f2009b.b().width(), canvas.getHeight() / this.f2009b.b().height());
    }

    public int A() {
        return this.c.getRepeatMode();
    }

    public float B() {
        return this.d;
    }

    public float C() {
        return this.c.m();
    }

    public q D() {
        return this.o;
    }

    public Typeface E(String str, String str2) {
        com.airbnb.lottie.s.a aVarP = p();
        if (aVarP != null) {
            return aVarP.b(str, str2);
        }
        return null;
    }

    public boolean F() {
        com.airbnb.lottie.u.e eVar = this.c;
        if (eVar == null) {
            return false;
        }
        return eVar.isRunning();
    }

    public boolean G() {
        return this.f2011t;
    }

    public void H() {
        this.g.clear();
        this.c.o();
    }

    public void I() {
        if (this.q == null) {
            this.g.add(new h());
            return;
        }
        if (this.f2010e || z() == 0) {
            this.c.p();
        }
        if (this.f2010e) {
            return;
        }
        P((int) (C() < 0.0f ? w() : u()));
        this.c.g();
    }

    public List<com.airbnb.lottie.model.d> J(com.airbnb.lottie.model.d dVar) {
        if (this.q == null) {
            com.airbnb.lottie.u.d.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.q.c(dVar, 0, arrayList, new com.airbnb.lottie.model.d(new String[0]));
        return arrayList;
    }

    public void K() {
        if (this.q == null) {
            this.g.add(new i());
            return;
        }
        if (this.f2010e || z() == 0) {
            this.c.t();
        }
        if (this.f2010e) {
            return;
        }
        P((int) (C() < 0.0f ? w() : u()));
        this.c.g();
    }

    public void L() {
        this.c.u();
    }

    public void M(boolean z) {
        this.f2011t = z;
    }

    public boolean N(com.airbnb.lottie.e eVar) {
        if (this.f2009b == eVar) {
            return false;
        }
        this.v = false;
        g();
        this.f2009b = eVar;
        e();
        this.c.v(eVar);
        c0(this.c.getAnimatedFraction());
        g0(this.d);
        l0();
        Iterator it = new ArrayList(this.g).iterator();
        while (it.hasNext()) {
            ((p) it.next()).a(eVar);
            it.remove();
        }
        this.g.clear();
        eVar.u(this.s);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void O(com.airbnb.lottie.a aVar) {
        this.n = aVar;
        com.airbnb.lottie.s.a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.c(aVar);
        }
    }

    public void P(int i2) {
        if (this.f2009b == null) {
            this.g.add(new d(i2));
        } else {
            this.c.x(i2);
        }
    }

    public void Q(com.airbnb.lottie.b bVar) {
        this.l = bVar;
        com.airbnb.lottie.s.b bVar2 = this.j;
        if (bVar2 != null) {
            bVar2.d(bVar);
        }
    }

    public void R(String str) {
        this.k = str;
    }

    public void S(int i2) {
        if (this.f2009b == null) {
            this.g.add(new l(i2));
        } else {
            this.c.y(i2 + 0.99f);
        }
    }

    public void T(String str) {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            this.g.add(new o(str));
            return;
        }
        com.airbnb.lottie.model.g gVarK = eVar.k(str);
        if (gVarK != null) {
            S((int) (gVarK.f2065b + gVarK.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void U(float f3) {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            this.g.add(new m(f3));
        } else {
            S((int) com.airbnb.lottie.u.g.j(eVar.o(), this.f2009b.f(), f3));
        }
    }

    public void V(int i2, int i3) {
        if (this.f2009b == null) {
            this.g.add(new b(i2, i3));
        } else {
            this.c.z(i2, i3 + 0.99f);
        }
    }

    public void W(String str) {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            this.g.add(new a(str));
            return;
        }
        com.airbnb.lottie.model.g gVarK = eVar.k(str);
        if (gVarK != null) {
            int i2 = (int) gVarK.f2065b;
            V(i2, ((int) gVarK.c) + i2);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void X(float f3, float f4) {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            this.g.add(new c(f3, f4));
        } else {
            V((int) com.airbnb.lottie.u.g.j(eVar.o(), this.f2009b.f(), f3), (int) com.airbnb.lottie.u.g.j(this.f2009b.o(), this.f2009b.f(), f4));
        }
    }

    public void Y(int i2) {
        if (this.f2009b == null) {
            this.g.add(new j(i2));
        } else {
            this.c.A(i2);
        }
    }

    public void Z(String str) {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            this.g.add(new n(str));
            return;
        }
        com.airbnb.lottie.model.g gVarK = eVar.k(str);
        if (gVarK != null) {
            Y((int) gVarK.f2065b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void a0(float f3) {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            this.g.add(new k(f3));
        } else {
            Y((int) com.airbnb.lottie.u.g.j(eVar.o(), this.f2009b.f(), f3));
        }
    }

    public void b0(boolean z) {
        this.s = z;
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar != null) {
            eVar.u(z);
        }
    }

    public void c(Animator.AnimatorListener animatorListener) {
        this.c.addListener(animatorListener);
    }

    public void c0(float f3) {
        if (this.f2009b == null) {
            this.g.add(new e(f3));
            return;
        }
        com.airbnb.lottie.c.a("Drawable#setProgress");
        this.c.x(com.airbnb.lottie.u.g.j(this.f2009b.o(), this.f2009b.f(), f3));
        com.airbnb.lottie.c.b("Drawable#setProgress");
    }

    public <T> void d(com.airbnb.lottie.model.d dVar, T t2, com.airbnb.lottie.v.c<T> cVar) {
        if (this.q == null) {
            this.g.add(new f(dVar, t2, cVar));
            return;
        }
        boolean zIsEmpty = true;
        if (dVar.d() != null) {
            dVar.d().g(t2, cVar);
        } else {
            List<com.airbnb.lottie.model.d> listJ = J(dVar);
            for (int i2 = 0; i2 < listJ.size(); i2++) {
                listJ.get(i2).d().g(t2, cVar);
            }
            zIsEmpty = true ^ listJ.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t2 == com.airbnb.lottie.l.A) {
                c0(y());
            }
        }
    }

    public void d0(int i2) {
        this.c.setRepeatCount(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.v = false;
        com.airbnb.lottie.c.a("Drawable#draw");
        if (this.f) {
            try {
                h(canvas);
            } catch (Throwable th) {
                com.airbnb.lottie.u.d.b("Lottie crashed in draw!", th);
            }
        } else {
            h(canvas);
        }
        com.airbnb.lottie.c.b("Drawable#draw");
    }

    public void e0(int i2) {
        this.c.setRepeatMode(i2);
    }

    public void f() {
        this.g.clear();
        this.c.cancel();
    }

    public void f0(boolean z) {
        this.f = z;
    }

    public void g() {
        if (this.c.isRunning()) {
            this.c.cancel();
        }
        this.f2009b = null;
        this.q = null;
        this.j = null;
        this.c.f();
        invalidateSelf();
    }

    public void g0(float f3) {
        this.d = f3;
        l0();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            return -1;
        }
        return (int) (eVar.b().height() * B());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar == null) {
            return -1;
        }
        return (int) (eVar.b().width() * B());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    void h0(ImageView.ScaleType scaleType) {
        this.i = scaleType;
    }

    public void i0(float f3) {
        this.c.B(f3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.v) {
            return;
        }
        this.v = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return F();
    }

    void j0(Boolean bool) {
        this.f2010e = bool.booleanValue();
    }

    public void k(boolean z) {
        if (this.p == z) {
            return;
        }
        if (Build.VERSION.SDK_INT < 19) {
            com.airbnb.lottie.u.d.c("Merge paths are not supported pre-Kit Kat.");
            return;
        }
        this.p = z;
        if (this.f2009b != null) {
            e();
        }
    }

    public void k0(q qVar) {
        this.o = qVar;
    }

    public boolean l() {
        return this.p;
    }

    public void m() {
        this.g.clear();
        this.c.g();
    }

    public boolean m0() {
        return this.o == null && this.f2009b.c().j() > 0;
    }

    public com.airbnb.lottie.e n() {
        return this.f2009b;
    }

    public int q() {
        return (int) this.c.i();
    }

    public Bitmap r(String str) {
        com.airbnb.lottie.s.b bVarS = s();
        if (bVarS != null) {
            return bVarS.a(str);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.r = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        com.airbnb.lottie.u.d.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        I();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m();
    }

    public String t() {
        return this.k;
    }

    public float u() {
        return this.c.k();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public float w() {
        return this.c.l();
    }

    public com.airbnb.lottie.o x() {
        com.airbnb.lottie.e eVar = this.f2009b;
        if (eVar != null) {
            return eVar.m();
        }
        return null;
    }

    public float y() {
        return this.c.h();
    }

    public int z() {
        return this.c.getRepeatCount();
    }
}
