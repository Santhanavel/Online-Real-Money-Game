package androidx.viewpager2.a;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: compiled from: PageTransformerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends f.i {
    private final LinearLayoutManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.k f1730b;

    d(LinearLayoutManager linearLayoutManager) {
        this.a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.a.f.i
    public void a(int i) {
    }

    @Override // androidx.viewpager2.a.f.i
    public void b(int i, float f, int i2) {
        if (this.f1730b == null) {
            return;
        }
        float f3 = -f;
        for (int i3 = 0; i3 < this.a.J(); i3++) {
            View viewI = this.a.I(i3);
            if (viewI == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.a.J())));
            }
            this.f1730b.a(viewI, (this.a.h0(viewI) - i) + f3);
        }
    }

    @Override // androidx.viewpager2.a.f.i
    public void c(int i) {
    }

    f.k d() {
        return this.f1730b;
    }

    void e(f.k kVar) {
        this.f1730b = kVar;
    }
}
