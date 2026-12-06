package androidx.viewpager2.a;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CompositeOnPageChangeCallback.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends f.i {
    private final List<f.i> a;

    b(int i) {
        this.a = new ArrayList(i);
    }

    private void e(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    @Override // androidx.viewpager2.a.f.i
    public void a(int i) {
        try {
            Iterator<f.i> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().a(i);
            }
        } catch (ConcurrentModificationException e2) {
            e(e2);
            throw null;
        }
    }

    @Override // androidx.viewpager2.a.f.i
    public void b(int i, float f, int i2) {
        try {
            Iterator<f.i> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b(i, f, i2);
            }
        } catch (ConcurrentModificationException e2) {
            e(e2);
            throw null;
        }
    }

    @Override // androidx.viewpager2.a.f.i
    public void c(int i) {
        try {
            Iterator<f.i> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().c(i);
            }
        } catch (ConcurrentModificationException e2) {
            e(e2);
            throw null;
        }
    }

    void d(f.i iVar) {
        this.a.add(iVar);
    }
}
