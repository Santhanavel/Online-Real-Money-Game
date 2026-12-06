package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private final List<com.airbnb.lottie.model.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f2058b;
    private boolean c;

    public h(PointF pointF, boolean z, List<com.airbnb.lottie.model.a> list) {
        this.f2058b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    private void e(float f, float f3) {
        if (this.f2058b == null) {
            this.f2058b = new PointF();
        }
        this.f2058b.set(f, f3);
    }

    public List<com.airbnb.lottie.model.a> a() {
        return this.a;
    }

    public PointF b() {
        return this.f2058b;
    }

    public void c(h hVar, h hVar2, float f) {
        if (this.f2058b == null) {
            this.f2058b = new PointF();
        }
        this.c = hVar.d() || hVar2.d();
        if (hVar.a().size() != hVar2.a().size()) {
            com.airbnb.lottie.u.d.c("Curves must have the same number of control points. Shape 1: " + hVar.a().size() + "\tShape 2: " + hVar2.a().size());
        }
        int iMin = Math.min(hVar.a().size(), hVar2.a().size());
        if (this.a.size() < iMin) {
            for (int size = this.a.size(); size < iMin; size++) {
                this.a.add(new com.airbnb.lottie.model.a());
            }
        } else if (this.a.size() > iMin) {
            for (int size2 = this.a.size() - 1; size2 >= iMin; size2--) {
                List<com.airbnb.lottie.model.a> list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = hVar.b();
        PointF pointFB2 = hVar2.b();
        e(com.airbnb.lottie.u.g.j(pointFB.x, pointFB2.x, f), com.airbnb.lottie.u.g.j(pointFB.y, pointFB2.y, f));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            com.airbnb.lottie.model.a aVar = hVar.a().get(size3);
            com.airbnb.lottie.model.a aVar2 = hVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.a.get(size3).d(com.airbnb.lottie.u.g.j(pointFA.x, pointFA2.x, f), com.airbnb.lottie.u.g.j(pointFA.y, pointFA2.y, f));
            this.a.get(size3).e(com.airbnb.lottie.u.g.j(pointFB3.x, pointFB4.x, f), com.airbnb.lottie.u.g.j(pointFB3.y, pointFB4.y, f));
            this.a.get(size3).f(com.airbnb.lottie.u.g.j(pointFC.x, pointFC2.x, f), com.airbnb.lottie.u.g.j(pointFC.y, pointFC2.y, f));
        }
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + '}';
    }

    public h() {
        this.a = new ArrayList();
    }
}
