package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: loaded from: classes2.dex */
class Brush {
    private final BrushType a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SVGLength[] f4972b;
    private ReadableArray c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4973e;
    private Matrix f;
    private Rect g;
    private t h;

    enum BrushType {
        LINEAR_GRADIENT,
        RADIAL_GRADIENT,
        PATTERN
    }

    enum BrushUnits {
        OBJECT_BOUNDING_BOX,
        USER_SPACE_ON_USE
    }

    Brush(BrushType brushType, SVGLength[] sVGLengthArr, BrushUnits brushUnits) {
        this.a = brushType;
        this.f4972b = sVGLengthArr;
        this.d = brushUnits == BrushUnits.OBJECT_BOUNDING_BOX;
    }

    private RectF a(RectF rectF) {
        float f;
        if (!this.d) {
            rectF = new RectF(this.g);
        }
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f3 = 0.0f;
        if (this.d) {
            f3 = rectF.left;
            f = rectF.top;
        } else {
            f = 0.0f;
        }
        return new RectF(f3, f, fWidth + f3, fHeight + f);
    }

    private double b(SVGLength sVGLength, double d, float f, float f3) {
        return v.a(sVGLength, d, 0.0d, (this.d && sVGLength.f4975b == SVGLength.UnitType.NUMBER) ? d : f, f3);
    }

    private static void c(ReadableArray readableArray, int i, float[] fArr, int[] iArr, float f) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            fArr[i2] = (float) readableArray.getDouble(i3);
            int i4 = readableArray.getInt(i3 + 1);
            iArr[i2] = (i4 & 16777215) | (Math.round((i4 >>> 24) * f) << 24);
        }
    }

    void d(BrushUnits brushUnits) {
        this.f4973e = brushUnits == BrushUnits.OBJECT_BOUNDING_BOX;
    }

    void e(ReadableArray readableArray) {
        this.c = readableArray;
    }

    void f(Matrix matrix) {
        this.f = matrix;
    }

    void g(t tVar) {
        this.h = tVar;
    }

    void h(Rect rect) {
        this.g = rect;
    }

    void i(Paint paint, RectF rectF, float f, float f3) {
        int[] iArr;
        float[] fArr;
        RectF rectFA = a(rectF);
        float fWidth = rectFA.width();
        float fHeight = rectFA.height();
        float f4 = rectFA.left;
        float f5 = rectFA.top;
        float textSize = paint.getTextSize();
        if (this.a == BrushType.PATTERN) {
            double d = fWidth;
            double dB = b(this.f4972b[0], d, f, textSize);
            double d3 = fHeight;
            double dB2 = b(this.f4972b[1], d3, f, textSize);
            double dB3 = b(this.f4972b[2], d, f, textSize);
            double dB4 = b(this.f4972b[3], d3, f, textSize);
            if (dB3 <= 1.0d || dB4 <= 1.0d) {
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) dB3, (int) dB4, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            RectF viewBox = this.h.getViewBox();
            if (viewBox != null && viewBox.width() > 0.0f && viewBox.height() > 0.0f) {
                RectF rectF2 = new RectF((float) dB, (float) dB2, (float) dB3, (float) dB4);
                t tVar = this.h;
                canvas.concat(f0.a(viewBox, rectF2, tVar.m, tVar.n));
            }
            if (this.f4973e) {
                canvas.scale(fWidth / f, fHeight / f);
            }
            this.h.draw(canvas, new Paint(), f3);
            Matrix matrix = new Matrix();
            Matrix matrix2 = this.f;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
            return;
        }
        int size = this.c.size();
        if (size == 0) {
            p1.b.d.d.a.F("ReactNative", "Gradient contains no stops");
            return;
        }
        int i = size / 2;
        int[] iArr2 = new int[i];
        float[] fArr2 = new float[i];
        c(this.c, i, fArr2, iArr2, f3);
        if (i == 1) {
            int[] iArr3 = {iArr2[0], iArr2[0]};
            float[] fArr3 = {fArr2[0], fArr2[0]};
            p1.b.d.d.a.F("ReactNative", "Gradient contains only one stop");
            iArr = iArr3;
            fArr = fArr3;
        } else {
            iArr = iArr2;
            fArr = fArr2;
        }
        BrushType brushType = this.a;
        if (brushType == BrushType.LINEAR_GRADIENT) {
            double d4 = fWidth;
            double dB5 = b(this.f4972b[0], d4, f, textSize);
            double d5 = f4;
            double d6 = fHeight;
            double d7 = f5;
            Shader linearGradient = new LinearGradient((float) (dB5 + d5), (float) (b(this.f4972b[1], d6, f, textSize) + d7), (float) (b(this.f4972b[2], d4, f, textSize) + d5), (float) (b(this.f4972b[3], d6, f, textSize) + d7), iArr, fArr, Shader.TileMode.CLAMP);
            if (this.f != null) {
                Matrix matrix3 = new Matrix();
                matrix3.preConcat(this.f);
                linearGradient.setLocalMatrix(matrix3);
            }
            paint.setShader(linearGradient);
            return;
        }
        if (brushType == BrushType.RADIAL_GRADIENT) {
            double d8 = fWidth;
            double dB6 = b(this.f4972b[2], d8, f, textSize);
            double d9 = fHeight;
            double dB7 = b(this.f4972b[3], d9, f, textSize) / dB6;
            Shader radialGradient = new RadialGradient((float) (b(this.f4972b[4], d8, f, textSize) + ((double) f4)), (float) (b(this.f4972b[5], d9 / dB7, f, textSize) + (((double) f5) / dB7)), (float) dB6, iArr, fArr, Shader.TileMode.CLAMP);
            Matrix matrix4 = new Matrix();
            matrix4.preScale(1.0f, (float) dB7);
            Matrix matrix5 = this.f;
            if (matrix5 != null) {
                matrix4.preConcat(matrix5);
            }
            radialGradient.setLocalMatrix(matrix4);
            paint.setShader(radialGradient);
        }
    }
}
