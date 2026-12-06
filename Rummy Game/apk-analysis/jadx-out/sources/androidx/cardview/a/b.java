package androidx.cardview.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: CardViewApi17Impl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends d {

    /* JADX INFO: compiled from: CardViewApi17Impl.java */
    class a implements h.a {
        a(b bVar) {
        }

        @Override // androidx.cardview.a.h.a
        public void a(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    b() {
    }

    @Override // androidx.cardview.a.d, androidx.cardview.a.f
    public void h() {
        h.r = new a(this);
    }
}
