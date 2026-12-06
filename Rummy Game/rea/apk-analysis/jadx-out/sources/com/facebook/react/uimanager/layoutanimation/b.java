package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.facebook.react.uimanager.IllegalViewOperationException;

/* JADX INFO: compiled from: BaseLayoutAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class b extends com.facebook.react.uimanager.layoutanimation.a {

    /* JADX INFO: compiled from: BaseLayoutAnimation.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AnimatedPropertyType.values().length];
            a = iArr;
            try {
                iArr[AnimatedPropertyType.OPACITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AnimatedPropertyType.SCALE_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AnimatedPropertyType.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AnimatedPropertyType.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    b() {
    }

    @Override // com.facebook.react.uimanager.layoutanimation.a
    Animation b(View view, int i, int i2, int i3, int i4) {
        AnimatedPropertyType animatedPropertyType = this.c;
        if (animatedPropertyType == null) {
            throw new IllegalViewOperationException("Missing animated property from animation config");
        }
        int i5 = a.a[animatedPropertyType.ordinal()];
        if (i5 == 1) {
            return new i(view, g() ? view.getAlpha() : 0.0f, g() ? 0.0f : view.getAlpha());
        }
        if (i5 == 2) {
            float f = g() ? 1.0f : 0.0f;
            float f3 = g() ? 0.0f : 1.0f;
            return new ScaleAnimation(f, f3, f, f3, 1, 0.5f, 1, 0.5f);
        }
        if (i5 == 3) {
            return new ScaleAnimation(g() ? 1.0f : 0.0f, g() ? 0.0f : 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 0.0f);
        }
        if (i5 == 4) {
            return new ScaleAnimation(1.0f, 1.0f, g() ? 1.0f : 0.0f, g() ? 0.0f : 1.0f, 1, 0.0f, 1, 0.5f);
        }
        throw new IllegalViewOperationException("Missing animation for property : " + this.c);
    }

    @Override // com.facebook.react.uimanager.layoutanimation.a
    boolean e() {
        return this.d > 0 && this.c != null;
    }

    abstract boolean g();
}
