package com.google.android.material.m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.r;
import androidx.core.widget.c;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.g;

/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends r {
    private static final int f = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;
    private static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4197e;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.d == null) {
            int iC = com.google.android.material.g.a.c(this, R$attr.colorControlActivated);
            int iC2 = com.google.android.material.g.a.c(this, R$attr.colorOnSurface);
            int iC3 = com.google.android.material.g.a.c(this, R$attr.colorSurface);
            int[] iArr = new int[g.length];
            iArr[0] = com.google.android.material.g.a.f(iC3, iC, 1.0f);
            iArr[1] = com.google.android.material.g.a.f(iC3, iC2, 0.54f);
            iArr[2] = com.google.android.material.g.a.f(iC3, iC2, 0.38f);
            iArr[3] = com.google.android.material.g.a.f(iC3, iC2, 0.38f);
            this.d = new ColorStateList(g, iArr);
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4197e && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f4197e = z;
        if (z) {
            c.c(this, getMaterialThemeColorsTintList());
        } else {
            c.c(this, null);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(g.f(context, attributeSet, i, f), attributeSet, i);
        TypedArray typedArrayK = g.k(getContext(), attributeSet, R$styleable.MaterialRadioButton, i, f, new int[0]);
        this.f4197e = typedArrayK.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayK.recycle();
    }
}
