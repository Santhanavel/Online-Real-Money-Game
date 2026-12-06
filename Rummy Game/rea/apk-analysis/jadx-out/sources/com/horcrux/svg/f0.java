package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: compiled from: ViewBox.java */
/* JADX INFO: loaded from: classes2.dex */
class f0 {
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    static Matrix a(RectF rectF, RectF rectF2, String str, int i) {
        double dMin;
        double d;
        double d3;
        double d4 = rectF.left;
        double d5 = rectF.top;
        double dWidth = rectF.width();
        double dHeight = rectF.height();
        double d6 = rectF2.left;
        double d7 = rectF2.top;
        double dWidth2 = rectF2.width();
        double dHeight2 = rectF2.height();
        double dMax = dWidth2 / dWidth;
        double d8 = dHeight2 / dHeight;
        double d9 = d6 - (d4 * dMax);
        double d10 = d7 - (d5 * d8);
        if (i == 2) {
            dMin = Math.min(dMax, d8);
            if (dMin > 1.0d) {
                d = 2.0d;
                d9 -= ((dWidth2 / dMin) - dWidth) / 2.0d;
                d3 = (dHeight2 / dMin) - dHeight;
            } else {
                d = 2.0d;
                d9 -= (dWidth2 - (dWidth * dMin)) / 2.0d;
                d3 = dHeight2 - (dHeight * dMin);
            }
            d10 -= d3 / d;
            d8 = dMin;
        } else {
            if (str.equals("none") || i != 0) {
                if (!str.equals("none") && i == 1) {
                    dMax = Math.max(dMax, d8);
                }
                if (str.contains("xMid")) {
                    d9 += (dWidth2 - (dWidth * dMax)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    d9 += dWidth2 - (dWidth * dMax);
                }
                if (str.contains("YMid")) {
                    d10 += (dHeight2 - (dHeight * d8)) / 2.0d;
                }
                if (str.contains("YMax")) {
                    d10 += dHeight2 - (dHeight * d8);
                }
                dMin = dMax;
            } else {
                dMax = Math.min(dMax, d8);
            }
            d8 = dMax;
            if (str.contains("xMid")) {
                d9 += (dWidth2 - (dWidth * dMax)) / 2.0d;
            }
            if (str.contains("xMax")) {
                d9 += dWidth2 - (dWidth * dMax);
            }
            if (str.contains("YMid")) {
                d10 += (dHeight2 - (dHeight * d8)) / 2.0d;
            }
            if (str.contains("YMax")) {
                d10 += dHeight2 - (dHeight * d8);
            }
            dMin = dMax;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d9, (float) d10);
        matrix.preScale((float) dMin, (float) d8);
        return matrix;
    }
}
