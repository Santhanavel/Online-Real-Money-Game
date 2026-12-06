package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: GhostViewPort.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class l extends ViewGroup implements i {
    ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f1674b;
    final View c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Matrix f1675e;
    private final ViewTreeObserver.OnPreDrawListener f;

    /* JADX INFO: compiled from: GhostViewPort.java */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            androidx.core.view.w.g0(l.this);
            l lVar = l.this;
            ViewGroup viewGroup = lVar.a;
            if (viewGroup == null || (view = lVar.f1674b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            androidx.core.view.w.g0(l.this.a);
            l lVar2 = l.this;
            lVar2.a = null;
            lVar2.f1674b = null;
            return true;
        }
    }

    l(View view) {
        super(view.getContext());
        this.f = new a();
        this.c = view;
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    static l b(View view, ViewGroup viewGroup, Matrix matrix) {
        j jVar;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        j jVarB = j.b(viewGroup);
        l lVarE = e(view);
        int i = 0;
        if (lVarE != null && (jVar = (j) lVarE.getParent()) != jVarB) {
            i = lVarE.d;
            jVar.removeView(lVarE);
            lVarE = null;
        }
        if (lVarE == null) {
            if (matrix == null) {
                matrix = new Matrix();
                c(view, viewGroup, matrix);
            }
            lVarE = new l(view);
            lVarE.h(matrix);
            if (jVarB == null) {
                jVarB = new j(viewGroup);
            } else {
                jVarB.g();
            }
            d(viewGroup, jVarB);
            d(viewGroup, lVarE);
            jVarB.a(lVarE);
            lVarE.d = i;
        } else if (matrix != null) {
            lVarE.h(matrix);
        }
        lVarE.d++;
        return lVarE;
    }

    static void c(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        n0.j(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        n0.k(viewGroup, matrix);
    }

    static void d(View view, View view2) {
        n0.g(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    static l e(View view) {
        return (l) view.getTag(R$id.ghost_view);
    }

    static void f(View view) {
        l lVarE = e(view);
        if (lVarE != null) {
            int i = lVarE.d - 1;
            lVarE.d = i;
            if (i <= 0) {
                ((j) lVarE.getParent()).removeView(lVarE);
            }
        }
    }

    static void g(View view, l lVar) {
        view.setTag(R$id.ghost_view, lVar);
    }

    @Override // androidx.transition.i
    public void a(ViewGroup viewGroup, View view) {
        this.a = viewGroup;
        this.f1674b = view;
    }

    void h(Matrix matrix) {
        this.f1675e = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(this.c, this);
        this.c.getViewTreeObserver().addOnPreDrawListener(this.f);
        n0.i(this.c, 4);
        if (this.c.getParent() != null) {
            ((View) this.c.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.c.getViewTreeObserver().removeOnPreDrawListener(this.f);
        n0.i(this.c, 0);
        g(this.c, null);
        if (this.c.getParent() != null) {
            ((View) this.c.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        c.a(canvas, true);
        canvas.setMatrix(this.f1675e);
        n0.i(this.c, 0);
        this.c.invalidate();
        n0.i(this.c, 4);
        drawChild(canvas, this.c, getDrawingTime());
        c.a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, androidx.transition.i
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (e(this.c) == this) {
            n0.i(this.c, i == 0 ? 4 : 0);
        }
    }
}
