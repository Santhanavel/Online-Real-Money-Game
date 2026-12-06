package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ViewGroupOverlayApi14.java */
/* JADX INFO: loaded from: classes.dex */
class f0 extends k0 implements h0 {
    f0(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    static f0 g(ViewGroup viewGroup) {
        return (f0) k0.e(viewGroup);
    }

    @Override // androidx.transition.h0
    public void c(View view) {
        this.a.b(view);
    }

    @Override // androidx.transition.h0
    public void d(View view) {
        this.a.g(view);
    }
}
