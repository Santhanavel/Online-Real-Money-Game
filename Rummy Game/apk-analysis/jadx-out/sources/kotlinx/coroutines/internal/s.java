package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
public class s {
    static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f6016b = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_prev");
    private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static abstract class a extends kotlinx.coroutines.internal.b {
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static abstract class b extends kotlinx.coroutines.internal.d<s> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s f6017b;
        public s c;

        public b(s sVar) {
            this.f6017b = sVar;
        }

        @Override // kotlinx.coroutines.internal.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(s sVar, Object obj) {
            boolean z = obj == null;
            s sVar2 = z ? this.f6017b : this.c;
            if (sVar2 != null && s.a.compareAndSet(sVar, this, sVar2) && z) {
                s sVar3 = this.f6017b;
                s sVar4 = this.c;
                kotlin.u.d.l.c(sVar4);
                sVar3.q(sVar4);
            }
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    public static final class c extends a0 {
        public final a a;

        public final void d() {
            throw null;
        }
    }

    private final b0 A() {
        b0 b0Var = (b0) this._removedRef;
        if (b0Var != null) {
            return b0Var;
        }
        b0 b0Var2 = new b0(this);
        c.lazySet(this, b0Var2);
        return b0Var2;
    }

    private final s o(a0 a0Var) {
        Object obj;
        while (true) {
            s sVar = (s) this._prev;
            s sVar2 = sVar;
            while (true) {
                s sVar3 = null;
                while (true) {
                    obj = sVar2._next;
                    if (obj == this) {
                        if (sVar != sVar2 && !f6016b.compareAndSet(this, sVar, sVar2)) {
                            break;
                        }
                        return sVar2;
                    }
                    if (w()) {
                        return null;
                    }
                    if (obj == a0Var) {
                        return sVar2;
                    }
                    if (obj instanceof a0) {
                        if (a0Var != null && a0Var.b((a0) obj)) {
                            return null;
                        }
                        ((a0) obj).c(sVar2);
                        break;
                    }
                    if (!(obj instanceof b0)) {
                        sVar3 = sVar2;
                        sVar2 = (s) obj;
                    } else {
                        if (sVar3 != null) {
                            break;
                        }
                        sVar2 = (s) sVar2._prev;
                    }
                }
                if (!a.compareAndSet(sVar3, sVar2, ((b0) obj).a)) {
                    break;
                }
                sVar2 = sVar3;
            }
        }
    }

    private final s p(s sVar) {
        while (sVar.w()) {
            sVar = (s) sVar._prev;
        }
        return sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(s sVar) {
        s sVar2;
        do {
            sVar2 = (s) sVar._prev;
            if (r() != sVar) {
                return;
            }
        } while (!f6016b.compareAndSet(sVar, sVar2, this));
        if (w()) {
            sVar.o(null);
        }
    }

    public final int B(s sVar, s sVar2, b bVar) {
        f6016b.lazySet(sVar, this);
        a.lazySet(sVar, sVar2);
        bVar.c = sVar2;
        if (a.compareAndSet(this, sVar2, bVar)) {
            return bVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }

    public final void k(s sVar) {
        while (!t().m(sVar, this)) {
        }
    }

    public final boolean m(s sVar, s sVar2) {
        f6016b.lazySet(sVar, this);
        a.lazySet(sVar, sVar2);
        if (!a.compareAndSet(this, sVar2, sVar)) {
            return false;
        }
        sVar.q(sVar2);
        return true;
    }

    public final boolean n(s sVar) {
        f6016b.lazySet(sVar, this);
        a.lazySet(sVar, this);
        while (r() == this) {
            if (a.compareAndSet(this, this, sVar)) {
                sVar.q(this);
                return true;
            }
        }
        return false;
    }

    public final Object r() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof a0)) {
                return obj;
            }
            ((a0) obj).c(this);
        }
    }

    public final s s() {
        return r.b(r());
    }

    public final s t() {
        s sVarO = o(null);
        return sVarO == null ? p((s) this._prev) : sVarO;
    }

    public String toString() {
        return new kotlin.u.d.s(this) { // from class: kotlinx.coroutines.internal.s.d
            @Override // kotlin.reflect.f
            public Object get() {
                return s0.a(this.f5852b);
            }
        } + '@' + s0.b(this);
    }

    public final void u() {
        ((b0) r()).a.v();
    }

    public final void v() {
        s sVar = this;
        while (true) {
            Object objR = sVar.r();
            if (!(objR instanceof b0)) {
                sVar.o(null);
                return;
            }
            sVar = ((b0) objR).a;
        }
    }

    public boolean w() {
        return r() instanceof b0;
    }

    public boolean x() {
        return z() == null;
    }

    public final s y() {
        while (true) {
            s sVar = (s) r();
            if (sVar == this) {
                return null;
            }
            if (sVar.x()) {
                return sVar;
            }
            sVar.u();
        }
    }

    public final s z() {
        Object objR;
        s sVar;
        do {
            objR = r();
            if (objR instanceof b0) {
                return ((b0) objR).a;
            }
            if (objR == this) {
                return (s) objR;
            }
            sVar = (s) objR;
        } while (!a.compareAndSet(this, objR, sVar.A()));
        sVar.o(null);
        return null;
    }
}
