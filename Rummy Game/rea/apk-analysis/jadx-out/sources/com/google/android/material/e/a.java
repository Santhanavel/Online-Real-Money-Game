package com.google.android.material.e;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.g;
import androidx.core.widget.c;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: MaterialCheckBox.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends g {
    private static final int f = R$style.Widget_MaterialComponents_CompoundButton_CheckBox;
    private static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4158e;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkboxStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.d == null) {
            int[] iArr = new int[g.length];
            int iC = com.google.android.material.g.a.c(this, R$attr.colorControlActivated);
            int iC2 = com.google.android.material.g.a.c(this, R$attr.colorSurface);
            int iC3 = com.google.android.material.g.a.c(this, R$attr.colorOnSurface);
            iArr[0] = com.google.android.material.g.a.f(iC2, iC, 1.0f);
            iArr[1] = com.google.android.material.g.a.f(iC2, iC3, 0.54f);
            iArr[2] = com.google.android.material.g.a.f(iC2, iC3, 0.38f);
            iArr[3] = com.google.android.material.g.a.f(iC2, iC3, 0.38f);
            this.d = new ColorStateList(g, iArr);
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4158e && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f4158e = z;
        if (z) {
            c.c(this, getMaterialThemeColorsTintList());
        } else {
            c.c(this, null);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(com.google.android.material.internal.g.f(context, attributeSet, i, f), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayK = com.google.android.material.internal.g.k(context2, attributeSet, R$styleable.MaterialCheckBox, i, f, new int[0]);
        if (typedArrayK.hasValue(R$styleable.MaterialCheckBox_buttonTint)) {
            c.c(this, com.google.android.material.n.c.a(context2, typedArrayK, R$styleable.MaterialCheckBox_buttonTint));
        }
        this.f4158e = typedArrayK.getBoolean(R$styleable.MaterialCheckBox_useMaterialThemeColors, false);
        typedArrayK.recycle();
    }
}
