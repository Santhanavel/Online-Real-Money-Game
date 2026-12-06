package com.google.android.material.f.e;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.google.android.material.f.c;
import com.google.android.material.f.d;

/* JADX INFO: compiled from: CircularRevealCardView.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends com.google.android.material.d.a implements d {
    private final c n;

    @Override // com.google.android.material.f.d
    public void a() {
        this.n.a();
    }

    @Override // com.google.android.material.f.d
    public void b() {
        this.n.b();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        c cVar = this.n;
        if (cVar != null) {
            cVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.n.d();
    }

    @Override // com.google.android.material.f.d
    public int getCircularRevealScrimColor() {
        return this.n.e();
    }

    @Override // com.google.android.material.f.d
    public d.e getRevealInfo() {
        return this.n.f();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.n;
        return cVar != null ? cVar.g() : super.isOpaque();
    }

    @Override // com.google.android.material.f.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.n.h(drawable);
    }

    @Override // com.google.android.material.f.d
    public void setCircularRevealScrimColor(int i) {
        this.n.i(i);
    }

    @Override // com.google.android.material.f.d
    public void setRevealInfo(d.e eVar) {
        this.n.j(eVar);
    }
}
