package com.airbnb.lottie.model.content;

/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private final float[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f2049b;

    public c(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.f2049b = iArr;
    }

    public int[] a() {
        return this.f2049b;
    }

    public float[] b() {
        return this.a;
    }

    public int c() {
        return this.f2049b.length;
    }

    public void d(c cVar, c cVar2, float f) {
        if (cVar.f2049b.length == cVar2.f2049b.length) {
            for (int i = 0; i < cVar.f2049b.length; i++) {
                this.a[i] = com.airbnb.lottie.u.g.j(cVar.a[i], cVar2.a[i], f);
                this.f2049b[i] = com.airbnb.lottie.u.b.c(f, cVar.f2049b[i], cVar2.f2049b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.f2049b.length + " vs " + cVar2.f2049b.length + ")");
    }
}
