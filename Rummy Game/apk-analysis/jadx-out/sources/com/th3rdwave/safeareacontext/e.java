package com.th3rdwave.safeareacontext;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

/* JADX INFO: compiled from: SafeAreaUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class e {
    static c a(ViewGroup viewGroup, View view) {
        if (view.getParent() == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        try {
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            return new c(rect.left, rect.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static a b(View view) {
        if (Build.VERSION.SDK_INT < 23) {
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            return new a(rect.top, view.getWidth() - rect.right, view.getHeight() - rect.bottom, rect.left);
        }
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        return new a(rootWindowInsets.getSystemWindowInsetTop(), rootWindowInsets.getSystemWindowInsetRight(), Math.min(rootWindowInsets.getSystemWindowInsetBottom(), rootWindowInsets.getStableInsetBottom()), rootWindowInsets.getSystemWindowInsetLeft());
    }

    static a c(View view) {
        View rootView;
        a aVarB;
        if (view.getHeight() == 0 || (aVarB = b((rootView = view.getRootView()))) == null) {
            return null;
        }
        float width = rootView.getWidth();
        float height = rootView.getHeight();
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        aVarB.a = Math.max(aVarB.a - rect.top, 0.0f);
        aVarB.d = Math.max(aVarB.d - rect.left, 0.0f);
        aVarB.c = Math.max(Math.min((rect.top + view.getHeight()) - height, 0.0f) + aVarB.c, 0.0f);
        aVarB.f5326b = Math.max(Math.min((rect.left + view.getWidth()) - width, 0.0f) + aVarB.f5326b, 0.0f);
        return aVarB;
    }
}
