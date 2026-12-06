package com.facebook.react.uimanager.layoutanimation;

import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: compiled from: LayoutUpdateAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends a {
    h() {
    }

    @Override // com.facebook.react.uimanager.layoutanimation.a
    Animation b(View view, int i, int i2, int i3, int i4) {
        boolean z = (view.getX() == ((float) i) && view.getY() == ((float) i2)) ? false : true;
        boolean z2 = (view.getWidth() == i3 && view.getHeight() == i4) ? false : true;
        if (z || z2) {
            return new j(view, i, i2, i3, i4);
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.layoutanimation.a
    boolean e() {
        return this.d > 0;
    }
}
