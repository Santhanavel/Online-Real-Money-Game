package com.google.android.material.q;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    @Deprecated
    public float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f4225b;

    @Deprecated
    public float c;

    @Deprecated
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f4226e;

    @Deprecated
    public float f;
    private final List<f> g = new ArrayList();
    private final List<g> h = new ArrayList();

    /* JADX INFO: compiled from: ShapePath.java */
    class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f4227b;
        final /* synthetic */ Matrix c;

        a(m mVar, List list, Matrix matrix) {
            this.f4227b = list;
            this.c = matrix;
        }

        @Override // com.google.android.material.q.m.g
        public void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas) {
            Iterator it = this.f4227b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.c, aVar, i, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f4228b;

        public b(d dVar) {
            this.f4228b = dVar;
        }

        @Override // com.google.android.material.q.m.g
        public void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f4228b.k(), this.f4228b.o(), this.f4228b.l(), this.f4228b.j()), i, this.f4228b.m(), this.f4228b.n());
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class c extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f4229b;
        private final float c;
        private final float d;

        public c(e eVar, float f, float f3) {
            this.f4229b = eVar;
            this.c = f;
            this.d = f3;
        }

        @Override // com.google.android.material.q.m.g
        public void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f4229b.c - this.d, this.f4229b.f4232b - this.c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.c, this.d);
            matrix2.preRotate(c());
            aVar.b(canvas, matrix2, rectF, i);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f4229b.c - this.d) / (this.f4229b.f4232b - this.c)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class d extends f {
        private static final RectF h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f4230b;

        @Deprecated
        public float c;

        @Deprecated
        public float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f4231e;

        @Deprecated
        public float f;

        @Deprecated
        public float g;

        public d(float f, float f3, float f4, float f5) {
            q(f);
            u(f3);
            r(f4);
            p(f5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f4231e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f4230b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.c;
        }

        private void p(float f) {
            this.f4231e = f;
        }

        private void q(float f) {
            this.f4230b = f;
        }

        private void r(float f) {
            this.d = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f) {
            this.f = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f) {
            this.g = f;
        }

        private void u(float f) {
            this.c = f;
        }

        @Override // com.google.android.material.q.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            h.set(k(), o(), l(), j());
            path.arcTo(h, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4232b;
        private float c;

        @Override // com.google.android.material.q.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f4232b, this.c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class f {
        protected final Matrix a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static abstract class g {
        static final Matrix a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas);

        public final void b(com.google.android.material.p.a aVar, int i, Canvas canvas) {
            a(a, aVar, i, canvas);
        }
    }

    public m() {
        m(0.0f, 0.0f);
    }

    private void b(float f3) {
        if (f() == f3) {
            return;
        }
        float f4 = ((f3 - f()) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        d dVar = new d(h(), i(), h(), i());
        dVar.s(f());
        dVar.t(f4);
        this.h.add(new b(dVar));
        o(f3);
    }

    private void c(g gVar, float f3, float f4) {
        b(f3);
        this.h.add(gVar);
        o(f4);
    }

    private float f() {
        return this.f4226e;
    }

    private float g() {
        return this.f;
    }

    private void o(float f3) {
        this.f4226e = f3;
    }

    private void p(float f3) {
        this.f = f3;
    }

    private void q(float f3) {
        this.c = f3;
    }

    private void r(float f3) {
        this.d = f3;
    }

    private void s(float f3) {
        this.a = f3;
    }

    private void t(float f3) {
        this.f4225b = f3;
    }

    public void a(float f3, float f4, float f5, float f6, float f7, float f8) {
        d dVar = new d(f3, f4, f5, f6);
        dVar.s(f7);
        dVar.t(f8);
        this.g.add(dVar);
        b bVar = new b(dVar);
        float f9 = f7 + f8;
        boolean z = f8 < 0.0f;
        if (z) {
            f7 = (f7 + 180.0f) % 360.0f;
        }
        c(bVar, f7, z ? (180.0f + f9) % 360.0f : f9);
        double d3 = f9;
        q(((f3 + f5) * 0.5f) + (((f5 - f3) / 2.0f) * ((float) Math.cos(Math.toRadians(d3)))));
        r(((f4 + f6) * 0.5f) + (((f6 - f4) / 2.0f) * ((float) Math.sin(Math.toRadians(d3)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.get(i).a(matrix, path);
        }
    }

    g e(Matrix matrix) {
        b(g());
        return new a(this, new ArrayList(this.h), matrix);
    }

    float h() {
        return this.c;
    }

    float i() {
        return this.d;
    }

    float j() {
        return this.a;
    }

    float k() {
        return this.f4225b;
    }

    public void l(float f3, float f4) {
        e eVar = new e();
        eVar.f4232b = f3;
        eVar.c = f4;
        this.g.add(eVar);
        c cVar = new c(eVar, h(), i());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        q(f3);
        r(f4);
    }

    public void m(float f3, float f4) {
        n(f3, f4, 270.0f, 0.0f);
    }

    public void n(float f3, float f4, float f5, float f6) {
        s(f3);
        t(f4);
        q(f3);
        r(f4);
        o(f5);
        p((f5 + f6) % 360.0f);
        this.g.clear();
        this.h.clear();
    }
}
