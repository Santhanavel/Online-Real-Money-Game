package com.google.android.material.f;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: CircularRevealHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static final int a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            a = 2;
        } else if (i >= 18) {
            a = 1;
        } else {
            a = 0;
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(Canvas canvas);

    public abstract Drawable d();

    public abstract int e();

    public abstract d.e f();

    public abstract boolean g();

    public abstract void h(Drawable drawable);

    public abstract void i(int i);

    public abstract void j(d.e eVar);
}
