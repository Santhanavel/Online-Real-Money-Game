package com.google.android.material.q;

/* JADX INFO: compiled from: CutCornerTreatment.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends d {
    float a = -1.0f;

    @Override // com.google.android.material.q.d
    public void a(m mVar, float f, float f3, float f4) {
        mVar.n(0.0f, f4 * f3, 180.0f, 180.0f - f);
        double d = f4;
        double d3 = f3;
        mVar.l((float) (Math.sin(Math.toRadians(f)) * d * d3), (float) (Math.sin(Math.toRadians(90.0f - f)) * d * d3));
    }
}
