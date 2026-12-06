package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends w {
    private static final String[] b0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> c0 = new b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> d0 = new c(PointF.class, "topLeft");
    private static final Property<k, PointF> e0 = new C0079d(PointF.class, "bottomRight");
    private static final Property<View, PointF> f0 = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> g0 = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> h0 = new g(PointF.class, "position");
    private static s i0 = new s();
    private int[] Y = new int[2];
    private boolean Z = false;
    private boolean a0 = false;

    /* JADX INFO: compiled from: ChangeBounds.java */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f1643b;
        final /* synthetic */ View c;
        final /* synthetic */ float d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
            this.a = viewGroup;
            this.f1643b = bitmapDrawable;
            this.c = view;
            this.d = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n0.b(this.a).b(this.f1643b);
            n0.h(this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class b extends Property<Drawable, PointF> {
        private Rect a;

        b(Class cls, String str) {
            super(cls, str);
            this.a = new Rect();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.a);
            Rect rect = this.a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.a);
            this.a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.a);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class c extends Property<k, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    static class C0079d extends Property<k, PointF> {
        C0079d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            n0.g(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            n0.g(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            n0.g(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class h extends AnimatorListenerAdapter {
        final /* synthetic */ k a;
        private k mViewBounds;

        h(k kVar) {
            this.a = kVar;
            this.mViewBounds = this.a;
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class i extends AnimatorListenerAdapter {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1646b;
        final /* synthetic */ Rect c;
        final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f1647e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;

        i(View view, Rect rect, int i, int i2, int i3, int i4) {
            this.f1646b = view;
            this.c = rect;
            this.d = i;
            this.f1647e = i2;
            this.f = i3;
            this.g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            androidx.core.view.w.v0(this.f1646b, this.c);
            n0.g(this.f1646b, this.d, this.f1647e, this.f, this.g);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class j extends x {
        boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1648b;

        j(ViewGroup viewGroup) {
            this.f1648b = viewGroup;
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void b(w wVar) {
            i0.d(this.f1648b, false);
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            if (!this.a) {
                i0.d(this.f1648b, false);
            }
            wVar.V(this);
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void d(w wVar) {
            i0.d(this.f1648b, false);
            this.a = true;
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void e(w wVar) {
            i0.d(this.f1648b, true);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class k {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1649b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f1650e;
        private int f;
        private int g;

        k(View view) {
            this.f1650e = view;
        }

        private void b() {
            n0.g(this.f1650e, this.a, this.f1649b, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }

        void a(PointF pointF) {
            this.c = Math.round(pointF.x);
            this.d = Math.round(pointF.y);
            int i = this.g + 1;
            this.g = i;
            if (this.f == i) {
                b();
            }
        }

        void c(PointF pointF) {
            this.a = Math.round(pointF.x);
            this.f1649b = Math.round(pointF.y);
            int i = this.f + 1;
            this.f = i;
            if (i == this.g) {
                b();
            }
        }
    }

    private void l0(c0 c0Var) {
        View view = c0Var.f1642b;
        if (!androidx.core.view.w.U(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        c0Var.a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        c0Var.a.put("android:changeBounds:parent", c0Var.f1642b.getParent());
        if (this.a0) {
            c0Var.f1642b.getLocationInWindow(this.Y);
            c0Var.a.put("android:changeBounds:windowX", Integer.valueOf(this.Y[0]));
            c0Var.a.put("android:changeBounds:windowY", Integer.valueOf(this.Y[1]));
        }
        if (this.Z) {
            c0Var.a.put("android:changeBounds:clip", androidx.core.view.w.s(view));
        }
    }

    private boolean n0(View view, View view2) {
        if (!this.a0) {
            return true;
        }
        c0 c0VarT = t(view, true);
        if (c0VarT == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == c0VarT.f1642b) {
            return true;
        }
        return false;
    }

    @Override // androidx.transition.w
    public String[] E() {
        return b0;
    }

    @Override // androidx.transition.w
    public void f(c0 c0Var) {
        l0(c0Var);
    }

    @Override // androidx.transition.w
    public void i(c0 c0Var) {
        l0(c0Var);
    }

    @Override // androidx.transition.w
    public Animator m(ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        int i2;
        View view;
        int i3;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        if (c0Var == null || c0Var2 == null) {
            return null;
        }
        Map<String, Object> map = c0Var.a;
        Map<String, Object> map2 = c0Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = c0Var2.f1642b;
        if (!n0(viewGroup2, viewGroup3)) {
            int iIntValue = ((Integer) c0Var.a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) c0Var.a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) c0Var2.a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) c0Var2.a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.Y);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fC = n0.c(view2);
            n0.h(view2, 0.0f);
            n0.b(viewGroup).a(bitmapDrawable);
            p pVarV = v();
            int[] iArr = this.Y;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, r.a(c0, pVarV.a(iIntValue - iArr[0], iIntValue2 - iArr[1], iIntValue3 - iArr[0], iIntValue4 - iArr[1])));
            objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect2 = (Rect) c0Var.a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) c0Var2.a.get("android:changeBounds:bounds");
        int i4 = rect2.left;
        int i5 = rect3.left;
        int i6 = rect2.top;
        int i7 = rect3.top;
        int i8 = rect2.right;
        int i9 = rect3.right;
        int i10 = rect2.bottom;
        int i11 = rect3.bottom;
        int i12 = i8 - i4;
        int i13 = i10 - i6;
        int i14 = i9 - i5;
        int i15 = i11 - i7;
        Rect rect4 = (Rect) c0Var.a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) c0Var2.a.get("android:changeBounds:clip");
        if ((i12 == 0 || i13 == 0) && (i14 == 0 || i15 == 0)) {
            i2 = 0;
        } else {
            i2 = (i4 == i5 && i6 == i7) ? 0 : 1;
            if (i8 != i9 || i10 != i11) {
                i2++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        if (this.Z) {
            view = view2;
            n0.g(view, i4, i6, Math.max(i12, i14) + i4, Math.max(i13, i15) + i6);
            ObjectAnimator objectAnimatorA = (i4 == i5 && i6 == i7) ? null : o.a(view, h0, v().a(i4, i6, i5, i7));
            if (rect4 == null) {
                i3 = 0;
                rect = new Rect(0, 0, i12, i13);
            } else {
                i3 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i3, i3, i14, i15) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                androidx.core.view.w.v0(view, rect);
                s sVar = i0;
                Object[] objArr = new Object[2];
                objArr[i3] = rect;
                objArr[1] = rect6;
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", sVar, objArr);
                objectAnimatorOfObject.addListener(new i(view, rect5, i5, i7, i9, i11));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorC = b0.c(objectAnimatorA, objectAnimator);
        } else {
            view = view2;
            n0.g(view, i4, i6, i8, i10);
            if (i2 != 2) {
                animatorC = (i4 == i5 && i6 == i7) ? o.a(view, f0, v().a(i8, i10, i9, i11)) : o.a(view, g0, v().a(i4, i6, i5, i7));
            } else if (i12 == i14 && i13 == i15) {
                animatorC = o.a(view, h0, v().a(i4, i6, i5, i7));
            } else {
                k kVar = new k(view);
                ObjectAnimator objectAnimatorA2 = o.a(kVar, d0, v().a(i4, i6, i5, i7));
                ObjectAnimator objectAnimatorA3 = o.a(kVar, e0, v().a(i8, i10, i9, i11));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new h(kVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            i0.d(viewGroup4, true);
            a(new j(viewGroup4));
        }
        return animatorC;
    }
}
