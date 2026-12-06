package com.google.android.material.j;

import android.content.Context;
import android.graphics.Color;
import com.google.android.material.R$attr;
import com.google.android.material.n.b;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4196b;
    private final int c;
    private final float d;

    public a(Context context) {
        this.a = b.b(context, R$attr.elevationOverlayEnabled, false);
        this.f4196b = com.google.android.material.g.a.a(context, R$attr.elevationOverlayColor, 0);
        this.c = com.google.android.material.g.a.a(context, R$attr.colorSurface, 0);
        this.d = context.getResources().getDisplayMetrics().density;
    }

    private boolean e(int i) {
        return androidx.core.graphics.a.i(i, 255) == this.c;
    }

    public float a(float f) {
        float f3 = this.d;
        if (f3 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f) {
        float fA = a(f);
        return androidx.core.graphics.a.i(com.google.android.material.g.a.f(androidx.core.graphics.a.i(i, 255), this.f4196b, fA), Color.alpha(i));
    }

    public int c(int i, float f) {
        return (this.a && e(i)) ? b(i, f) : i;
    }

    public boolean d() {
        return this.a;
    }
}
