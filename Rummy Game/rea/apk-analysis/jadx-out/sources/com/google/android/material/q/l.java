package com.google.android.material.q;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    private final m[] a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f4221b = new Matrix[4];
    private final Matrix[] c = new Matrix[4];
    private final PointF d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f4222e = new m();
    private final float[] f = new float[2];
    private final float[] g = new float[2];

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface a {
        void a(m mVar, Matrix matrix, int i);

        void b(m mVar, Matrix matrix, int i);
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static final class b {
        public final k a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f4223b;
        public final RectF c;
        public final a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f4224e;

        b(k kVar, float f, RectF rectF, a aVar, Path path) {
            this.d = aVar;
            this.a = kVar;
            this.f4224e = f;
            this.c = rectF;
            this.f4223b = path;
        }
    }

    public l() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new m();
            this.f4221b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    private float a(int i) {
        return (i + 1) * 90;
    }

    private void b(b bVar, int i) {
        this.f[0] = this.a[i].j();
        this.f[1] = this.a[i].k();
        this.f4221b[i].mapPoints(this.f);
        if (i == 0) {
            Path path = bVar.f4223b;
            float[] fArr = this.f;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = bVar.f4223b;
            float[] fArr2 = this.f;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.a[i].d(this.f4221b[i], bVar.f4223b);
        a aVar = bVar.d;
        if (aVar != null) {
            aVar.a(this.a[i], this.f4221b[i], i);
        }
    }

    private void c(b bVar, int i) {
        int i2 = (i + 1) % 4;
        this.f[0] = this.a[i].h();
        this.f[1] = this.a[i].i();
        this.f4221b[i].mapPoints(this.f);
        this.g[0] = this.a[i2].j();
        this.g[1] = this.a[i2].k();
        this.f4221b[i2].mapPoints(this.g);
        float[] fArr = this.f;
        float f = fArr[0];
        float[] fArr2 = this.g;
        float fMax = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(bVar.c, i);
        this.f4222e.m(0.0f, 0.0f);
        j(i, bVar.a).a(fMax, fI, bVar.f4224e, this.f4222e);
        this.f4222e.d(this.c[i], bVar.f4223b);
        a aVar = bVar.d;
        if (aVar != null) {
            aVar.b(this.f4222e, this.c[i], i);
        }
    }

    private void f(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private c g(int i, k kVar) {
        if (i == 1) {
            return kVar.l();
        }
        if (i != 2) {
            return i != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    private d h(int i, k kVar) {
        if (i == 1) {
            return kVar.k();
        }
        if (i != 2) {
            return i != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    private float i(RectF rectF, int i) {
        float[] fArr = this.f;
        m[] mVarArr = this.a;
        fArr[0] = mVarArr[i].c;
        fArr[1] = mVarArr[i].d;
        this.f4221b[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.f[0]) : Math.abs(rectF.centerY() - this.f[1]);
    }

    private f j(int i, k kVar) {
        if (i == 1) {
            return kVar.h();
        }
        if (i != 2) {
            return i != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    private void k(b bVar, int i) {
        h(i, bVar.a).b(this.a[i], 90.0f, bVar.f4224e, bVar.c, g(i, bVar.a));
        float fA = a(i);
        this.f4221b[i].reset();
        f(i, bVar.c, this.d);
        Matrix matrix = this.f4221b[i];
        PointF pointF = this.d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f4221b[i].preRotate(fA);
    }

    private void l(int i) {
        this.f[0] = this.a[i].h();
        this.f[1] = this.a[i].i();
        this.f4221b[i].mapPoints(this.f);
        float fA = a(i);
        this.c[i].reset();
        Matrix matrix = this.c[i];
        float[] fArr = this.f;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.c[i].preRotate(fA);
    }

    public void d(k kVar, float f, RectF rectF, Path path) {
        e(kVar, f, rectF, null, path);
    }

    public void e(k kVar, float f, RectF rectF, a aVar, Path path) {
        path.rewind();
        b bVar = new b(kVar, f, rectF, aVar, path);
        for (int i = 0; i < 4; i++) {
            k(bVar, i);
            l(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(bVar, i2);
            c(bVar, i2);
        }
        path.close();
    }
}
