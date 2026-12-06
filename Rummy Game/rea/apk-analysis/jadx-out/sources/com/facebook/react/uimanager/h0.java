package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: compiled from: TouchTargetHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class h0 {
    private static final float[] a = new float[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PointF f3143b = new PointF();
    private static final float[] c = new float[2];
    private static final Matrix d = new Matrix();

    private static View a(View view) {
        while (view != null && view.getId() <= 0) {
            view = (View) view.getParent();
        }
        return view;
    }

    public static int b(float f, float f3, ViewGroup viewGroup, float[] fArr, int[] iArr) {
        View viewA;
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        fArr[0] = f;
        fArr[1] = f3;
        View viewD = d(fArr, viewGroup);
        if (viewD == null || (viewA = a(viewD)) == null) {
            return id;
        }
        if (iArr != null) {
            iArr[0] = viewA.getId();
        }
        return f(viewA, fArr[0], fArr[1]);
    }

    public static int c(float f, float f3, ViewGroup viewGroup) {
        return b(f, f3, viewGroup, a, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static View d(float[] fArr, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        a0 a0Var = viewGroup instanceof a0 ? (a0) viewGroup : null;
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = viewGroup.getChildAt(a0Var != null ? a0Var.getZIndexMappedChildIndex(i) : i);
            PointF pointF = f3143b;
            if (g(fArr[0], fArr[1], viewGroup, childAt, pointF)) {
                float f = fArr[0];
                float f3 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                View viewE = e(fArr, childAt);
                if (viewE != null) {
                    return viewE;
                }
                fArr[0] = f;
                fArr[1] = f3;
            }
        }
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static View e(float[] fArr, View view) {
        PointerEvents pointerEvents = view instanceof t ? ((t) view).getPointerEvents() : PointerEvents.AUTO;
        if (!view.isEnabled()) {
            if (pointerEvents == PointerEvents.AUTO) {
                pointerEvents = PointerEvents.BOX_NONE;
            } else if (pointerEvents == PointerEvents.BOX_ONLY) {
                pointerEvents = PointerEvents.NONE;
            }
        }
        if (pointerEvents == PointerEvents.NONE) {
            return null;
        }
        if (pointerEvents == PointerEvents.BOX_ONLY) {
            return view;
        }
        if (pointerEvents != PointerEvents.BOX_NONE) {
            if (pointerEvents == PointerEvents.AUTO) {
                return (!((view instanceof s) && ((s) view).interceptsTouchEvent(fArr[0], fArr[1])) && (view instanceof ViewGroup)) ? d(fArr, (ViewGroup) view) : view;
            }
            throw new JSApplicationIllegalArgumentException("Unknown pointer event type: " + pointerEvents.toString());
        }
        if (view instanceof ViewGroup) {
            View viewD = d(fArr, (ViewGroup) view);
            if (viewD != view) {
                return viewD;
            }
            if ((view instanceof r) && ((r) view).reactTagForTouch(fArr[0], fArr[1]) != view.getId()) {
                return view;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int f(View view, float f, float f3) {
        return view instanceof r ? ((r) view).reactTagForTouch(f, f3) : view.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean g(float f, float f3, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f3 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = c;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = d;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            scrollX = fArr[0];
            scrollY = fArr[1];
        }
        if (view instanceof com.facebook.react.z.c) {
            com.facebook.react.z.c cVar = (com.facebook.react.z.c) view;
            if (cVar.getHitSlopRect() != null) {
                Rect hitSlopRect = cVar.getHitSlopRect();
                if (scrollX < (-hitSlopRect.left) || scrollX >= (view.getRight() - view.getLeft()) + hitSlopRect.right || scrollY < (-hitSlopRect.top) || scrollY >= (view.getBottom() - view.getTop()) + hitSlopRect.bottom) {
                    return false;
                }
                pointF.set(scrollX, scrollY);
                return true;
            }
        }
        if (scrollX < 0.0f || scrollX >= view.getRight() - view.getLeft() || scrollY < 0.0f || scrollY >= view.getBottom() - view.getTop()) {
            return false;
        }
        pointF.set(scrollX, scrollY);
        return true;
    }
}
