package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: compiled from: ViewGroupOverlayApi18.java */
/* JADX INFO: loaded from: classes.dex */
class g0 implements h0 {
    private final ViewGroupOverlay a;

    g0(ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.m0
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // androidx.transition.m0
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // androidx.transition.h0
    public void c(View view) {
        this.a.add(view);
    }

    @Override // androidx.transition.h0
    public void d(View view) {
        this.a.remove(view);
    }
}
