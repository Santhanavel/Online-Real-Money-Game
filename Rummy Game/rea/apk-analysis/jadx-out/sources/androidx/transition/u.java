package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: SidePropagation.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f1682b = 3.0f;
    private int c = 80;

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    private int h(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.c;
        if (i9 == 8388611) {
            if (androidx.core.view.w.A(view) == 1) {
                i9 = 5;
            } else {
                i9 = 3;
            }
        } else if (i9 == 8388613) {
            if (androidx.core.view.w.A(view) == 1) {
                i9 = 3;
            } else {
                i9 = 5;
            }
        }
        if (i9 == 3) {
            return (i7 - i) + Math.abs(i4 - i2);
        }
        if (i9 == 5) {
            return (i - i5) + Math.abs(i4 - i2);
        }
        if (i9 == 48) {
            return (i8 - i2) + Math.abs(i3 - i);
        }
        if (i9 != 80) {
            return 0;
        }
        return (i2 - i6) + Math.abs(i3 - i);
    }

    private int i(ViewGroup viewGroup) {
        int i = this.c;
        return (i == 3 || i == 5 || i == 8388611 || i == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // androidx.transition.z
    public long c(ViewGroup viewGroup, w wVar, c0 c0Var, c0 c0Var2) {
        int i;
        int iCenterX;
        int iCenterY;
        c0 c0Var3 = c0Var;
        if (c0Var3 == null && c0Var2 == null) {
            return 0L;
        }
        Rect rectQ = wVar.q();
        if (c0Var2 == null || e(c0Var3) == 0) {
            i = -1;
        } else {
            c0Var3 = c0Var2;
            i = 1;
        }
        int iF = f(c0Var3);
        int iG = g(c0Var3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (rectQ != null) {
            iCenterX = rectQ.centerX();
            iCenterY = rectQ.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fH = h(viewGroup, iF, iG, iCenterX, iCenterY, iRound, iRound2, width, height) / i(viewGroup);
        long jP = wVar.p();
        if (jP < 0) {
            jP = 300;
        }
        return Math.round(((jP * ((long) i)) / this.f1682b) * fH);
    }

    public void j(int i) {
        this.c = i;
    }
}
