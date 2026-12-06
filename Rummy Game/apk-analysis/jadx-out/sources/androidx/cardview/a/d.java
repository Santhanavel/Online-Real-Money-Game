package androidx.cardview.a;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: CardViewBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class d implements f {
    final RectF a = new RectF();

    /* JADX INFO: compiled from: CardViewBaseImpl.java */
    class a implements h.a {
        a() {
        }

        @Override // androidx.cardview.a.h.a
        public void a(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f3 = 2.0f * f;
            float fWidth = (rectF.width() - f3) - 1.0f;
            float fHeight = (rectF.height() - f3) - 1.0f;
            if (f >= 1.0f) {
                float f4 = f + 0.5f;
                float f5 = -f4;
                d.this.a.set(f5, f5, f4, f4);
                int iSave = canvas.save();
                canvas.translate(rectF.left + f4, rectF.top + f4);
                canvas.drawArc(d.this.a, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(d.this.a, 180.0f, 90.0f, true, paint);
                canvas.translate(fHeight, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(d.this.a, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(d.this.a, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(iSave);
                float f6 = (rectF.left + f4) - 1.0f;
                float f7 = rectF.top;
                canvas.drawRect(f6, f7, (rectF.right - f4) + 1.0f, f7 + f4, paint);
                float f8 = (rectF.left + f4) - 1.0f;
                float f9 = rectF.bottom;
                canvas.drawRect(f8, f9 - f4, (rectF.right - f4) + 1.0f, f9, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
        }
    }

    d() {
    }

    private h n(e eVar) {
        return (h) eVar.e();
    }

    @Override // androidx.cardview.a.f
    public void a(e eVar, float f) {
        n(eVar).p(f);
        o(eVar);
    }

    @Override // androidx.cardview.a.f
    public float b(e eVar) {
        return n(eVar).l();
    }

    @Override // androidx.cardview.a.f
    public float c(e eVar) {
        return n(eVar).g();
    }

    @Override // androidx.cardview.a.f
    public void d(e eVar) {
    }

    @Override // androidx.cardview.a.f
    public void e(e eVar, float f) {
        n(eVar).r(f);
    }

    @Override // androidx.cardview.a.f
    public float f(e eVar) {
        return n(eVar).i();
    }

    @Override // androidx.cardview.a.f
    public ColorStateList g(e eVar) {
        return n(eVar).f();
    }

    @Override // androidx.cardview.a.f
    public void h() {
        h.r = new a();
    }

    @Override // androidx.cardview.a.f
    public float i(e eVar) {
        return n(eVar).j();
    }

    @Override // androidx.cardview.a.f
    public float j(e eVar) {
        return n(eVar).k();
    }

    @Override // androidx.cardview.a.f
    public void k(e eVar) {
        n(eVar).m(eVar.c());
        o(eVar);
    }

    @Override // androidx.cardview.a.f
    public void l(e eVar, ColorStateList colorStateList) {
        n(eVar).o(colorStateList);
    }

    @Override // androidx.cardview.a.f
    public void m(e eVar, float f) {
        n(eVar).q(f);
        o(eVar);
    }

    public void o(e eVar) {
        Rect rect = new Rect();
        n(eVar).h(rect);
        eVar.b((int) Math.ceil(j(eVar)), (int) Math.ceil(i(eVar)));
        eVar.a(rect.left, rect.top, rect.right, rect.bottom);
    }
}
