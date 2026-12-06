package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
public class t<E> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public t(boolean z) {
        this._cur = new u(8, z);
    }

    public final boolean a(E e2) {
        while (true) {
            u uVar = (u) this._cur;
            int iA = uVar.a(e2);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                a.compareAndSet(this, uVar, uVar.i());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            u uVar = (u) this._cur;
            if (uVar.d()) {
                return;
            } else {
                a.compareAndSet(this, uVar, uVar.i());
            }
        }
    }

    public final int c() {
        return ((u) this._cur).f();
    }

    public final E d() {
        while (true) {
            u uVar = (u) this._cur;
            E e2 = (E) uVar.j();
            if (e2 != u.h) {
                return e2;
            }
            a.compareAndSet(this, uVar, uVar.i());
        }
    }
}
