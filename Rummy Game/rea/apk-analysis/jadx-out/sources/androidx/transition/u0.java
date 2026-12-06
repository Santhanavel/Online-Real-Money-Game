package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 extends w {
    private static final String[] Z = {"android:visibility:visibility", "android:visibility:parent"};
    private int Y = 3;

    /* JADX INFO: compiled from: Visibility.java */
    class a extends x {
        final /* synthetic */ ViewGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1683b;
        final /* synthetic */ View c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.a = viewGroup;
            this.f1683b = view;
            this.c = view2;
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void b(w wVar) {
            i0.b(this.a).d(this.f1683b);
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            this.c.setTag(R$id.save_overlay_view, null);
            i0.b(this.a).d(this.f1683b);
            wVar.V(this);
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void e(w wVar) {
            if (this.f1683b.getParent() == null) {
                i0.b(this.a).c(this.f1683b);
            } else {
                u0.this.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class b extends AnimatorListenerAdapter implements w.f, androidx.transition.a.InterfaceC0078a {
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1684b;
        private final ViewGroup c;
        private final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1685e;
        boolean f = false;

        b(View view, int i, boolean z) {
            this.a = view;
            this.f1684b = i;
            this.c = (ViewGroup) view.getParent();
            this.d = z;
            g(true);
        }

        private void f() {
            if (!this.f) {
                n0.i(this.a, this.f1684b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z) {
            ViewGroup viewGroup;
            if (!this.d || this.f1685e == z || (viewGroup = this.c) == null) {
                return;
            }
            this.f1685e = z;
            i0.d(viewGroup, z);
        }

        @Override // androidx.transition.w.f
        public void a(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void b(w wVar) {
            g(false);
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            f();
            wVar.V(this);
        }

        @Override // androidx.transition.w.f
        public void d(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void e(w wVar) {
            g(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0078a
        public void onAnimationPause(Animator animator) {
            if (this.f) {
                return;
            }
            n0.i(this.a, this.f1684b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0078a
        public void onAnimationResume(Animator animator) {
            if (this.f) {
                return;
            }
            n0.i(this.a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class c {
        boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1686b;
        int c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f1687e;
        ViewGroup f;

        c() {
        }
    }

    private void l0(c0 c0Var) {
        c0Var.a.put("android:visibility:visibility", Integer.valueOf(c0Var.f1642b.getVisibility()));
        c0Var.a.put("android:visibility:parent", c0Var.f1642b.getParent());
        int[] iArr = new int[2];
        c0Var.f1642b.getLocationOnScreen(iArr);
        c0Var.a.put("android:visibility:screenLocation", iArr);
    }

    private c n0(c0 c0Var, c0 c0Var2) {
        c cVar = new c();
        cVar.a = false;
        cVar.f1686b = false;
        if (c0Var == null || !c0Var.a.containsKey("android:visibility:visibility")) {
            cVar.c = -1;
            cVar.f1687e = null;
        } else {
            cVar.c = ((Integer) c0Var.a.get("android:visibility:visibility")).intValue();
            cVar.f1687e = (ViewGroup) c0Var.a.get("android:visibility:parent");
        }
        if (c0Var2 == null || !c0Var2.a.containsKey("android:visibility:visibility")) {
            cVar.d = -1;
            cVar.f = null;
        } else {
            cVar.d = ((Integer) c0Var2.a.get("android:visibility:visibility")).intValue();
            cVar.f = (ViewGroup) c0Var2.a.get("android:visibility:parent");
        }
        if (c0Var == null || c0Var2 == null) {
            if (c0Var == null && cVar.d == 0) {
                cVar.f1686b = true;
                cVar.a = true;
            } else if (c0Var2 == null && cVar.c == 0) {
                cVar.f1686b = false;
                cVar.a = true;
            }
        } else {
            if (cVar.c == cVar.d && cVar.f1687e == cVar.f) {
                return cVar;
            }
            int i = cVar.c;
            int i2 = cVar.d;
            if (i != i2) {
                if (i == 0) {
                    cVar.f1686b = false;
                    cVar.a = true;
                } else if (i2 == 0) {
                    cVar.f1686b = true;
                    cVar.a = true;
                }
            } else if (cVar.f == null) {
                cVar.f1686b = false;
                cVar.a = true;
            } else if (cVar.f1687e == null) {
                cVar.f1686b = true;
                cVar.a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.w
    public String[] E() {
        return Z;
    }

    @Override // androidx.transition.w
    public boolean J(c0 c0Var, c0 c0Var2) {
        if (c0Var == null && c0Var2 == null) {
            return false;
        }
        if (c0Var != null && c0Var2 != null && c0Var2.a.containsKey("android:visibility:visibility") != c0Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarN0 = n0(c0Var, c0Var2);
        if (cVarN0.a) {
            return cVarN0.c == 0 || cVarN0.d == 0;
        }
        return false;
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
        c cVarN0 = n0(c0Var, c0Var2);
        if (!cVarN0.a) {
            return null;
        }
        if (cVarN0.f1687e == null && cVarN0.f == null) {
            return null;
        }
        return cVarN0.f1686b ? p0(viewGroup, c0Var, cVarN0.c, c0Var2, cVarN0.d) : r0(viewGroup, c0Var, cVarN0.c, c0Var2, cVarN0.d);
    }

    public abstract Animator o0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2);

    public Animator p0(ViewGroup viewGroup, c0 c0Var, int i, c0 c0Var2, int i2) {
        if ((this.Y & 1) != 1 || c0Var2 == null) {
            return null;
        }
        if (c0Var == null) {
            View view = (View) c0Var2.f1642b.getParent();
            if (n0(t(view, false), I(view, false)).a) {
                return null;
            }
        }
        return o0(viewGroup, c0Var2.f1642b, c0Var, c0Var2);
    }

    public abstract Animator q0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2);

    /* JADX WARN: Code duplicated, block: B:25:0x003b  */
    public Animator r0(ViewGroup viewGroup, c0 c0Var, int i, c0 c0Var2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.Y & 2) != 2 || c0Var == null) {
            return null;
        }
        View view3 = c0Var.f1642b;
        View viewA = c0Var2 != null ? c0Var2.f1642b : null;
        View view4 = (View) view3.getTag(R$id.save_overlay_view);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z = false;
                } else {
                    viewA = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewA) {
                view = viewA;
                z = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (n0(I(view5, true), t(view5, true)).a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.v) {
                            }
                        } else {
                            viewA = b0.a(viewGroup, view3, view5);
                        }
                    }
                    z2 = false;
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                z2 = false;
                View view7 = view;
                view4 = viewA;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            n0.i(view2, 0);
            Animator animatorQ0 = q0(viewGroup, view2, c0Var, c0Var2);
            if (animatorQ0 != null) {
                b bVar = new b(view2, i2, true);
                animatorQ0.addListener(bVar);
                androidx.transition.a.a(animatorQ0, bVar);
                a(bVar);
            } else {
                n0.i(view2, visibility);
            }
            return animatorQ0;
        }
        if (!z2) {
            int[] iArr = (int[]) c0Var.a.get("android:visibility:screenLocation");
            int i3 = iArr[0];
            int i4 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i3 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i4 - iArr2[1]) - view4.getTop());
            i0.b(viewGroup).c(view4);
        }
        Animator animatorQ1 = q0(viewGroup, view4, c0Var, c0Var2);
        if (!z2) {
            if (animatorQ1 == null) {
                i0.b(viewGroup).d(view4);
            } else {
                view3.setTag(R$id.save_overlay_view, view4);
                a(new a(viewGroup, view4, view3));
            }
        }
        return animatorQ1;
    }

    public void s0(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.Y = i;
    }
}
