package com.google.android.material.d;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import com.google.android.material.R$attr;
import com.google.android.material.q.h;
import com.google.android.material.q.k;
import com.google.android.material.q.n;

/* JADX INFO: compiled from: MaterialCardView.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends androidx.cardview.a.a implements Checkable, n {
    private static final int[] k = {R.attr.state_checkable};
    private static final int[] l = {R.attr.state_checked};
    private static final int[] m = {R$attr.state_dragged};
    private final b f;
    private boolean g;
    private boolean h;
    private boolean i;
    private InterfaceC0232a j;

    /* JADX INFO: renamed from: com.google.android.material.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCardView.java */
    public interface InterfaceC0232a {
        void a(a aVar, boolean z);
    }

    private void d() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f.a();
        }
    }

    public boolean e() {
        b bVar = this.f;
        return bVar != null && bVar.o();
    }

    public boolean f() {
        return this.i;
    }

    @Override // androidx.cardview.a.a
    public ColorStateList getCardBackgroundColor() {
        return this.f.c();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f.d();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f.e();
    }

    @Override // androidx.cardview.a.a
    public int getContentPaddingBottom() {
        return this.f.m().bottom;
    }

    @Override // androidx.cardview.a.a
    public int getContentPaddingLeft() {
        return this.f.m().left;
    }

    @Override // androidx.cardview.a.a
    public int getContentPaddingRight() {
        return this.f.m().right;
    }

    @Override // androidx.cardview.a.a
    public int getContentPaddingTop() {
        return this.f.m().top;
    }

    public float getProgress() {
        return this.f.g();
    }

    @Override // androidx.cardview.a.a
    public float getRadius() {
        return this.f.f();
    }

    public ColorStateList getRippleColor() {
        return this.f.h();
    }

    public k getShapeAppearanceModel() {
        return this.f.i();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f.j();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f.k();
    }

    public int getStrokeWidth() {
        return this.f.l();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.f(this, this.f.b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (e()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, k);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        if (f()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, m);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(androidx.cardview.a.a.class.getName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(androidx.cardview.a.a.class.getName());
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.a.a, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f.p(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.g) {
            if (!this.f.n()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f.q(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.a.a
    public void setCardBackgroundColor(int i) {
        this.f.r(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.a.a
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.f.D();
    }

    public void setCheckable(boolean z) {
        this.f.s(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.h != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f.t(drawable);
    }

    public void setCheckedIconResource(int i) {
        this.f.t(androidx.appcompat.a.a.a.d(getContext(), i));
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f.u(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        this.f.B();
    }

    public void setDragged(boolean z) {
        if (this.i != z) {
            this.i = z;
            refreshDrawableState();
            d();
            invalidate();
        }
    }

    @Override // androidx.cardview.a.a
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f.E();
    }

    public void setOnCheckedChangeListener(InterfaceC0232a interfaceC0232a) {
        this.j = interfaceC0232a;
    }

    @Override // androidx.cardview.a.a
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.f.E();
        this.f.C();
    }

    public void setProgress(float f) {
        this.f.w(f);
    }

    @Override // androidx.cardview.a.a
    public void setRadius(float f) {
        super.setRadius(f);
        this.f.v(f);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f.x(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.f.x(androidx.appcompat.a.a.a.c(getContext(), i));
    }

    @Override // com.google.android.material.q.n
    public void setShapeAppearanceModel(k kVar) {
        this.f.y(kVar);
    }

    public void setStrokeColor(int i) {
        this.f.z(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(int i) {
        this.f.A(i);
    }

    @Override // androidx.cardview.a.a
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.f.E();
        this.f.C();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (e() && isEnabled()) {
            this.h = !this.h;
            refreshDrawableState();
            d();
            InterfaceC0232a interfaceC0232a = this.j;
            if (interfaceC0232a != null) {
                interfaceC0232a.a(this, this.h);
            }
        }
    }

    @Override // androidx.cardview.a.a
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f.r(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f.z(colorStateList);
    }
}
