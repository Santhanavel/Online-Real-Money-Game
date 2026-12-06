package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes.dex */
class e {
    private final View a;
    private v0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v0 f1048e;
    private v0 f;
    private int c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f1047b = j.b();

    e(View view) {
        this.a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f == null) {
            this.f = new v0();
        }
        v0 v0Var = this.f;
        v0Var.a();
        ColorStateList colorStateListQ = androidx.core.view.w.q(this.a);
        if (colorStateListQ != null) {
            v0Var.d = true;
            v0Var.a = colorStateListQ;
        }
        PorterDuff.Mode modeR = androidx.core.view.w.r(this.a);
        if (modeR != null) {
            v0Var.c = true;
            v0Var.f1092b = modeR;
        }
        if (!v0Var.d && !v0Var.c) {
            return false;
        }
        j.i(drawable, v0Var, this.a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.d != null;
        }
        return i == 21;
    }

    void b() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            v0 v0Var = this.f1048e;
            if (v0Var != null) {
                j.i(background, v0Var, this.a.getDrawableState());
                return;
            }
            v0 v0Var2 = this.d;
            if (v0Var2 != null) {
                j.i(background, v0Var2, this.a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        v0 v0Var = this.f1048e;
        if (v0Var != null) {
            return v0Var.a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        v0 v0Var = this.f1048e;
        if (v0Var != null) {
            return v0Var.f1092b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i) {
        x0 x0VarV = x0.v(this.a.getContext(), attributeSet, R$styleable.ViewBackgroundHelper, i, 0);
        View view = this.a;
        androidx.core.view.w.n0(view, view.getContext(), R$styleable.ViewBackgroundHelper, attributeSet, x0VarV.r(), i, 0);
        try {
            if (x0VarV.s(R$styleable.ViewBackgroundHelper_android_background)) {
                this.c = x0VarV.n(R$styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListF = this.f1047b.f(this.a.getContext(), this.c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (x0VarV.s(R$styleable.ViewBackgroundHelper_backgroundTint)) {
                androidx.core.view.w.t0(this.a, x0VarV.c(R$styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (x0VarV.s(R$styleable.ViewBackgroundHelper_backgroundTintMode)) {
                androidx.core.view.w.u0(this.a, e0.e(x0VarV.k(R$styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            x0VarV.w();
        }
    }

    void f(Drawable drawable) {
        this.c = -1;
        h(null);
        b();
    }

    void g(int i) {
        this.c = i;
        j jVar = this.f1047b;
        h(jVar != null ? jVar.f(this.a.getContext(), i) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new v0();
            }
            v0 v0Var = this.d;
            v0Var.a = colorStateList;
            v0Var.d = true;
        } else {
            this.d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1048e == null) {
            this.f1048e = new v0();
        }
        v0 v0Var = this.f1048e;
        v0Var.a = colorStateList;
        v0Var.d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1048e == null) {
            this.f1048e = new v0();
        }
        v0 v0Var = this.f1048e;
        v0Var.f1092b = mode;
        v0Var.c = true;
        b();
    }
}
