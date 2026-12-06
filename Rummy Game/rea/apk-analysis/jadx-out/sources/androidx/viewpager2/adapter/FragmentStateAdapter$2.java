package androidx.viewpager2.adapter;

import androidx.core.view.w;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j;
import androidx.lifecycle.l;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$2 implements j {
    final /* synthetic */ b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f1743b;

    @Override // androidx.lifecycle.j
    public void a(l lVar, Lifecycle.Event event) {
        if (this.f1743b.B()) {
            return;
        }
        lVar.getLifecycle().c(this);
        if (w.T(this.a.M())) {
            this.f1743b.A(this.a);
        }
    }
}
