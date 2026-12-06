package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
class i {
    private final CompoundButton a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1058b = null;
    private PorterDuff.Mode c = null;
    private boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1059e = false;
    private boolean f;

    i(CompoundButton compoundButton) {
        this.a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.a);
        if (drawableA != null) {
            if (this.d || this.f1059e) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawableA).mutate();
                if (this.d) {
                    androidx.core.graphics.drawable.a.o(drawableMutate, this.f1058b);
                }
                if (this.f1059e) {
                    androidx.core.graphics.drawable.a.p(drawableMutate, this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.a.getDrawableState());
                }
                this.a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i) {
        Drawable drawableA;
        return (Build.VERSION.SDK_INT >= 17 || (drawableA = androidx.core.widget.c.a(this.a)) == null) ? i : i + drawableA.getIntrinsicWidth();
    }

    ColorStateList c() {
        return this.f1058b;
    }

    PorterDuff.Mode d() {
        return this.c;
    }

    void e(AttributeSet attributeSet, int i) {
        boolean z;
        int iN;
        int iN2;
        x0 x0VarV = x0.v(this.a.getContext(), attributeSet, R$styleable.CompoundButton, i, 0);
        CompoundButton compoundButton = this.a;
        androidx.core.view.w.n0(compoundButton, compoundButton.getContext(), R$styleable.CompoundButton, attributeSet, x0VarV.r(), i, 0);
        try {
            if (!x0VarV.s(R$styleable.CompoundButton_buttonCompat) || (iN2 = x0VarV.n(R$styleable.CompoundButton_buttonCompat, 0)) == 0) {
                z = false;
            } else {
                try {
                    this.a.setButtonDrawable(androidx.appcompat.a.a.a.d(this.a.getContext(), iN2));
                    z = true;
                } catch (Resources.NotFoundException unused) {
                    z = false;
                }
            }
            if (!z && x0VarV.s(R$styleable.CompoundButton_android_button) && (iN = x0VarV.n(R$styleable.CompoundButton_android_button, 0)) != 0) {
                this.a.setButtonDrawable(androidx.appcompat.a.a.a.d(this.a.getContext(), iN));
            }
            if (x0VarV.s(R$styleable.CompoundButton_buttonTint)) {
                androidx.core.widget.c.c(this.a, x0VarV.c(R$styleable.CompoundButton_buttonTint));
            }
            if (x0VarV.s(R$styleable.CompoundButton_buttonTintMode)) {
                androidx.core.widget.c.d(this.a, e0.e(x0VarV.k(R$styleable.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            x0VarV.w();
        }
    }

    void f() {
        if (this.f) {
            this.f = false;
        } else {
            this.f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f1058b = colorStateList;
        this.d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.c = mode;
        this.f1059e = true;
        a();
    }
}
