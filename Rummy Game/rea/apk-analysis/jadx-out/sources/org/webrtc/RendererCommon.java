package org.webrtc;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class RendererCommon {
    private static float a = 0.5625f;

    public enum ScalingType {
        SCALE_ASPECT_FIT,
        SCALE_ASPECT_FILL,
        SCALE_ASPECT_BALANCED
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ScalingType.values().length];
            a = iArr;
            try {
                iArr[ScalingType.SCALE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ScalingType.SCALE_ASPECT_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ScalingType.SCALE_ASPECT_BALANCED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface b {
        void a(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7);

        void b(int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7);

        void c(int[] iArr, float[] fArr, int i, int i2, int i3, int i4, int i5, int i6);

        void release();
    }

    public interface c {
        void b();

        void c(int i, int i2, int i3);
    }

    public static class d {
        private float a = RendererCommon.d(ScalingType.SCALE_ASPECT_BALANCED);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f6831b = RendererCommon.d(ScalingType.SCALE_ASPECT_BALANCED);

        public Point a(int i, int i2, int i3, int i4) {
            int defaultSize = View.getDefaultSize(Integer.MAX_VALUE, i);
            int defaultSize2 = View.getDefaultSize(Integer.MAX_VALUE, i2);
            if (i3 == 0 || i4 == 0 || defaultSize == 0 || defaultSize2 == 0) {
                return new Point(defaultSize, defaultSize2);
            }
            float f = i3 / i4;
            Point pointE = RendererCommon.e(((f > 1.0f ? 1 : (f == 1.0f ? 0 : -1)) > 0) == (((float) defaultSize) / ((float) defaultSize2) > 1.0f) ? this.a : this.f6831b, f, defaultSize, defaultSize2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                pointE.x = defaultSize;
            }
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                pointE.y = defaultSize2;
            }
            return pointE;
        }

        public void b(ScalingType scalingType) {
            c(scalingType, scalingType);
        }

        public void c(ScalingType scalingType, ScalingType scalingType2) {
            this.a = RendererCommon.d(scalingType);
            this.f6831b = RendererCommon.d(scalingType2);
        }
    }

    public static float[] b(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return new float[]{fArr[0], fArr[3], 0.0f, fArr[6], fArr[1], fArr[4], 0.0f, fArr[7], 0.0f, 0.0f, 1.0f, 0.0f, fArr[2], fArr[5], 0.0f, fArr[8]};
    }

    public static Matrix c(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[4], fArr[12], fArr[1], fArr[5], fArr[13], fArr[3], fArr[7], fArr[15]};
        Matrix matrix = new Matrix();
        matrix.setValues(fArr2);
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float d(ScalingType scalingType) {
        int i = a.a[scalingType.ordinal()];
        if (i == 1) {
            return 1.0f;
        }
        if (i == 2) {
            return 0.0f;
        }
        if (i == 3) {
            return a;
        }
        throw new IllegalArgumentException();
    }

    public static Point e(float f, float f3, int i, int i2) {
        return (f == 0.0f || f3 == 0.0f) ? new Point(i, i2) : new Point(Math.min(i, Math.round((i2 / f) * f3)), Math.min(i2, Math.round((i / f) / f3)));
    }
}
