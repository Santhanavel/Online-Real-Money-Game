package com.airbnb.lottie.r.c;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends com.airbnb.lottie.v.a<PointF> {
    private Path o;
    private final com.airbnb.lottie.v.a<PointF> p;

    public h(com.airbnb.lottie.e eVar, com.airbnb.lottie.v.a<PointF> aVar) {
        super(eVar, aVar.f2139b, aVar.c, aVar.d, aVar.f2140e, aVar.f);
        this.p = aVar;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        T t2;
        T t3 = this.c;
        boolean z = (t3 == 0 || (t2 = this.f2139b) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.c;
        if (t4 == 0 || z) {
            return;
        }
        com.airbnb.lottie.v.a<PointF> aVar = this.p;
        this.o = com.airbnb.lottie.u.h.d((PointF) this.f2139b, (PointF) t4, aVar.m, aVar.n);
    }

    Path j() {
        return this.o;
    }
}
