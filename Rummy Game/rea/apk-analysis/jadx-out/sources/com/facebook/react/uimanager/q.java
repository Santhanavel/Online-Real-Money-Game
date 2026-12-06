package com.facebook.react.uimanager;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: ReactClippingViewGroupHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class q {
    private static final Rect a = new Rect();

    public static void a(View view, Rect rect) {
        ViewParent parent = view.getParent();
        if (parent == null) {
            rect.setEmpty();
            return;
        }
        if (parent instanceof p) {
            p pVar = (p) parent;
            if (pVar.getRemoveClippedSubviews()) {
                pVar.getClippingRect(a);
                if (!a.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                    rect.setEmpty();
                    return;
                }
                a.offset(-view.getLeft(), -view.getTop());
                a.offset(view.getScrollX(), view.getScrollY());
                rect.set(a);
                return;
            }
        }
        view.getDrawingRect(rect);
    }
}
