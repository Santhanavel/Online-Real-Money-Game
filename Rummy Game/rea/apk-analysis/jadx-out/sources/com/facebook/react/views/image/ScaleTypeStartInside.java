package com.facebook.react.views.image;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.p;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleTypeStartInside extends p.a {
    public static final p.b INSTANCE = new ScaleTypeStartInside();

    @Override // com.facebook.drawee.drawable.p.a
    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
        float fMin = Math.min(Math.min(f4, f5), 1.0f);
        float f6 = rect.left;
        float f7 = rect.top;
        matrix.setScale(fMin, fMin);
        matrix.postTranslate((int) (f6 + 0.5f), (int) (f7 + 0.5f));
    }

    public String toString() {
        return "start_inside";
    }
}
