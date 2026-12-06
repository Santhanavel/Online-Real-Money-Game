package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.w;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {
    androidx.customview.b.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f4104b;
    private boolean c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4105e;
    private float d = 0.0f;
    int f = 2;
    float g = 0.5f;
    float h = 0.0f;
    float i = 0.5f;
    private final androidx.customview.b.c.AbstractC0052c j = new a();

    class a extends androidx.customview.b.c.AbstractC0052c {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4106b = -1;

        a() {
        }

        private boolean n(View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.g);
            }
            boolean z = w.A(view) == 1;
            int i = SwipeDismissBehavior.this.f;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (f <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i != 1) {
                return false;
            }
            if (z) {
                if (f <= 0.0f) {
                    return false;
                }
            } else if (f >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public int a(View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = w.A(view) == 1;
            int i3 = SwipeDismissBehavior.this.f;
            if (i3 == 0) {
                if (z) {
                    width = this.a - view.getWidth();
                    width2 = this.a;
                } else {
                    width = this.a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.a - view.getWidth();
                width2 = view.getWidth() + this.a;
            } else if (z) {
                width = this.a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.a - view.getWidth();
                width2 = this.a;
            }
            return SwipeDismissBehavior.G(width, i, width2);
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public void i(View view, int i) {
            this.f4106b = i;
            this.a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public void j(int i) {
            b bVar = SwipeDismissBehavior.this.f4104b;
            if (bVar != null) {
                bVar.b(i);
            }
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public void k(View view, int i, int i2, int i3, int i4) {
            float width = this.a + (view.getWidth() * SwipeDismissBehavior.this.h);
            float width2 = this.a + (view.getWidth() * SwipeDismissBehavior.this.i);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.F(0.0f, 1.0f - SwipeDismissBehavior.I(width, width2, f), 1.0f));
            }
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public void l(View view, float f, float f3) {
            int i;
            boolean z;
            b bVar;
            this.f4106b = -1;
            int width = view.getWidth();
            if (n(view, f)) {
                int left = view.getLeft();
                int i2 = this.a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.a;
                z = false;
            }
            if (SwipeDismissBehavior.this.a.M(i, view.getTop())) {
                w.h0(view, new c(view, z));
            } else {
                if (!z || (bVar = SwipeDismissBehavior.this.f4104b) == null) {
                    return;
                }
                bVar.a(view);
            }
        }

        @Override // androidx.customview.b.c.AbstractC0052c
        public boolean m(View view, int i) {
            int i2 = this.f4106b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.E(view);
        }
    }

    public interface b {
        void a(View view);

        void b(int i);
    }

    private class c implements Runnable {
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4107b;

        c(View view, boolean z) {
            this.a = view;
            this.f4107b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            androidx.customview.b.c cVar = SwipeDismissBehavior.this.a;
            if (cVar != null && cVar.m(true)) {
                w.h0(this.a, this);
            } else {
                if (!this.f4107b || (bVar = SwipeDismissBehavior.this.f4104b) == null) {
                    return;
                }
                bVar.a(this.a);
            }
        }
    }

    static float F(float f, float f3, float f4) {
        return Math.min(Math.max(f, f3), f4);
    }

    static int G(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    private void H(ViewGroup viewGroup) {
        if (this.a == null) {
            this.a = this.f4105e ? androidx.customview.b.c.n(viewGroup, this.d, this.j) : androidx.customview.b.c.o(viewGroup, this.j);
        }
    }

    static float I(float f, float f3, float f4) {
        return (f4 - f) / (f3 - f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        androidx.customview.b.c cVar = this.a;
        if (cVar == null) {
            return false;
        }
        cVar.E(motionEvent);
        return true;
    }

    public boolean E(View view) {
        return true;
    }

    public void J(float f) {
        this.i = F(0.0f, f, 1.0f);
    }

    public void K(float f) {
        this.h = F(0.0f, f, 1.0f);
    }

    public void L(int i) {
        this.f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zV = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zV = coordinatorLayout.v(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = zV;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        if (!zV) {
            return false;
        }
        H(coordinatorLayout);
        return this.a.N(motionEvent);
    }
}
