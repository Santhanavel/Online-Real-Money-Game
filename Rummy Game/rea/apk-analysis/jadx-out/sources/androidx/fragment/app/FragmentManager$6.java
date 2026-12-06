package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
class FragmentManager$6 implements androidx.lifecycle.j {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f1327b;
    final /* synthetic */ Lifecycle c;
    final /* synthetic */ m d;

    @Override // androidx.lifecycle.j
    public void a(androidx.lifecycle.l lVar, Lifecycle.Event event) {
        Bundle bundle;
        if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) this.d.j.get(this.a)) != null) {
            this.f1327b.a(this.a, bundle);
            this.d.r(this.a);
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.c.c(this);
            this.d.k.remove(this.a);
        }
    }
}
