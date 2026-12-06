package com.facebook.drawee.d;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: AspectRatioMeasure.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: com.facebook.drawee.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AspectRatioMeasure.java */
    public static class C0167a {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2734b;
    }

    private static boolean a(int i) {
        return i == 0 || i == -2;
    }

    public static void b(C0167a c0167a, float f, ViewGroup.LayoutParams layoutParams, int i, int i2) {
        if (f <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0167a.f2734b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0167a.a) - i) / f) + i2), c0167a.f2734b), 1073741824);
        } else if (a(layoutParams.width)) {
            c0167a.a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0167a.f2734b) - i2) * f) + i), c0167a.a), 1073741824);
        }
    }
}
