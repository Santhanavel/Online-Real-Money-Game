package com.airbnb.lottie.r.b;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements e, m, j, com.airbnb.lottie.r.c.a.b, k {
    private final Matrix a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f2106b = new Path();
    private final com.airbnb.lottie.g c;
    private final com.airbnb.lottie.model.layer.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2107e;
    private final boolean f;
    private final com.airbnb.lottie.r.c.a<Float, Float> g;
    private final com.airbnb.lottie.r.c.a<Float, Float> h;
    private final com.airbnb.lottie.r.c.o i;
    private d j;

    public p(com.airbnb.lottie.g gVar, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.g gVar2) {
        this.c = gVar;
        this.d = aVar;
        this.f2107e = gVar2.c();
        this.f = gVar2.f();
        com.airbnb.lottie.r.c.a<Float, Float> aVarA = gVar2.b().a();
        this.g = aVarA;
        aVar.i(aVarA);
        this.g.a(this);
        com.airbnb.lottie.r.c.a<Float, Float> aVarA2 = gVar2.d().a();
        this.h = aVarA2;
        aVar.i(aVarA2);
        this.h.a(this);
        com.airbnb.lottie.r.c.o oVarB = gVar2.e().b();
        this.i = oVarB;
        oVarB.a(aVar);
        this.i.b(this);
    }

    @Override // com.airbnb.lottie.r.c.a.b
    public void a() {
        this.c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
        this.j.b(list, list2);
    }

    @Override // com.airbnb.lottie.model.e
    public void c(com.airbnb.lottie.model.d dVar, int i, List<com.airbnb.lottie.model.d> list, com.airbnb.lottie.model.d dVar2) {
        com.airbnb.lottie.u.g.l(dVar, i, list, dVar2, this);
    }

    @Override // com.airbnb.lottie.r.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        this.j.d(rectF, matrix, z);
    }

    @Override // com.airbnb.lottie.r.b.j
    public void e(ListIterator<c> listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new d(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // com.airbnb.lottie.r.b.e
    public void f(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        float fFloatValue3 = this.i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.i.e().h().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + fFloatValue2));
            this.j.f(canvas, this.a, (int) (i * com.airbnb.lottie.u.g.j(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        if (this.i.c(t2, cVar)) {
            return;
        }
        if (t2 == com.airbnb.lottie.l.q) {
            this.g.m(cVar);
        } else if (t2 == com.airbnb.lottie.l.r) {
            this.h.m(cVar);
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.f2107e;
    }

    @Override // com.airbnb.lottie.r.b.m
    public Path getPath() {
        Path path = this.j.getPath();
        this.f2106b.reset();
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.g(i + fFloatValue2));
            this.f2106b.addPath(path, this.a);
        }
        return this.f2106b;
    }
}
