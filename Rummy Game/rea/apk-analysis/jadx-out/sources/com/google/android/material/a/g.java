package com.google.android.material.a;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements TypeEvaluator<Matrix> {
    private final float[] a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f4082b = new float[9];
    private final Matrix c = new Matrix();

    public Matrix a(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.a);
        matrix2.getValues(this.f4082b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f4082b;
            float f3 = fArr[i];
            float[] fArr2 = this.a;
            fArr[i] = fArr2[i] + ((f3 - fArr2[i]) * f);
        }
        this.c.setValues(this.f4082b);
        return this.c;
    }
}
