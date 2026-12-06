package com.google.android.material.g;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.n.b;

/* JADX INFO: compiled from: MaterialColors.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static int a(Context context, int i, int i2) {
        TypedValue typedValueA = b.a(context, i);
        return typedValueA != null ? typedValueA.data : i2;
    }

    public static int b(Context context, int i, String str) {
        return b.c(context, i, str);
    }

    public static int c(View view, int i) {
        return b.d(view, i);
    }

    public static int d(View view, int i, int i2) {
        return a(view.getContext(), i, i2);
    }

    public static int e(int i, int i2) {
        return androidx.core.graphics.a.f(i2, i);
    }

    public static int f(int i, int i2, float f) {
        return e(i, androidx.core.graphics.a.i(i2, Math.round(Color.alpha(i2) * f)));
    }
}
