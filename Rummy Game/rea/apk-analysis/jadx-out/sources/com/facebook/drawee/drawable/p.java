package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: ScalingUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: compiled from: ScalingUtils.java */
    public static abstract class a implements b {
        @Override // com.facebook.drawee.drawable.p.b
        public Matrix getTransform(Matrix matrix, Rect rect, int i, int i2, float f, float f3) {
            getTransformImpl(matrix, rect, i, i2, f, f3, rect.width() / i, rect.height() / i2);
            return matrix;
        }

        public abstract void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5);
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    public interface b {
        public static final b a = k.j;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f2758b;
        public static final b c;
        public static final b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f2759e;
        public static final b f;
        public static final b g;
        public static final b h;
        public static final b i;

        static {
            b bVar = j.j;
            b bVar2 = l.j;
            f2758b = i.j;
            c = g.j;
            d = h.j;
            f2759e = c.j;
            f = e.j;
            g = d.j;
            h = m.j;
            i = f.j;
        }

        Matrix getTransform(Matrix matrix, Rect rect, int i2, int i3, float f3, float f4);
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class c extends a {
        public static final b j = new c();

        private c() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            matrix.setTranslate((int) (rect.left + ((rect.width() - i) * 0.5f) + 0.5f), (int) (rect.top + ((rect.height() - i2) * 0.5f) + 0.5f));
        }

        public String toString() {
            return "center";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class d extends a {
        public static final b j = new d();

        private d() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fHeight;
            float fWidth;
            if (f5 > f4) {
                fWidth = rect.left + ((rect.width() - (i * f5)) * 0.5f);
                fHeight = rect.top;
                f4 = f5;
            } else {
                float f6 = rect.left;
                fHeight = ((rect.height() - (i2 * f4)) * 0.5f) + rect.top;
                fWidth = f6;
            }
            matrix.setScale(f4, f4);
            matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
        }

        public String toString() {
            return "center_crop";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class e extends a {
        public static final b j = new e();

        private e() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fMin = Math.min(Math.min(f4, f5), 1.0f);
            float fWidth = rect.left + ((rect.width() - (i * fMin)) * 0.5f);
            float fHeight = rect.top + ((rect.height() - (i2 * fMin)) * 0.5f);
            matrix.setScale(fMin, fMin);
            matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
        }

        public String toString() {
            return "center_inside";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class f extends a {
        public static final b j = new f();

        private f() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fMin = Math.min(f4, f5);
            float f6 = rect.left;
            float fHeight = rect.top + (rect.height() - (i2 * fMin));
            matrix.setScale(fMin, fMin);
            matrix.postTranslate((int) (f6 + 0.5f), (int) (fHeight + 0.5f));
        }

        public String toString() {
            return "fit_bottom_start";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class g extends a {
        public static final b j = new g();

        private g() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fMin = Math.min(f4, f5);
            float fWidth = rect.left + ((rect.width() - (i * fMin)) * 0.5f);
            float fHeight = rect.top + ((rect.height() - (i2 * fMin)) * 0.5f);
            matrix.setScale(fMin, fMin);
            matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
        }

        public String toString() {
            return "fit_center";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class h extends a {
        public static final b j = new h();

        private h() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fMin = Math.min(f4, f5);
            float fWidth = rect.left + (rect.width() - (i * fMin));
            float fHeight = rect.top + (rect.height() - (i2 * fMin));
            matrix.setScale(fMin, fMin);
            matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
        }

        public String toString() {
            return "fit_end";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class i extends a {
        public static final b j = new i();

        private i() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fMin = Math.min(f4, f5);
            float f6 = rect.left;
            float f7 = rect.top;
            matrix.setScale(fMin, fMin);
            matrix.postTranslate((int) (f6 + 0.5f), (int) (f7 + 0.5f));
        }

        public String toString() {
            return "fit_start";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class j extends a {
        public static final b j = new j();

        private j() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float f6 = rect.left;
            float fHeight = rect.top + ((rect.height() - (i2 * f4)) * 0.5f);
            matrix.setScale(f4, f4);
            matrix.postTranslate((int) (f6 + 0.5f), (int) (fHeight + 0.5f));
        }

        public String toString() {
            return "fit_x";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class k extends a {
        public static final b j = new k();

        private k() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float f6 = rect.left;
            float f7 = rect.top;
            matrix.setScale(f4, f5);
            matrix.postTranslate((int) (f6 + 0.5f), (int) (f7 + 0.5f));
        }

        public String toString() {
            return "fit_xy";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class l extends a {
        public static final b j = new l();

        private l() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fWidth = rect.left + ((rect.width() - (i * f5)) * 0.5f);
            float f6 = rect.top;
            matrix.setScale(f5, f5);
            matrix.postTranslate((int) (fWidth + 0.5f), (int) (f6 + 0.5f));
        }

        public String toString() {
            return "fit_y";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    private static class m extends a {
        public static final b j = new m();

        private m() {
        }

        @Override // com.facebook.drawee.drawable.p.a
        public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f3, float f4, float f5) {
            float fMax;
            float fMax2;
            if (f5 > f4) {
                float f6 = i * f5;
                fMax = rect.left + Math.max(Math.min((rect.width() * 0.5f) - (f * f6), 0.0f), rect.width() - f6);
                fMax2 = rect.top;
                f4 = f5;
            } else {
                fMax = rect.left;
                float f7 = i2 * f4;
                fMax2 = Math.max(Math.min((rect.height() * 0.5f) - (f3 * f7), 0.0f), rect.height() - f7) + rect.top;
            }
            matrix.setScale(f4, f4);
            matrix.postTranslate((int) (fMax + 0.5f), (int) (fMax2 + 0.5f));
        }

        public String toString() {
            return "focus_crop";
        }
    }

    /* JADX INFO: compiled from: ScalingUtils.java */
    public interface n {
        Object getState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o a(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof o) {
            return (o) drawable;
        }
        if (drawable instanceof com.facebook.drawee.drawable.c) {
            return a(((com.facebook.drawee.drawable.c) drawable).getDrawable());
        }
        if (drawable instanceof com.facebook.drawee.drawable.a) {
            com.facebook.drawee.drawable.a aVar = (com.facebook.drawee.drawable.a) drawable;
            int iD = aVar.d();
            for (int i2 = 0; i2 < iD; i2++) {
                o oVarA = a(aVar.b(i2));
                if (oVarA != null) {
                    return oVarA;
                }
            }
        }
        return null;
    }
}
