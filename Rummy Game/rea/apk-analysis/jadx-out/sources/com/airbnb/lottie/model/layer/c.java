package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.l;
import com.airbnb.lottie.r.c.p;
import com.airbnb.lottie.u.h;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    private com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> A;
    private final Paint x;
    private final Rect y;
    private final Rect z;

    c(com.airbnb.lottie.g gVar, Layer layer) {
        super(gVar, layer);
        this.x = new com.airbnb.lottie.r.a(3);
        this.y = new Rect();
        this.z = new Rect();
    }

    private Bitmap J() {
        return this.n.r(this.o.k());
    }

    @Override // com.airbnb.lottie.model.layer.a, com.airbnb.lottie.r.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        Bitmap bitmapJ = J();
        if (bitmapJ != null) {
            rectF.set(0.0f, 0.0f, bitmapJ.getWidth() * h.e(), bitmapJ.getHeight() * h.e());
            this.m.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.airbnb.lottie.model.e
    public <T> void g(T t2, com.airbnb.lottie.v.c<T> cVar) {
        super.g(t2, cVar);
        if (t2 == l.C) {
            if (cVar == null) {
                this.A = null;
            } else {
                this.A = new p(cVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapJ = J();
        if (bitmapJ == null || bitmapJ.isRecycled()) {
            return;
        }
        float fE = h.e();
        this.x.setAlpha(i);
        com.airbnb.lottie.r.c.a<ColorFilter, ColorFilter> aVar = this.A;
        if (aVar != null) {
            this.x.setColorFilter(aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.y.set(0, 0, bitmapJ.getWidth(), bitmapJ.getHeight());
        this.z.set(0, 0, (int) (bitmapJ.getWidth() * fE), (int) (bitmapJ.getHeight() * fE));
        canvas.drawBitmap(bitmapJ, this.y, this.z, this.x);
        canvas.restore();
    }
}
