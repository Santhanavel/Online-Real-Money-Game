package com.swmansion.reanimated.f;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.c0;
import androidx.transition.u0;
import androidx.transition.w;
import androidx.transition.x;

/* JADX INFO: compiled from: Scale.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends u0 {

    /* JADX INFO: compiled from: Scale.java */
    class a extends x {
        final /* synthetic */ View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f5276b;
        final /* synthetic */ float c;

        a(View view, float f, float f3) {
            this.a = view;
            this.f5276b = f;
            this.c = f3;
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            this.a.setScaleX(this.f5276b);
            this.a.setScaleY(this.c);
            wVar.V(this);
        }
    }

    private Animator t0(View view, float f, float f3, c0 c0Var) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        float fFloatValue = scaleX * f;
        float f4 = scaleX * f3;
        float fFloatValue2 = f * scaleY;
        float f5 = f3 * scaleY;
        if (c0Var != null) {
            Float f6 = (Float) c0Var.a.get("scale:scaleX");
            Float f7 = (Float) c0Var.a.get("scale:scaleY");
            if (f6 != null && f6.floatValue() != scaleX) {
                fFloatValue = f6.floatValue();
            }
            if (f7 != null && f7.floatValue() != scaleY) {
                fFloatValue2 = f7.floatValue();
            }
        }
        view.setScaleX(fFloatValue);
        view.setScaleY(fFloatValue2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, fFloatValue, f4), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, fFloatValue2, f5));
        a(new a(view, scaleX, scaleY));
        return animatorSet;
    }

    @Override // androidx.transition.u0, androidx.transition.w
    public void i(c0 c0Var) {
        super.i(c0Var);
        c0Var.a.put("scale:scaleX", Float.valueOf(c0Var.f1642b.getScaleX()));
        c0Var.a.put("scale:scaleY", Float.valueOf(c0Var.f1642b.getScaleY()));
    }

    @Override // androidx.transition.u0
    public Animator o0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2) {
        return t0(view, 0.0f, 1.0f, c0Var);
    }

    @Override // androidx.transition.u0
    public Animator q0(ViewGroup viewGroup, View view, c0 c0Var, c0 c0Var2) {
        return t0(view, 1.0f, 0.0f, c0Var);
    }
}
