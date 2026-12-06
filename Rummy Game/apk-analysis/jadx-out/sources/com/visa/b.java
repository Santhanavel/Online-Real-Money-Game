package com.visa;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
class b {
    static int a(Context context, int i) {
        int color = context.getResources().getColor(android.R.color.white);
        double dB = androidx.core.graphics.a.b(color, i);
        int color2 = context.getResources().getColor(R.color.dark_blue);
        return dB > androidx.core.graphics.a.b(color2, i) ? color : color2;
    }

    static boolean b(Context context, int i) {
        return androidx.core.graphics.a.b(context.getResources().getColor(android.R.color.white), i) > 3.0d || androidx.core.graphics.a.b(context.getResources().getColor(R.color.dark_blue), i) > 3.0d;
    }
}
