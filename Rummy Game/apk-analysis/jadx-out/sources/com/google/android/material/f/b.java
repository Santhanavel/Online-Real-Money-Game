package com.google.android.material.f;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: CircularRevealFrameLayout.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends FrameLayout implements d {
    private final c a;

    @Override // com.google.android.material.f.d
    public void a() {
        this.a.a();
    }

    @Override // com.google.android.material.f.d
    public void b() {
        this.a.b();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.a.d();
    }

    @Override // com.google.android.material.f.d
    public int getCircularRevealScrimColor() {
        return this.a.e();
    }

    @Override // com.google.android.material.f.d
    public d.e getRevealInfo() {
        return this.a.f();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.a;
        return cVar != null ? cVar.g() : super.isOpaque();
    }

    @Override // com.google.android.material.f.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.a.h(drawable);
    }

    @Override // com.google.android.material.f.d
    public void setCircularRevealScrimColor(int i) {
        this.a.i(i);
    }

    @Override // com.google.android.material.f.d
    public void setRevealInfo(d.e eVar) {
        this.a.j(eVar);
    }
}
