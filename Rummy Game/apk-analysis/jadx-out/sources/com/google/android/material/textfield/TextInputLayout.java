package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.j;
import androidx.appcompat.widget.x0;
import androidx.appcompat.widget.z;
import androidx.core.view.w;
import androidx.core.widget.i;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.q.k;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout {
    private static final int G0 = R$style.Widget_Design_TextInputLayout;
    private int A;
    private boolean A0;
    private final Rect B;
    final com.google.android.material.internal.a B0;
    private final Rect C;
    private boolean C0;
    private ValueAnimator D0;
    private boolean E0;
    private boolean F0;
    private final RectF S;
    private Typeface T;
    private final CheckableImageButton U;
    private ColorStateList V;
    private boolean W;
    private final FrameLayout a;
    private PorterDuff.Mode a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f4256b;
    private boolean b0;
    EditText c;
    private Drawable c0;
    private CharSequence d;
    private View.OnLongClickListener d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.material.textfield.f f4257e;
    private final LinkedHashSet<f> e0;
    boolean f;
    private int f0;
    private int g;
    private final SparseArray<com.google.android.material.textfield.e> g0;
    private boolean h;
    private final CheckableImageButton h0;
    private TextView i;
    private final LinkedHashSet<g> i0;
    private int j;
    private ColorStateList j0;
    private int k;
    private boolean k0;
    private ColorStateList l;
    private PorterDuff.Mode l0;
    private ColorStateList m;
    private boolean m0;
    private boolean n;
    private Drawable n0;
    private CharSequence o;
    private Drawable o0;
    private boolean p;
    private final CheckableImageButton p0;
    private com.google.android.material.q.g q;
    private View.OnLongClickListener q0;
    private com.google.android.material.q.g r;
    private ColorStateList r0;
    private k s;
    private ColorStateList s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f4258t;
    private final int t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4259u;
    private final int u0;
    private final int v;
    private int v0;
    private int w;
    private int w0;
    private final int x;
    private final int x0;
    private final int y;
    private final int y0;
    private int z;
    private final int z0;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.c0(!textInputLayout.F0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f) {
                textInputLayout2.V(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.h0.performClick();
            TextInputLayout.this.h0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.c.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.B0.O(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends androidx.core.view.a {
        private final TextInputLayout a;

        public e(TextInputLayout textInputLayout) {
            this.a = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.i0.c cVar) {
            super.onInitializeAccessibilityNodeInfo(view, cVar);
            EditText editText = this.a.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.a.getHint();
            CharSequence error = this.a.getError();
            CharSequence counterOverflowDescription = this.a.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(error);
            boolean z4 = false;
            boolean z5 = z3 || !TextUtils.isEmpty(counterOverflowDescription);
            if (z) {
                cVar.A0(text);
            } else if (z2) {
                cVar.A0(hint);
            }
            if (z2) {
                cVar.l0(hint);
                if (!z && z2) {
                    z4 = true;
                }
                cVar.w0(z4);
            }
            if (z5) {
                if (!z3) {
                    error = counterOverflowDescription;
                }
                cVar.h0(error);
                cVar.f0(true);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    static class h extends androidx.customview.a.a {
        public static final Parcelable.Creator<h> CREATOR = new a();
        CharSequence c;
        boolean d;

        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i) {
                return new h[i];
            }
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.c) + "}";
        }

        @Override // androidx.customview.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.c, parcel, i);
            parcel.writeInt(this.d ? 1 : 0);
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.d = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    private void A(Canvas canvas) {
        if (this.n) {
            this.B0.i(canvas);
        }
    }

    private void B(boolean z) {
        ValueAnimator valueAnimator = this.D0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.D0.cancel();
        }
        if (z && this.C0) {
            e(0.0f);
        } else {
            this.B0.O(0.0f);
        }
        if (w() && ((com.google.android.material.textfield.c) this.q).g0()) {
            u();
        }
        this.A0 = true;
    }

    private boolean C() {
        return this.f0 != 0;
    }

    private boolean D() {
        return getStartIconDrawable() != null;
    }

    private boolean H() {
        return this.f4259u == 1 && (Build.VERSION.SDK_INT < 16 || this.c.getMinLines() <= 1);
    }

    private void J() {
        l();
        M();
        e0();
        if (this.f4259u != 0) {
            b0();
        }
    }

    private void K() {
        if (w()) {
            RectF rectF = this.S;
            this.B0.k(rectF);
            h(rectF);
            rectF.offset(-getPaddingLeft(), 0.0f);
            ((com.google.android.material.textfield.c) this.q).m0(rectF);
        }
    }

    private static void L(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                L((ViewGroup) childAt, z);
            }
        }
    }

    private void M() {
        if (R()) {
            w.s0(this.c, this.q);
        }
    }

    private static void N(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zP = w.P(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zP || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zP);
        checkableImageButton.setPressable(zP);
        checkableImageButton.setLongClickable(z);
        w.y0(checkableImageButton, z2 ? 1 : 2);
    }

    private static void O(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        N(checkableImageButton, onLongClickListener);
    }

    private static void P(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        N(checkableImageButton, onLongClickListener);
    }

    private boolean R() {
        EditText editText = this.c;
        return (editText == null || this.q == null || editText.getBackground() != null || this.f4259u == 0) ? false : true;
    }

    private void S(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            i();
            return;
        }
        Drawable drawableMutate = androidx.core.graphics.drawable.a.r(getEndIconDrawable()).mutate();
        androidx.core.graphics.drawable.a.n(drawableMutate, this.f4257e.n());
        this.h0.setImageDrawable(drawableMutate);
    }

    private void T(Rect rect) {
        com.google.android.material.q.g gVar = this.r;
        if (gVar != null) {
            int i = rect.bottom;
            gVar.setBounds(rect.left, i - this.y, rect.right, i);
        }
    }

    private void U() {
        if (this.i != null) {
            EditText editText = this.c;
            V(editText == null ? 0 : editText.getText().length());
        }
    }

    private static void W(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void X() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.i;
        if (textView != null) {
            Q(textView, this.h ? this.j : this.k);
            if (!this.h && (colorStateList2 = this.l) != null) {
                this.i.setTextColor(colorStateList2);
            }
            if (!this.h || (colorStateList = this.m) == null) {
                return;
            }
            this.i.setTextColor(colorStateList);
        }
    }

    private boolean Z() {
        int iMax;
        if (this.c == null || this.c.getMeasuredHeight() >= (iMax = Math.max(this.h0.getMeasuredHeight(), this.U.getMeasuredHeight()))) {
            return false;
        }
        this.c.setMinimumHeight(iMax);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    private boolean a0() {
        boolean z;
        if (this.c == null) {
            return false;
        }
        boolean z2 = true;
        if (D() && I() && this.U.getMeasuredWidth() > 0) {
            if (this.c0 == null) {
                this.c0 = new ColorDrawable();
                this.c0.setBounds(0, 0, (this.U.getMeasuredWidth() - this.c.getPaddingLeft()) + androidx.core.view.h.a((ViewGroup.MarginLayoutParams) this.U.getLayoutParams()), 1);
            }
            Drawable[] drawableArrA = i.a(this.c);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.c0;
            if (drawable != drawable2) {
                i.l(this.c, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.c0 != null) {
            Drawable[] drawableArrA2 = i.a(this.c);
            i.l(this.c, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.c0 = null;
            z = true;
        } else {
            z = false;
        }
        CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
        if (endIconToUpdateDummyDrawable != null && endIconToUpdateDummyDrawable.getMeasuredWidth() > 0) {
            if (this.n0 == null) {
                this.n0 = new ColorDrawable();
                this.n0.setBounds(0, 0, (endIconToUpdateDummyDrawable.getMeasuredWidth() - this.c.getPaddingRight()) + androidx.core.view.h.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()), 1);
            }
            Drawable[] drawableArrA3 = i.a(this.c);
            Drawable drawable3 = drawableArrA3[2];
            Drawable drawable4 = this.n0;
            if (drawable3 != drawable4) {
                this.o0 = drawableArrA3[2];
                i.l(this.c, drawableArrA3[0], drawableArrA3[1], drawable4, drawableArrA3[3]);
            } else {
                z2 = z;
            }
        } else {
            if (this.n0 == null) {
                return z;
            }
            Drawable[] drawableArrA4 = i.a(this.c);
            if (drawableArrA4[2] == this.n0) {
                i.l(this.c, drawableArrA4[0], drawableArrA4[1], this.o0, drawableArrA4[3]);
            } else {
                z2 = z;
            }
            this.n0 = null;
        }
        return z2;
    }

    private void b0() {
        if (this.f4259u != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            int iR = r();
            if (iR != layoutParams.topMargin) {
                layoutParams.topMargin = iR;
                this.a.requestLayout();
            }
        }
    }

    private void d0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.c;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.c;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean zK = this.f4257e.k();
        ColorStateList colorStateList2 = this.r0;
        if (colorStateList2 != null) {
            this.B0.E(colorStateList2);
            this.B0.K(this.r0);
        }
        if (!zIsEnabled) {
            this.B0.E(ColorStateList.valueOf(this.z0));
            this.B0.K(ColorStateList.valueOf(this.z0));
        } else if (zK) {
            this.B0.E(this.f4257e.o());
        } else if (this.h && (textView = this.i) != null) {
            this.B0.E(textView.getTextColors());
        } else if (z4 && (colorStateList = this.s0) != null) {
            this.B0.E(colorStateList);
        }
        if (z3 || (isEnabled() && (z4 || zK))) {
            if (z2 || this.A0) {
                v(z);
                return;
            }
            return;
        }
        if (z2 || !this.A0) {
            B(z);
        }
    }

    private void f() {
        com.google.android.material.q.g gVar = this.q;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.s);
        if (s()) {
            this.q.Z(this.w, this.z);
        }
        int iM = m();
        this.A = iM;
        this.q.U(ColorStateList.valueOf(iM));
        if (this.f0 == 3) {
            this.c.getBackground().invalidateSelf();
        }
        g();
        invalidate();
    }

    private void g() {
        if (this.r == null) {
            return;
        }
        if (t()) {
            this.r.U(ColorStateList.valueOf(this.z));
        }
        invalidate();
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = this.g0.get(this.f0);
        return eVar != null ? eVar : this.g0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.p0.getVisibility() == 0) {
            return this.p0;
        }
        if (C() && E()) {
            return this.h0;
        }
        return null;
    }

    private void h(RectF rectF) {
        float f3 = rectF.left;
        int i = this.f4258t;
        rectF.left = f3 - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    private void i() {
        j(this.h0, this.k0, this.j0, this.m0, this.l0);
    }

    private void j(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (z) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
            if (z2) {
                androidx.core.graphics.drawable.a.p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void k() {
        j(this.U, this.W, this.V, this.b0, this.a0);
    }

    private void l() {
        int i = this.f4259u;
        if (i == 0) {
            this.q = null;
            this.r = null;
            return;
        }
        if (i == 1) {
            this.q = new com.google.android.material.q.g(this.s);
            this.r = new com.google.android.material.q.g();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.f4259u + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.n || (this.q instanceof com.google.android.material.textfield.c)) {
                this.q = new com.google.android.material.q.g(this.s);
            } else {
                this.q = new com.google.android.material.textfield.c(this.s);
            }
            this.r = null;
        }
    }

    private int m() {
        return this.f4259u == 1 ? com.google.android.material.g.a.e(com.google.android.material.g.a.d(this, R$attr.colorSurface, 0), this.A) : this.A;
    }

    private Rect n(Rect rect) {
        EditText editText = this.c;
        if (editText == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.C;
        rect2.bottom = rect.bottom;
        int i = this.f4259u;
        if (i == 1) {
            rect2.left = rect.left + editText.getCompoundPaddingLeft();
            rect2.top = rect.top + this.v;
            rect2.right = rect.right - this.c.getCompoundPaddingRight();
            return rect2;
        }
        if (i != 2) {
            rect2.left = rect.left + editText.getCompoundPaddingLeft();
            rect2.top = getPaddingTop();
            rect2.right = rect.right - this.c.getCompoundPaddingRight();
            return rect2;
        }
        rect2.left = rect.left + editText.getPaddingLeft();
        rect2.top = rect.top - r();
        rect2.right = rect.right - this.c.getPaddingRight();
        return rect2;
    }

    private int o(Rect rect, Rect rect2, float f3) {
        return this.f4259u == 1 ? (int) (rect2.top + f3) : rect.bottom - this.c.getCompoundPaddingBottom();
    }

    private int p(Rect rect, float f3) {
        return H() ? (int) (rect.centerY() - (f3 / 2.0f)) : rect.top + this.c.getCompoundPaddingTop();
    }

    private Rect q(Rect rect) {
        if (this.c == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.C;
        float fQ = this.B0.q();
        rect2.left = rect.left + this.c.getCompoundPaddingLeft();
        rect2.top = p(rect, fQ);
        rect2.right = rect.right - this.c.getCompoundPaddingRight();
        rect2.bottom = o(rect, rect2, fQ);
        return rect2;
    }

    private int r() {
        float fM;
        if (!this.n) {
            return 0;
        }
        int i = this.f4259u;
        if (i == 0 || i == 1) {
            fM = this.B0.m();
        } else {
            if (i != 2) {
                return 0;
            }
            fM = this.B0.m() / 2.0f;
        }
        return (int) fM;
    }

    private boolean s() {
        return this.f4259u == 2 && t();
    }

    private void setEditText(EditText editText) {
        if (this.c != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.c = editText;
        J();
        setTextInputAccessibilityDelegate(new e(this));
        this.B0.U(this.c.getTypeface());
        this.B0.M(this.c.getTextSize());
        int gravity = this.c.getGravity();
        this.B0.F((gravity & (-113)) | 48);
        this.B0.L(gravity);
        this.c.addTextChangedListener(new a());
        if (this.r0 == null) {
            this.r0 = this.c.getHintTextColors();
        }
        if (this.n) {
            if (TextUtils.isEmpty(this.o)) {
                CharSequence hint = this.c.getHint();
                this.d = hint;
                setHint(hint);
                this.c.setHint((CharSequence) null);
            }
            this.p = true;
        }
        if (this.i != null) {
            V(this.c.getText().length());
        }
        Y();
        this.f4257e.e();
        this.U.bringToFront();
        this.f4256b.bringToFront();
        this.p0.bringToFront();
        x();
        d0(false, true);
    }

    private void setErrorIconVisible(boolean z) {
        this.p0.setVisibility(z ? 0 : 8);
        this.f4256b.setVisibility(z ? 8 : 0);
        if (C()) {
            return;
        }
        a0();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.o)) {
            return;
        }
        this.o = charSequence;
        this.B0.S(charSequence);
        if (this.A0) {
            return;
        }
        K();
    }

    private boolean t() {
        return this.w > -1 && this.z != 0;
    }

    private void u() {
        if (w()) {
            ((com.google.android.material.textfield.c) this.q).j0();
        }
    }

    private void v(boolean z) {
        ValueAnimator valueAnimator = this.D0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.D0.cancel();
        }
        if (z && this.C0) {
            e(1.0f);
        } else {
            this.B0.O(1.0f);
        }
        this.A0 = false;
        if (w()) {
            K();
        }
    }

    private boolean w() {
        return this.n && !TextUtils.isEmpty(this.o) && (this.q instanceof com.google.android.material.textfield.c);
    }

    private void x() {
        Iterator<f> it = this.e0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void y(int i) {
        Iterator<g> it = this.i0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i);
        }
    }

    private void z(Canvas canvas) {
        com.google.android.material.q.g gVar = this.r;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.w;
            this.r.draw(canvas);
        }
    }

    public boolean E() {
        return this.f4256b.getVisibility() == 0 && this.h0.getVisibility() == 0;
    }

    public boolean F() {
        return this.f4257e.w();
    }

    boolean G() {
        return this.p;
    }

    public boolean I() {
        return this.U.getVisibility() == 0;
    }

    void Q(TextView textView, int i) {
        boolean z = true;
        try {
            i.q(textView, i);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                z = false;
            }
        } catch (Exception unused) {
        }
        if (z) {
            i.q(textView, R$style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(androidx.core.content.b.d(getContext(), R$color.design_error));
        }
    }

    void V(int i) {
        boolean z = this.h;
        if (this.g == -1) {
            this.i.setText(String.valueOf(i));
            this.i.setContentDescription(null);
            this.h = false;
        } else {
            if (w.n(this.i) == 1) {
                w.r0(this.i, 0);
            }
            this.h = i > this.g;
            W(getContext(), this.i, i, this.g, this.h);
            if (z != this.h) {
                X();
                if (this.h) {
                    w.r0(this.i, 1);
                }
            }
            this.i.setText(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.g)));
        }
        if (this.c == null || z == this.h) {
            return;
        }
        c0(false);
        e0();
        Y();
    }

    void Y() {
        Drawable background;
        TextView textView;
        EditText editText = this.c;
        if (editText == null || this.f4259u != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (e0.a(background)) {
            background = background.mutate();
        }
        if (this.f4257e.k()) {
            background.setColorFilter(j.e(this.f4257e.n(), PorterDuff.Mode.SRC_IN));
        } else if (this.h && (textView = this.i) != null) {
            background.setColorFilter(j.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            androidx.core.graphics.drawable.a.c(background);
            this.c.refreshDrawableState();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.a.addView(view, layoutParams2);
        this.a.setLayoutParams(layoutParams);
        b0();
        setEditText((EditText) view);
    }

    public void c(f fVar) {
        this.e0.add(fVar);
        if (this.c != null) {
            fVar.a(this);
        }
    }

    void c0(boolean z) {
        d0(z, false);
    }

    public void d(g gVar) {
        this.i0.add(gVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.d == null || (editText = this.c) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.p;
        this.p = false;
        CharSequence hint = editText.getHint();
        this.c.setHint(this.d);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.c.setHint(hint);
            this.p = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.F0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.F0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        A(canvas);
        z(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.E0) {
            return;
        }
        this.E0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.B0;
        boolean zR = aVar != null ? aVar.R(drawableState) | false : false;
        c0(w.U(this) && isEnabled());
        Y();
        e0();
        if (zR) {
            invalidate();
        }
        this.E0 = false;
    }

    void e(float f3) {
        if (this.B0.r() == f3) {
            return;
        }
        if (this.D0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.D0 = valueAnimator;
            valueAnimator.setInterpolator(com.google.android.material.a.a.f4079b);
            this.D0.setDuration(167L);
            this.D0.addUpdateListener(new d());
        }
        this.D0.setFloatValues(this.B0.r(), f3);
        this.D0.start();
    }

    void e0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.q == null || this.f4259u == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.c) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.c) != null && editText.isHovered());
        if (!isEnabled()) {
            this.z = this.z0;
        } else if (this.f4257e.k()) {
            this.z = this.f4257e.n();
        } else if (this.h && (textView = this.i) != null) {
            this.z = textView.getCurrentTextColor();
        } else if (z2) {
            this.z = this.v0;
        } else if (z3) {
            this.z = this.u0;
        } else {
            this.z = this.t0;
        }
        S(this.f4257e.k() && getEndIconDelegate().c());
        if (getErrorIconDrawable() != null && this.f4257e.v() && this.f4257e.k()) {
            z = true;
        }
        setErrorIconVisible(z);
        if ((z3 || z2) && isEnabled()) {
            this.w = this.y;
        } else {
            this.w = this.x;
        }
        if (this.f4259u == 1) {
            if (!isEnabled()) {
                this.A = this.x0;
            } else if (z3) {
                this.A = this.y0;
            } else {
                this.A = this.w0;
            }
        }
        f();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.c;
        return editText != null ? editText.getBaseline() + getPaddingTop() + r() : super.getBaseline();
    }

    com.google.android.material.q.g getBoxBackground() {
        int i = this.f4259u;
        if (i == 1 || i == 2) {
            return this.q;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.A;
    }

    public int getBoxBackgroundMode() {
        return this.f4259u;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.q.r();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.q.s();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.q.F();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.q.E();
    }

    public int getBoxStrokeColor() {
        return this.v0;
    }

    public int getCounterMaxLength() {
        return this.g;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f && this.h && (textView = this.i) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.l;
    }

    public ColorStateList getCounterTextColor() {
        return this.l;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.r0;
    }

    public EditText getEditText() {
        return this.c;
    }

    public CharSequence getEndIconContentDescription() {
        return this.h0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.h0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f0;
    }

    CheckableImageButton getEndIconView() {
        return this.h0;
    }

    public CharSequence getError() {
        if (this.f4257e.v()) {
            return this.f4257e.m();
        }
        return null;
    }

    public int getErrorCurrentTextColors() {
        return this.f4257e.n();
    }

    public Drawable getErrorIconDrawable() {
        return this.p0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f4257e.n();
    }

    public CharSequence getHelperText() {
        if (this.f4257e.w()) {
            return this.f4257e.p();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f4257e.q();
    }

    public CharSequence getHint() {
        if (this.n) {
            return this.o;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.B0.m();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.B0.n();
    }

    public ColorStateList getHintTextColor() {
        return this.s0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.h0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.h0.getDrawable();
    }

    public CharSequence getStartIconContentDescription() {
        return this.U.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.U.getDrawable();
    }

    public Typeface getTypeface() {
        return this.T;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.c;
        if (editText != null) {
            Rect rect = this.B;
            com.google.android.material.internal.b.a(this, editText, rect);
            T(rect);
            if (this.n) {
                this.B0.C(n(rect));
                this.B0.J(q(rect));
                this.B0.z();
                if (!w() || this.A0) {
                    return;
                }
                K();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean Z = Z();
        boolean zA0 = a0();
        if (Z || zA0) {
            this.c.post(new c());
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        setError(hVar.c);
        if (hVar.d) {
            this.h0.post(new b());
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f4257e.k()) {
            hVar.c = getError();
        }
        hVar.d = C() && this.h0.isChecked();
        return hVar;
    }

    public void setBoxBackgroundColor(int i) {
        if (this.A != i) {
            this.A = i;
            this.w0 = i;
            f();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(androidx.core.content.b.d(getContext(), i));
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f4259u) {
            return;
        }
        this.f4259u = i;
        if (this.c != null) {
            J();
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            e0();
        }
    }

    public void setCounterEnabled(boolean z) {
        if (this.f != z) {
            if (z) {
                z zVar = new z(getContext());
                this.i = zVar;
                zVar.setId(R$id.textinput_counter);
                Typeface typeface = this.T;
                if (typeface != null) {
                    this.i.setTypeface(typeface);
                }
                this.i.setMaxLines(1);
                this.f4257e.d(this.i, 2);
                X();
                U();
            } else {
                this.f4257e.x(this.i, 2);
                this.i = null;
            }
            this.f = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.g != i) {
            if (i > 0) {
                this.g = i;
            } else {
                this.g = -1;
            }
            if (this.f) {
                U();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.j != i) {
            this.j = i;
            X();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            X();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.k != i) {
            this.k = i;
            X();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            X();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.r0 = colorStateList;
        this.s0 = colorStateList;
        if (this.c != null) {
            c0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        L(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.h0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.h0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? androidx.appcompat.a.a.a.d(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.f0;
        this.f0 = i;
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.f4259u)) {
            getEndIconDelegate().a();
            i();
            y(i2);
        } else {
            throw new IllegalStateException("The current box background mode " + this.f4259u + " is not supported by the end icon mode " + i);
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        O(this.h0, onClickListener, this.q0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.q0 = onLongClickListener;
        P(this.h0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.j0 != colorStateList) {
            this.j0 = colorStateList;
            this.k0 = true;
            i();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.l0 != mode) {
            this.l0 = mode;
            this.m0 = true;
            i();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (E() != z) {
            this.h0.setVisibility(z ? 0 : 4);
            a0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f4257e.v()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f4257e.r();
        } else {
            this.f4257e.J(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        this.f4257e.z(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? androidx.appcompat.a.a.a.d(getContext(), i) : null);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        Drawable drawable = this.p0.getDrawable();
        if (drawable != null) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
        }
        if (this.p0.getDrawable() != drawable) {
            this.p0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.p0.getDrawable();
        if (drawable != null) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            androidx.core.graphics.drawable.a.p(drawable, mode);
        }
        if (this.p0.getDrawable() != drawable) {
            this.p0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.f4257e.A(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f4257e.B(colorStateList);
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (F()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!F()) {
                setHelperTextEnabled(true);
            }
            this.f4257e.K(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f4257e.E(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f4257e.D(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.f4257e.C(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.n) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.C0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.n) {
            this.n = z;
            if (z) {
                CharSequence hint = this.c.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.o)) {
                        setHint(hint);
                    }
                    this.c.setHint((CharSequence) null);
                }
                this.p = true;
            } else {
                this.p = false;
                if (!TextUtils.isEmpty(this.o) && TextUtils.isEmpty(this.c.getHint())) {
                    this.c.setHint(this.o);
                }
                setHintInternal(null);
            }
            if (this.c != null) {
                b0();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.B0.D(i);
        this.s0 = this.B0.l();
        if (this.c != null) {
            c0(false);
            b0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.s0 != colorStateList) {
            if (this.r0 == null) {
                this.B0.E(colorStateList);
            }
            this.s0 = colorStateList;
            if (this.c != null) {
                c0(false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? androidx.appcompat.a.a.a.d(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.f0 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.j0 = colorStateList;
        this.k0 = true;
        i();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.l0 = mode;
        this.m0 = true;
        i();
    }

    public void setStartIconCheckable(boolean z) {
        this.U.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? androidx.appcompat.a.a.a.d(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        O(this.U, onClickListener, this.d0);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.d0 = onLongClickListener;
        P(this.U, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            this.W = true;
            k();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.a0 != mode) {
            this.a0 = mode;
            this.b0 = true;
            k();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (I() != z) {
            this.U.setVisibility(z ? 0 : 8);
            a0();
        }
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.c;
        if (editText != null) {
            w.p0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.T) {
            this.T = typeface;
            this.B0.U(typeface);
            this.f4257e.G(typeface);
            TextView textView = this.i;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(com.google.android.material.internal.g.f(context, attributeSet, i, G0), attributeSet, i);
        this.f4257e = new com.google.android.material.textfield.f(this);
        this.B = new Rect();
        this.C = new Rect();
        this.S = new RectF();
        this.e0 = new LinkedHashSet<>();
        this.f0 = 0;
        this.g0 = new SparseArray<>();
        this.i0 = new LinkedHashSet<>();
        this.B0 = new com.google.android.material.internal.a(this);
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f4256b = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 8388629));
        this.a.addView(this.f4256b);
        this.B0.T(com.google.android.material.a.a.a);
        this.B0.Q(com.google.android.material.a.a.a);
        this.B0.F(8388659);
        x0 x0VarL = com.google.android.material.internal.g.l(context2, attributeSet, R$styleable.TextInputLayout, i, G0, R$styleable.TextInputLayout_counterTextAppearance, R$styleable.TextInputLayout_counterOverflowTextAppearance, R$styleable.TextInputLayout_errorTextAppearance, R$styleable.TextInputLayout_helperTextTextAppearance, R$styleable.TextInputLayout_hintTextAppearance);
        this.n = x0VarL.a(R$styleable.TextInputLayout_hintEnabled, true);
        setHint(x0VarL.p(R$styleable.TextInputLayout_android_hint));
        this.C0 = x0VarL.a(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.s = k.e(context2, attributeSet, i, G0).m();
        this.f4258t = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.v = x0VarL.e(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.x = x0VarL.f(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.y = x0VarL.f(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.w = this.x;
        float fD = x0VarL.d(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fD2 = x0VarL.d(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fD3 = x0VarL.d(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fD4 = x0VarL.d(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        k.b bVarV = this.s.v();
        if (fD >= 0.0f) {
            bVarV.z(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.D(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.v(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.r(fD4);
        }
        this.s = bVarV.m();
        ColorStateList colorStateListB = com.google.android.material.n.c.b(context2, x0VarL, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.w0 = defaultColor;
            this.A = defaultColor;
            if (colorStateListB.isStateful()) {
                this.x0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.y0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered}, -1);
            } else {
                ColorStateList colorStateListC = androidx.appcompat.a.a.a.c(context2, R$color.mtrl_filled_background_color);
                this.x0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                this.y0 = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.A = 0;
            this.w0 = 0;
            this.x0 = 0;
            this.y0 = 0;
        }
        if (x0VarL.s(R$styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListC2 = x0VarL.c(R$styleable.TextInputLayout_android_textColorHint);
            this.s0 = colorStateListC2;
            this.r0 = colorStateListC2;
        }
        ColorStateList colorStateListB2 = com.google.android.material.n.c.b(context2, x0VarL, R$styleable.TextInputLayout_boxStrokeColor);
        if (colorStateListB2 == null || !colorStateListB2.isStateful()) {
            this.v0 = x0VarL.b(R$styleable.TextInputLayout_boxStrokeColor, 0);
            this.t0 = androidx.core.content.b.d(context2, R$color.mtrl_textinput_default_box_stroke_color);
            this.z0 = androidx.core.content.b.d(context2, R$color.mtrl_textinput_disabled_color);
            this.u0 = androidx.core.content.b.d(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        } else {
            this.t0 = colorStateListB2.getDefaultColor();
            this.z0 = colorStateListB2.getColorForState(new int[]{-16842910}, -1);
            this.u0 = colorStateListB2.getColorForState(new int[]{R.attr.state_hovered}, -1);
            this.v0 = colorStateListB2.getColorForState(new int[]{R.attr.state_focused}, -1);
        }
        if (x0VarL.n(R$styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(x0VarL.n(R$styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int iN = x0VarL.n(R$styleable.TextInputLayout_errorTextAppearance, 0);
        boolean zA = x0VarL.a(R$styleable.TextInputLayout_errorEnabled, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_end_icon, (ViewGroup) this.a, false);
        this.p0 = checkableImageButton;
        this.a.addView(checkableImageButton);
        this.p0.setVisibility(8);
        if (x0VarL.s(R$styleable.TextInputLayout_errorIconDrawable)) {
            setErrorIconDrawable(x0VarL.g(R$styleable.TextInputLayout_errorIconDrawable));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_errorIconTint)) {
            setErrorIconTintList(com.google.android.material.n.c.b(context2, x0VarL, R$styleable.TextInputLayout_errorIconTint));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_errorIconTintMode)) {
            setErrorIconTintMode(com.google.android.material.internal.h.c(x0VarL.k(R$styleable.TextInputLayout_errorIconTintMode, -1), null));
        }
        this.p0.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        w.y0(this.p0, 2);
        this.p0.setClickable(false);
        this.p0.setPressable(false);
        this.p0.setFocusable(false);
        int iN2 = x0VarL.n(R$styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean zA2 = x0VarL.a(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceP = x0VarL.p(R$styleable.TextInputLayout_helperText);
        boolean zA3 = x0VarL.a(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(x0VarL.k(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.k = x0VarL.n(R$styleable.TextInputLayout_counterTextAppearance, 0);
        this.j = x0VarL.n(R$styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this.a, false);
        this.U = checkableImageButton2;
        this.a.addView(checkableImageButton2);
        this.U.setVisibility(8);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (x0VarL.s(R$styleable.TextInputLayout_startIconDrawable)) {
            setStartIconDrawable(x0VarL.g(R$styleable.TextInputLayout_startIconDrawable));
            if (x0VarL.s(R$styleable.TextInputLayout_startIconContentDescription)) {
                setStartIconContentDescription(x0VarL.p(R$styleable.TextInputLayout_startIconContentDescription));
            }
            setStartIconCheckable(x0VarL.a(R$styleable.TextInputLayout_startIconCheckable, true));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_startIconTint)) {
            setStartIconTintList(com.google.android.material.n.c.b(context2, x0VarL, R$styleable.TextInputLayout_startIconTint));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_startIconTintMode)) {
            setStartIconTintMode(com.google.android.material.internal.h.c(x0VarL.k(R$styleable.TextInputLayout_startIconTintMode, -1), null));
        }
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceP);
        setHelperTextTextAppearance(iN2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.k);
        setCounterOverflowTextAppearance(this.j);
        if (x0VarL.s(R$styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(x0VarL.c(R$styleable.TextInputLayout_errorTextColor));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(x0VarL.c(R$styleable.TextInputLayout_helperTextTextColor));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(x0VarL.c(R$styleable.TextInputLayout_hintTextColor));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(x0VarL.c(R$styleable.TextInputLayout_counterTextColor));
        }
        if (x0VarL.s(R$styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(x0VarL.c(R$styleable.TextInputLayout_counterOverflowTextColor));
        }
        setCounterEnabled(zA3);
        setBoxBackgroundMode(x0VarL.k(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_end_icon, (ViewGroup) this.f4256b, false);
        this.h0 = checkableImageButton3;
        this.f4256b.addView(checkableImageButton3);
        this.h0.setVisibility(8);
        this.g0.append(-1, new com.google.android.material.textfield.b(this));
        this.g0.append(0, new com.google.android.material.textfield.g(this));
        this.g0.append(1, new com.google.android.material.textfield.h(this));
        this.g0.append(2, new com.google.android.material.textfield.a(this));
        this.g0.append(3, new com.google.android.material.textfield.d(this));
        if (x0VarL.s(R$styleable.TextInputLayout_endIconMode)) {
            setEndIconMode(x0VarL.k(R$styleable.TextInputLayout_endIconMode, 0));
            if (x0VarL.s(R$styleable.TextInputLayout_endIconDrawable)) {
                setEndIconDrawable(x0VarL.g(R$styleable.TextInputLayout_endIconDrawable));
            }
            if (x0VarL.s(R$styleable.TextInputLayout_endIconContentDescription)) {
                setEndIconContentDescription(x0VarL.p(R$styleable.TextInputLayout_endIconContentDescription));
            }
            setEndIconCheckable(x0VarL.a(R$styleable.TextInputLayout_endIconCheckable, true));
        } else if (x0VarL.s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            setEndIconMode(x0VarL.a(R$styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            setEndIconDrawable(x0VarL.g(R$styleable.TextInputLayout_passwordToggleDrawable));
            setEndIconContentDescription(x0VarL.p(R$styleable.TextInputLayout_passwordToggleContentDescription));
            if (x0VarL.s(R$styleable.TextInputLayout_passwordToggleTint)) {
                setEndIconTintList(com.google.android.material.n.c.b(context2, x0VarL, R$styleable.TextInputLayout_passwordToggleTint));
            }
            if (x0VarL.s(R$styleable.TextInputLayout_passwordToggleTintMode)) {
                setEndIconTintMode(com.google.android.material.internal.h.c(x0VarL.k(R$styleable.TextInputLayout_passwordToggleTintMode, -1), null));
            }
        }
        if (!x0VarL.s(R$styleable.TextInputLayout_passwordToggleEnabled)) {
            if (x0VarL.s(R$styleable.TextInputLayout_endIconTint)) {
                setEndIconTintList(com.google.android.material.n.c.b(context2, x0VarL, R$styleable.TextInputLayout_endIconTint));
            }
            if (x0VarL.s(R$styleable.TextInputLayout_endIconTintMode)) {
                setEndIconTintMode(com.google.android.material.internal.h.c(x0VarL.k(R$styleable.TextInputLayout_endIconTintMode, -1), null));
            }
        }
        x0VarL.w();
        w.y0(this, 2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.h0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.h0.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.p0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f4257e.v());
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.U.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.U.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            k();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.h0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.h0.setImageDrawable(drawable);
    }
}
