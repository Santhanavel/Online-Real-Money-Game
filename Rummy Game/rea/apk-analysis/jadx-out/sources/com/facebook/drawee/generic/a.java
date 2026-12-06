package com.facebook.drawee.generic;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.f;
import com.facebook.drawee.drawable.g;
import com.facebook.drawee.drawable.h;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.p;
import java.util.Iterator;
import p1.b.d.c.k;

/* JADX INFO: compiled from: GenericDraweeHierarchy.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements com.facebook.drawee.c.c {
    private final Drawable a = new ColorDrawable(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f2762b;
    private RoundingParams c;
    private final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f2763e;
    private final g f;

    a(b bVar) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("GenericDraweeHierarchy()");
        }
        this.f2762b = bVar.p();
        this.c = bVar.s();
        this.f = new g(this.a);
        int i = 1;
        int size = bVar.j() != null ? bVar.j().size() : 1;
        int i2 = (size == 0 ? 1 : size) + (bVar.m() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i2 + 6];
        drawableArr[0] = i(bVar.e(), null);
        drawableArr[1] = i(bVar.k(), bVar.l());
        drawableArr[2] = h(this.f, bVar.d(), bVar.c(), bVar.b());
        drawableArr[3] = i(bVar.n(), bVar.o());
        drawableArr[4] = i(bVar.q(), bVar.r());
        drawableArr[5] = i(bVar.h(), bVar.i());
        if (i2 > 0) {
            if (bVar.j() != null) {
                Iterator<Drawable> it = bVar.j().iterator();
                i = 0;
                while (it.hasNext()) {
                    drawableArr[i + 6] = i(it.next(), null);
                    i++;
                }
            }
            if (bVar.m() != null) {
                drawableArr[i + 6] = i(bVar.m(), null);
            }
        }
        f fVar = new f(drawableArr, false, 2);
        this.f2763e = fVar;
        fVar.s(bVar.g());
        d dVar = new d(e.e(this.f2763e, this.c));
        this.d = dVar;
        dVar.mutate();
        t();
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A(float f) {
        Drawable drawableB = this.f2763e.b(3);
        if (drawableB == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).stop();
            }
            l(3);
        } else {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).start();
            }
            j(3);
        }
        drawableB.setLevel(Math.round(f * 10000.0f));
    }

    private Drawable h(Drawable drawable, p.b bVar, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return e.g(drawable, bVar, pointF);
    }

    private Drawable i(Drawable drawable, p.b bVar) {
        return e.f(e.d(drawable, this.c, this.f2762b), bVar);
    }

    private void j(int i) {
        if (i >= 0) {
            this.f2763e.j(i);
        }
    }

    private void k() {
        l(1);
        l(2);
        l(3);
        l(4);
        l(5);
    }

    private void l(int i) {
        if (i >= 0) {
            this.f2763e.k(i);
        }
    }

    private com.facebook.drawee.drawable.c o(int i) {
        com.facebook.drawee.drawable.c cVarC = this.f2763e.c(i);
        if (cVarC.getDrawable() instanceof h) {
            cVarC = (h) cVarC.getDrawable();
        }
        return cVarC.getDrawable() instanceof o ? (o) cVarC.getDrawable() : cVarC;
    }

    private o q(int i) {
        com.facebook.drawee.drawable.c cVarO = o(i);
        return cVarO instanceof o ? (o) cVarO : e.k(cVarO, p.b.a);
    }

    private boolean r(int i) {
        return o(i) instanceof o;
    }

    private void s() {
        this.f.setDrawable(this.a);
    }

    private void t() {
        f fVar = this.f2763e;
        if (fVar != null) {
            fVar.f();
            this.f2763e.i();
            k();
            j(1);
            this.f2763e.l();
            this.f2763e.h();
        }
    }

    private void w(int i, Drawable drawable) {
        if (drawable == null) {
            this.f2763e.e(i, null);
        } else {
            o(i).setDrawable(e.d(drawable, this.c, this.f2762b));
        }
    }

    public void B(Drawable drawable) {
        w(3, drawable);
    }

    public void C(RoundingParams roundingParams) {
        this.c = roundingParams;
        e.j(this.d, roundingParams);
        for (int i = 0; i < this.f2763e.d(); i++) {
            e.i(o(i), this.c, this.f2762b);
        }
    }

    @Override // com.facebook.drawee.c.b
    public Rect a() {
        return this.d.getBounds();
    }

    @Override // com.facebook.drawee.c.c
    public void b(Drawable drawable) {
        this.d.i(drawable);
    }

    @Override // com.facebook.drawee.c.c
    public void c(Throwable th) {
        this.f2763e.f();
        k();
        if (this.f2763e.b(4) != null) {
            j(4);
        } else {
            j(1);
        }
        this.f2763e.h();
    }

    @Override // com.facebook.drawee.c.c
    public void d(Throwable th) {
        this.f2763e.f();
        k();
        if (this.f2763e.b(5) != null) {
            j(5);
        } else {
            j(1);
        }
        this.f2763e.h();
    }

    @Override // com.facebook.drawee.c.c
    public void e(float f, boolean z) {
        if (this.f2763e.b(3) == null) {
            return;
        }
        this.f2763e.f();
        A(f);
        if (z) {
            this.f2763e.l();
        }
        this.f2763e.h();
    }

    @Override // com.facebook.drawee.c.b
    public Drawable f() {
        return this.d;
    }

    @Override // com.facebook.drawee.c.c
    public void g(Drawable drawable, float f, boolean z) {
        Drawable drawableD = e.d(drawable, this.c, this.f2762b);
        drawableD.mutate();
        this.f.setDrawable(drawableD);
        this.f2763e.f();
        k();
        j(2);
        A(f);
        if (z) {
            this.f2763e.l();
        }
        this.f2763e.h();
    }

    public PointF m() {
        if (r(2)) {
            return q(2).k();
        }
        return null;
    }

    public p.b n() {
        if (r(2)) {
            return q(2).l();
        }
        return null;
    }

    public RoundingParams p() {
        return this.c;
    }

    @Override // com.facebook.drawee.c.c
    public void reset() {
        s();
        t();
    }

    public void u(p.b bVar) {
        k.g(bVar);
        q(2).n(bVar);
    }

    public void v(Drawable drawable) {
        w(0, drawable);
    }

    public void x(int i) {
        this.f2763e.s(i);
    }

    public void y(f.a aVar) {
        this.f2763e.r(aVar);
    }

    public void z(Drawable drawable, p.b bVar) {
        w(1, drawable);
        q(1).n(bVar);
    }
}
