package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class n {
    private final ImageView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v0 f1072b;
    private v0 c;
    private v0 d;

    public n(ImageView imageView) {
        this.a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.d == null) {
            this.d = new v0();
        }
        v0 v0Var = this.d;
        v0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.a);
        if (colorStateListA != null) {
            v0Var.d = true;
            v0Var.a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.a);
        if (modeB != null) {
            v0Var.c = true;
            v0Var.f1092b = modeB;
        }
        if (!v0Var.d && !v0Var.c) {
            return false;
        }
        j.i(drawable, v0Var, this.a.getDrawableState());
        return true;
    }

    private boolean j() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.f1072b != null;
        }
        return i == 21;
    }

    void b() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            e0.b(drawable);
        }
        if (drawable != null) {
            if (j() && a(drawable)) {
                return;
            }
            v0 v0Var = this.c;
            if (v0Var != null) {
                j.i(drawable, v0Var, this.a.getDrawableState());
                return;
            }
            v0 v0Var2 = this.f1072b;
            if (v0Var2 != null) {
                j.i(drawable, v0Var2, this.a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        v0 v0Var = this.c;
        if (v0Var != null) {
            return v0Var.a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        v0 v0Var = this.c;
        if (v0Var != null) {
            return v0Var.f1092b;
        }
        return null;
    }

    boolean e() {
        return Build.VERSION.SDK_INT < 21 || !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void f(AttributeSet attributeSet, int i) {
        int iN;
        x0 x0VarV = x0.v(this.a.getContext(), attributeSet, R$styleable.AppCompatImageView, i, 0);
        ImageView imageView = this.a;
        androidx.core.view.w.n0(imageView, imageView.getContext(), R$styleable.AppCompatImageView, attributeSet, x0VarV.r(), i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (iN = x0VarV.n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = androidx.appcompat.a.a.a.d(this.a.getContext(), iN)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                e0.b(drawable);
            }
            if (x0VarV.s(R$styleable.AppCompatImageView_tint)) {
                androidx.core.widget.e.c(this.a, x0VarV.c(R$styleable.AppCompatImageView_tint));
            }
            if (x0VarV.s(R$styleable.AppCompatImageView_tintMode)) {
                androidx.core.widget.e.d(this.a, e0.e(x0VarV.k(R$styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            x0VarV.w();
        }
    }

    public void g(int i) {
        if (i != 0) {
            Drawable drawableD = androidx.appcompat.a.a.a.d(this.a.getContext(), i);
            if (drawableD != null) {
                e0.b(drawableD);
            }
            this.a.setImageDrawable(drawableD);
        } else {
            this.a.setImageDrawable(null);
        }
        b();
    }

    void h(ColorStateList colorStateList) {
        if (this.c == null) {
            this.c = new v0();
        }
        v0 v0Var = this.c;
        v0Var.a = colorStateList;
        v0Var.d = true;
        b();
    }

    void i(PorterDuff.Mode mode) {
        if (this.c == null) {
            this.c = new v0();
        }
        v0 v0Var = this.c;
        v0Var.f1092b = mode;
        v0Var.c = true;
        b();
    }
}
