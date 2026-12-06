package com.facebook.drawee.drawable;

import android.annotation.SuppressLint;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableProperties.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private int a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2743b = false;
    private ColorFilter c = null;
    private int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2744e = -1;

    @SuppressLint({"Range"})
    public void a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i = this.a;
        if (i != -1) {
            drawable.setAlpha(i);
        }
        if (this.f2743b) {
            drawable.setColorFilter(this.c);
        }
        int i2 = this.d;
        if (i2 != -1) {
            drawable.setDither(i2 != 0);
        }
        int i3 = this.f2744e;
        if (i3 != -1) {
            drawable.setFilterBitmap(i3 != 0);
        }
    }

    public void b(int i) {
        this.a = i;
    }

    public void c(ColorFilter colorFilter) {
        this.c = colorFilter;
        this.f2743b = colorFilter != null;
    }

    public void d(boolean z) {
        this.d = z ? 1 : 0;
    }

    public void e(boolean z) {
        this.f2744e = z ? 1 : 0;
    }
}
