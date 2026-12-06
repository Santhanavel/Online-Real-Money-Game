package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class y {
    private final TextView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v0 f1100b;
    private v0 c;
    private v0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v0 f1101e;
    private v0 f;
    private v0 g;
    private v0 h;
    private final a0 i;
    private int j = 0;
    private int k = -1;
    private Typeface l;
    private boolean m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends androidx.core.content.f.f.c {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1102b;
        final /* synthetic */ WeakReference c;

        a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.f1102b = i2;
            this.c = weakReference;
        }

        @Override // androidx.core.content.f.f.c
        public void d(int i) {
        }

        @Override // androidx.core.content.f.f.c
        public void e(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1102b & 2) != 0);
            }
            y.this.n(this.c, typeface);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class b implements Runnable {
        final /* synthetic */ TextView a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1103b;
        final /* synthetic */ int c;

        b(y yVar, TextView textView, Typeface typeface, int i) {
            this.a = textView;
            this.f1103b = typeface;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTypeface(this.f1103b, this.c);
        }
    }

    y(TextView textView) {
        this.a = textView;
        this.i = new a0(this.a);
    }

    private void B(int i, float f) {
        this.i.y(i, f);
    }

    private void C(Context context, x0 x0Var) {
        String strO;
        this.j = x0Var.k(R$styleable.TextAppearance_android_textStyle, this.j);
        if (Build.VERSION.SDK_INT >= 28) {
            int iK = x0Var.k(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.k = iK;
            if (iK != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        if (!x0Var.s(R$styleable.TextAppearance_android_fontFamily) && !x0Var.s(R$styleable.TextAppearance_fontFamily)) {
            if (x0Var.s(R$styleable.TextAppearance_android_typeface)) {
                this.m = false;
                int iK2 = x0Var.k(R$styleable.TextAppearance_android_typeface, 1);
                if (iK2 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i = x0Var.s(R$styleable.TextAppearance_fontFamily) ? R$styleable.TextAppearance_fontFamily : R$styleable.TextAppearance_android_fontFamily;
        int i2 = this.k;
        int i3 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = x0Var.j(i, this.j, new a(i2, i3, new WeakReference(this.a)));
                if (typefaceJ != null) {
                    if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
                        this.l = typefaceJ;
                    } else {
                        this.l = Typeface.create(Typeface.create(typefaceJ, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strO = x0Var.o(i)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(strO, this.j);
        } else {
            this.l = Typeface.create(Typeface.create(strO, 0), this.k, (this.j & 2) != 0);
        }
    }

    private void a(Drawable drawable, v0 v0Var) {
        if (drawable == null || v0Var == null) {
            return;
        }
        j.i(drawable, v0Var, this.a.getDrawableState());
    }

    private static v0 d(Context context, j jVar, int i) {
        ColorStateList colorStateListF = jVar.f(context, i);
        if (colorStateListF == null) {
            return null;
        }
        v0 v0Var = new v0();
        v0Var.d = true;
        v0Var.a = colorStateListF;
        return v0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (Build.VERSION.SDK_INT >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            TextView textView = this.a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Drawable[] compoundDrawablesRelative2 = this.a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
                TextView textView2 = this.a;
                Drawable drawable7 = compoundDrawablesRelative2[0];
                if (drawable2 == null) {
                    drawable2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable8 = compoundDrawablesRelative2[2];
                if (drawable4 == null) {
                    drawable4 = compoundDrawablesRelative2[3];
                }
                textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                return;
            }
        }
        Drawable[] compoundDrawables = this.a.getCompoundDrawables();
        TextView textView3 = this.a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        v0 v0Var = this.h;
        this.f1100b = v0Var;
        this.c = v0Var;
        this.d = v0Var;
        this.f1101e = v0Var;
        this.f = v0Var;
        this.g = v0Var;
    }

    void A(int i, float f) {
        if (androidx.core.widget.b.D || l()) {
            return;
        }
        B(i, f);
    }

    void b() {
        if (this.f1100b != null || this.c != null || this.d != null || this.f1101e != null) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1100b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.f1101e);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (this.f == null && this.g == null) {
                return;
            }
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f);
            a(compoundDrawablesRelative[2], this.g);
        }
    }

    void c() {
        this.i.b();
    }

    int e() {
        return this.i.j();
    }

    int f() {
        return this.i.k();
    }

    int g() {
        return this.i.l();
    }

    int[] h() {
        return this.i.m();
    }

    int i() {
        return this.i.n();
    }

    ColorStateList j() {
        v0 v0Var = this.h;
        if (v0Var != null) {
            return v0Var.a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        v0 v0Var = this.h;
        if (v0Var != null) {
            return v0Var.f1092b;
        }
        return null;
    }

    boolean l() {
        return this.i.s();
    }

    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListC;
        String strO;
        boolean zA;
        boolean z;
        ColorStateList colorStateListC2;
        String strO2;
        ColorStateList colorStateListC3;
        boolean z2;
        int i2;
        Context context = this.a.getContext();
        j jVarB = j.b();
        x0 x0VarV = x0.v(context, attributeSet, R$styleable.AppCompatTextHelper, i, 0);
        TextView textView = this.a;
        androidx.core.view.w.n0(textView, textView.getContext(), R$styleable.AppCompatTextHelper, attributeSet, x0VarV.r(), i, 0);
        int iN = x0VarV.n(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (x0VarV.s(R$styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f1100b = d(context, jVarB, x0VarV.n(R$styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (x0VarV.s(R$styleable.AppCompatTextHelper_android_drawableTop)) {
            this.c = d(context, jVarB, x0VarV.n(R$styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (x0VarV.s(R$styleable.AppCompatTextHelper_android_drawableRight)) {
            this.d = d(context, jVarB, x0VarV.n(R$styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (x0VarV.s(R$styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f1101e = d(context, jVarB, x0VarV.n(R$styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            if (x0VarV.s(R$styleable.AppCompatTextHelper_android_drawableStart)) {
                this.f = d(context, jVarB, x0VarV.n(R$styleable.AppCompatTextHelper_android_drawableStart, 0));
            }
            if (x0VarV.s(R$styleable.AppCompatTextHelper_android_drawableEnd)) {
                this.g = d(context, jVarB, x0VarV.n(R$styleable.AppCompatTextHelper_android_drawableEnd, 0));
            }
        }
        x0VarV.w();
        boolean z3 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            x0 x0VarT = x0.t(context, iN, R$styleable.TextAppearance);
            if (z3 || !x0VarT.s(R$styleable.TextAppearance_textAllCaps)) {
                zA = false;
                z = false;
            } else {
                zA = x0VarT.a(R$styleable.TextAppearance_textAllCaps, false);
                z = true;
            }
            C(context, x0VarT);
            if (Build.VERSION.SDK_INT < 23) {
                colorStateListC3 = x0VarT.s(R$styleable.TextAppearance_android_textColor) ? x0VarT.c(R$styleable.TextAppearance_android_textColor) : null;
                colorStateListC = x0VarT.s(R$styleable.TextAppearance_android_textColorHint) ? x0VarT.c(R$styleable.TextAppearance_android_textColorHint) : null;
                colorStateListC2 = x0VarT.s(R$styleable.TextAppearance_android_textColorLink) ? x0VarT.c(R$styleable.TextAppearance_android_textColorLink) : null;
            } else {
                colorStateListC = null;
                colorStateListC2 = null;
                colorStateListC3 = null;
            }
            strO2 = x0VarT.s(R$styleable.TextAppearance_textLocale) ? x0VarT.o(R$styleable.TextAppearance_textLocale) : null;
            strO = (Build.VERSION.SDK_INT < 26 || !x0VarT.s(R$styleable.TextAppearance_fontVariationSettings)) ? null : x0VarT.o(R$styleable.TextAppearance_fontVariationSettings);
            x0VarT.w();
        } else {
            colorStateListC = null;
            strO = null;
            zA = false;
            z = false;
            colorStateListC2 = null;
            strO2 = null;
            colorStateListC3 = null;
        }
        x0 x0VarV2 = x0.v(context, attributeSet, R$styleable.TextAppearance, i, 0);
        if (z3 || !x0VarV2.s(R$styleable.TextAppearance_textAllCaps)) {
            z2 = z;
        } else {
            zA = x0VarV2.a(R$styleable.TextAppearance_textAllCaps, false);
            z2 = true;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (x0VarV2.s(R$styleable.TextAppearance_android_textColor)) {
                colorStateListC3 = x0VarV2.c(R$styleable.TextAppearance_android_textColor);
            }
            if (x0VarV2.s(R$styleable.TextAppearance_android_textColorHint)) {
                colorStateListC = x0VarV2.c(R$styleable.TextAppearance_android_textColorHint);
            }
            if (x0VarV2.s(R$styleable.TextAppearance_android_textColorLink)) {
                colorStateListC2 = x0VarV2.c(R$styleable.TextAppearance_android_textColorLink);
            }
        }
        if (x0VarV2.s(R$styleable.TextAppearance_textLocale)) {
            strO2 = x0VarV2.o(R$styleable.TextAppearance_textLocale);
        }
        if (Build.VERSION.SDK_INT >= 26 && x0VarV2.s(R$styleable.TextAppearance_fontVariationSettings)) {
            strO = x0VarV2.o(R$styleable.TextAppearance_fontVariationSettings);
        }
        if (Build.VERSION.SDK_INT >= 28 && x0VarV2.s(R$styleable.TextAppearance_android_textSize) && x0VarV2.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, x0VarV2);
        x0VarV2.w();
        if (colorStateListC3 != null) {
            this.a.setTextColor(colorStateListC3);
        }
        if (colorStateListC != null) {
            this.a.setHintTextColor(colorStateListC);
        }
        if (colorStateListC2 != null) {
            this.a.setLinkTextColor(colorStateListC2);
        }
        if (!z3 && z2) {
            s(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.a.setTypeface(typeface, this.j);
            } else {
                this.a.setTypeface(typeface);
            }
        }
        if (strO != null) {
            this.a.setFontVariationSettings(strO);
        }
        if (strO2 != null) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 24) {
                this.a.setTextLocales(LocaleList.forLanguageTags(strO2));
            } else if (i3 >= 21) {
                this.a.setTextLocale(Locale.forLanguageTag(strO2.substring(0, strO2.indexOf(44))));
            }
        }
        this.i.t(attributeSet, i);
        if (androidx.core.widget.b.D && this.i.n() != 0) {
            int[] iArrM = this.i.m();
            if (iArrM.length > 0) {
                if (this.a.getAutoSizeStepGranularity() != -1.0f) {
                    this.a.setAutoSizeTextTypeUniformWithConfiguration(this.i.k(), this.i.j(), this.i.l(), 0);
                } else {
                    this.a.setAutoSizeTextTypeUniformWithPresetSizes(iArrM, 0);
                }
            }
        }
        x0 x0VarU = x0.u(context, attributeSet, R$styleable.AppCompatTextView);
        int iN2 = x0VarU.n(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableC = iN2 != -1 ? jVarB.c(context, iN2) : null;
        int iN3 = x0VarU.n(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableC2 = iN3 != -1 ? jVarB.c(context, iN3) : null;
        int iN4 = x0VarU.n(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableC3 = iN4 != -1 ? jVarB.c(context, iN4) : null;
        int iN5 = x0VarU.n(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableC4 = iN5 != -1 ? jVarB.c(context, iN5) : null;
        int iN6 = x0VarU.n(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableC5 = iN6 != -1 ? jVarB.c(context, iN6) : null;
        int iN7 = x0VarU.n(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? jVarB.c(context, iN7) : null);
        if (x0VarU.s(R$styleable.AppCompatTextView_drawableTint)) {
            androidx.core.widget.i.j(this.a, x0VarU.c(R$styleable.AppCompatTextView_drawableTint));
        }
        if (x0VarU.s(R$styleable.AppCompatTextView_drawableTintMode)) {
            i2 = -1;
            androidx.core.widget.i.k(this.a, e0.e(x0VarU.k(R$styleable.AppCompatTextView_drawableTintMode, -1), null));
        } else {
            i2 = -1;
        }
        int iF = x0VarU.f(R$styleable.AppCompatTextView_firstBaselineToTopHeight, i2);
        int iF2 = x0VarU.f(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, i2);
        int iF3 = x0VarU.f(R$styleable.AppCompatTextView_lineHeight, i2);
        x0VarU.w();
        if (iF != i2) {
            androidx.core.widget.i.m(this.a, iF);
        }
        if (iF2 != i2) {
            androidx.core.widget.i.n(this.a, iF2);
        }
        if (iF3 != i2) {
            androidx.core.widget.i.o(this.a, iF3);
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.m) {
            this.l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (androidx.core.view.w.T(textView)) {
                    textView.post(new b(this, textView, typeface, this.j));
                } else {
                    textView.setTypeface(typeface, this.j);
                }
            }
        }
    }

    void o(boolean z, int i, int i2, int i3, int i4) {
        if (androidx.core.widget.b.D) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i) {
        String strO;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        x0 x0VarT = x0.t(context, i, R$styleable.TextAppearance);
        if (x0VarT.s(R$styleable.TextAppearance_textAllCaps)) {
            s(x0VarT.a(R$styleable.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (x0VarT.s(R$styleable.TextAppearance_android_textColor) && (colorStateListC3 = x0VarT.c(R$styleable.TextAppearance_android_textColor)) != null) {
                this.a.setTextColor(colorStateListC3);
            }
            if (x0VarT.s(R$styleable.TextAppearance_android_textColorLink) && (colorStateListC2 = x0VarT.c(R$styleable.TextAppearance_android_textColorLink)) != null) {
                this.a.setLinkTextColor(colorStateListC2);
            }
            if (x0VarT.s(R$styleable.TextAppearance_android_textColorHint) && (colorStateListC = x0VarT.c(R$styleable.TextAppearance_android_textColorHint)) != null) {
                this.a.setHintTextColor(colorStateListC);
            }
        }
        if (x0VarT.s(R$styleable.TextAppearance_android_textSize) && x0VarT.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        C(context, x0VarT);
        if (Build.VERSION.SDK_INT >= 26 && x0VarT.s(R$styleable.TextAppearance_fontVariationSettings) && (strO = x0VarT.o(R$styleable.TextAppearance_fontVariationSettings)) != null) {
            this.a.setFontVariationSettings(strO);
        }
        x0VarT.w();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        androidx.core.view.k0.a.f(editorInfo, textView.getText());
    }

    void s(boolean z) {
        this.a.setAllCaps(z);
    }

    void t(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.i.u(i, i2, i3, i4);
    }

    void u(int[] iArr, int i) throws IllegalArgumentException {
        this.i.v(iArr, i);
    }

    void v(int i) {
        this.i.w(i);
    }

    void w(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new v0();
        }
        v0 v0Var = this.h;
        v0Var.a = colorStateList;
        v0Var.d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new v0();
        }
        v0 v0Var = this.h;
        v0Var.f1092b = mode;
        v0Var.c = mode != null;
        z();
    }
}
