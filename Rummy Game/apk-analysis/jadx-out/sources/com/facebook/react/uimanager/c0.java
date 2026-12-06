package com.facebook.react.uimanager;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: RootViewUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class c0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static b0 a(View view) {
        View view2 = view;
        while (!(view2 instanceof b0)) {
            Object parent = view2.getParent();
            if (parent == null) {
                return null;
            }
            com.facebook.infer.annotation.a.a(parent instanceof View);
            view2 = (View) parent;
        }
        return (b0) view2;
    }

    public static Point b(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }
}
