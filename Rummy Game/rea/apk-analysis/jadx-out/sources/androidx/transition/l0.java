package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: compiled from: ViewOverlayApi18.java */
/* JADX INFO: loaded from: classes.dex */
class l0 implements m0 {
    private final ViewOverlay a;

    l0(View view) {
        this.a = view.getOverlay();
    }

    @Override // androidx.transition.m0
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // androidx.transition.m0
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }
}
