package com.airbnb.lottie.model.i;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements m<PointF, PointF> {
    private final List<com.airbnb.lottie.v.a<PointF>> a;

    public e(List<com.airbnb.lottie.v.a<PointF>> list) {
        this.a = list;
    }

    @Override // com.airbnb.lottie.model.i.m
    public com.airbnb.lottie.r.c.a<PointF, PointF> a() {
        return this.a.get(0).h() ? new com.airbnb.lottie.r.c.j(this.a) : new com.airbnb.lottie.r.c.i(this.a);
    }

    @Override // com.airbnb.lottie.model.i.m
    public List<com.airbnb.lottie.v.a<PointF>> b() {
        return this.a;
    }

    @Override // com.airbnb.lottie.model.i.m
    public boolean c() {
        return this.a.size() == 1 && this.a.get(0).h();
    }
}
