package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    private WeakReference<View> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Runnable f1261b = null;
    Runnable c = null;
    int d = -1;

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ c0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1262b;

        a(b0 b0Var, c0 c0Var, View view) {
            this.a = c0Var;
            this.f1262b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a.a(this.f1262b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.b(this.f1262b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.c(this.f1262b);
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ e0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1263b;

        b(b0 b0Var, e0 e0Var, View view) {
            this.a = e0Var;
            this.f1263b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.a.a(this.f1263b);
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    static class c implements c0 {
        b0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1264b;

        c(b0 b0Var) {
            this.a = b0Var;
        }

        @Override // androidx.core.view.c0
        public void a(View view) {
            Object tag = view.getTag(2113929216);
            c0 c0Var = tag instanceof c0 ? (c0) tag : null;
            if (c0Var != null) {
                c0Var.a(view);
            }
        }

        @Override // androidx.core.view.c0
        @SuppressLint({"WrongConstant"})
        public void b(View view) {
            int i = this.a.d;
            if (i > -1) {
                view.setLayerType(i, null);
                this.a.d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f1264b) {
                b0 b0Var = this.a;
                Runnable runnable = b0Var.c;
                if (runnable != null) {
                    b0Var.c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                c0 c0Var = tag instanceof c0 ? (c0) tag : null;
                if (c0Var != null) {
                    c0Var.b(view);
                }
                this.f1264b = true;
            }
        }

        @Override // androidx.core.view.c0
        public void c(View view) {
            this.f1264b = false;
            if (this.a.d > -1) {
                view.setLayerType(2, null);
            }
            b0 b0Var = this.a;
            Runnable runnable = b0Var.f1261b;
            if (runnable != null) {
                b0Var.f1261b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            c0 c0Var = tag instanceof c0 ? (c0) tag : null;
            if (c0Var != null) {
                c0Var.c(view);
            }
        }
    }

    b0(View view) {
        this.a = new WeakReference<>(view);
    }

    private void g(View view, c0 c0Var) {
        if (c0Var != null) {
            view.animate().setListener(new a(this, c0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public b0 a(float f) {
        View view = this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public void b() {
        View view = this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = this.a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public b0 d(long j) {
        View view = this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public b0 e(Interpolator interpolator) {
        View view = this.a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public b0 f(c0 c0Var) {
        View view = this.a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                g(view, c0Var);
            } else {
                view.setTag(2113929216, c0Var);
                g(view, new c(this));
            }
        }
        return this;
    }

    public b0 h(long j) {
        View view = this.a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public b0 i(e0 e0Var) {
        View view = this.a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(e0Var != null ? new b(this, e0Var, view) : null);
        }
        return this;
    }

    public void j() {
        View view = this.a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public b0 k(float f) {
        View view = this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}
