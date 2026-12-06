package kotlinx.coroutines.g3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.q;
import kotlin.t.j.a.h;
import kotlin.u.c.l;
import kotlin.u.d.m;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o;
import kotlinx.coroutines.p;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Object, kotlinx.coroutines.g3.b>] */
/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements kotlinx.coroutines.g3.b {
    static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_state");
    volatile /* synthetic */ Object _state;

    /* JADX INFO: compiled from: Mutex.kt */
    private final class a extends b {
        private final n<q> f;

        /* JADX INFO: renamed from: kotlinx.coroutines.g3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Mutex.kt */
        static final class C0347a extends m implements l<Throwable, q> {
            final /* synthetic */ c a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f5997b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0347a(c cVar, a aVar) {
                super(1);
                this.a = cVar;
                this.f5997b = aVar;
            }

            public final void a(Throwable th) {
                this.a.b(this.f5997b.d);
            }

            @Override // kotlin.u.c.l
            public /* bridge */ /* synthetic */ q invoke(Throwable th) {
                a(th);
                return q.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, n<? super q> nVar) {
            super(c.this, obj);
            this.f = nVar;
        }

        @Override // kotlinx.coroutines.g3.c.b
        public void C() {
            this.f.y(p.a);
        }

        @Override // kotlinx.coroutines.g3.c.b
        public boolean E() {
            return D() && this.f.k(q.a, null, new C0347a(c.this, this)) != null;
        }

        @Override // kotlinx.coroutines.internal.s
        public String toString() {
            return "LockCont[" + this.d + ", " + this.f + "] for " + c.this;
        }
    }

    /* JADX INFO: compiled from: Mutex.kt */
    private abstract class b extends s implements f1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f5998e = AtomicIntegerFieldUpdater.newUpdater(b.class, "isTaken");
        public final Object d;
        private volatile /* synthetic */ int isTaken = 0;

        public b(c cVar, Object obj) {
            this.d = obj;
        }

        public abstract void C();

        public final boolean D() {
            return f5998e.compareAndSet(this, 0, 1);
        }

        public abstract boolean E();

        @Override // kotlinx.coroutines.f1
        public final void dispose() {
            x();
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.g3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Mutex.kt */
    private static final class C0348c extends kotlinx.coroutines.internal.q {
        public Object d;

        public C0348c(Object obj) {
            this.d = obj;
        }

        @Override // kotlinx.coroutines.internal.s
        public String toString() {
            return "LockedQueue[" + this.d + ']';
        }
    }

    /* JADX INFO: compiled from: Mutex.kt */
    private static final class d extends kotlinx.coroutines.internal.d<c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0348c f5999b;

        public d(C0348c c0348c) {
            this.f5999b = c0348c;
        }

        @Override // kotlinx.coroutines.internal.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(c cVar, Object obj) {
            c.a.compareAndSet(cVar, this, obj == null ? kotlinx.coroutines.g3.d.f6002e : this.f5999b);
        }

        @Override // kotlinx.coroutines.internal.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(c cVar) {
            if (this.f5999b.C()) {
                return null;
            }
            return kotlinx.coroutines.g3.d.a;
        }
    }

    /* JADX INFO: compiled from: Mutex.kt */
    static final class e extends m implements l<Throwable, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f6000b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Object obj) {
            super(1);
            this.f6000b = obj;
        }

        public final void a(Throwable th) {
            c.this.b(this.f6000b);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ q invoke(Throwable th) {
            a(th);
            return q.a;
        }
    }

    public c(boolean z) {
        this._state = z ? kotlinx.coroutines.g3.d.d : kotlinx.coroutines.g3.d.f6002e;
    }

    private final Object c(Object obj, kotlin.t.d<? super q> dVar) {
        o oVarB = kotlinx.coroutines.q.b(kotlin.coroutines.intrinsics.b.c(dVar));
        a aVar = new a(obj, oVarB);
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.g3.a) {
                kotlinx.coroutines.g3.a aVar2 = (kotlinx.coroutines.g3.a) obj2;
                if (aVar2.a != kotlinx.coroutines.g3.d.c) {
                    a.compareAndSet(this, obj2, new C0348c(aVar2.a));
                } else {
                    if (a.compareAndSet(this, obj2, obj == null ? kotlinx.coroutines.g3.d.d : new kotlinx.coroutines.g3.a(obj))) {
                        oVarB.o(q.a, new e(obj));
                        break;
                    }
                }
            } else if (obj2 instanceof C0348c) {
                C0348c c0348c = (C0348c) obj2;
                if (!(c0348c.d != obj)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Already locked by ", obj).toString());
                }
                c0348c.k(aVar);
                if (this._state == obj2 || !aVar.D()) {
                    kotlinx.coroutines.q.c(oVarB, aVar);
                    break;
                }
                aVar = new a(obj, oVarB);
            } else {
                if (!(obj2 instanceof a0)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Illegal state ", obj2).toString());
                }
                ((a0) obj2).c(this);
            }
        }
        Object objV = oVarB.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            h.c(dVar);
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : q.a;
    }

    @Override // kotlinx.coroutines.g3.b
    public Object a(Object obj, kotlin.t.d<? super q> dVar) {
        Object objC;
        return (!d(obj) && (objC = c(obj, dVar)) == kotlin.coroutines.intrinsics.c.d()) ? objC : q.a;
    }

    @Override // kotlinx.coroutines.g3.b
    public void b(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.g3.a) {
                if (obj == null) {
                    if (!(((kotlinx.coroutines.g3.a) obj2).a != kotlinx.coroutines.g3.d.c)) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    kotlinx.coroutines.g3.a aVar = (kotlinx.coroutines.g3.a) obj2;
                    if (!(aVar.a == obj)) {
                        throw new IllegalStateException(("Mutex is locked by " + aVar.a + " but expected " + obj).toString());
                    }
                }
                if (a.compareAndSet(this, obj2, kotlinx.coroutines.g3.d.f6002e)) {
                    return;
                }
            } else if (obj2 instanceof a0) {
                ((a0) obj2).c(this);
            } else {
                if (!(obj2 instanceof C0348c)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Illegal state ", obj2).toString());
                }
                if (obj != null) {
                    C0348c c0348c = (C0348c) obj2;
                    if (!(c0348c.d == obj)) {
                        throw new IllegalStateException(("Mutex is locked by " + c0348c.d + " but expected " + obj).toString());
                    }
                }
                C0348c c0348c2 = (C0348c) obj2;
                s sVarY = c0348c2.y();
                if (sVarY == null) {
                    d dVar = new d(c0348c2);
                    if (a.compareAndSet(this, obj2, dVar) && dVar.c(this) == null) {
                        return;
                    }
                } else {
                    b bVar = (b) sVarY;
                    if (bVar.E()) {
                        Object obj3 = bVar.d;
                        if (obj3 == null) {
                            obj3 = kotlinx.coroutines.g3.d.f6001b;
                        }
                        c0348c2.d = obj3;
                        bVar.C();
                        return;
                    }
                }
            }
        }
    }

    public boolean d(Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof kotlinx.coroutines.g3.a) {
                if (((kotlinx.coroutines.g3.a) obj2).a != kotlinx.coroutines.g3.d.c) {
                    return false;
                }
                if (a.compareAndSet(this, obj2, obj == null ? kotlinx.coroutines.g3.d.d : new kotlinx.coroutines.g3.a(obj))) {
                    return true;
                }
            } else {
                if (obj2 instanceof C0348c) {
                    if (((C0348c) obj2).d != obj) {
                        return false;
                    }
                    throw new IllegalStateException(kotlin.u.d.l.l("Already locked by ", obj).toString());
                }
                if (!(obj2 instanceof a0)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Illegal state ", obj2).toString());
                }
                ((a0) obj2).c(this);
            }
        }
    }

    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof kotlinx.coroutines.g3.a) {
                return "Mutex[" + ((kotlinx.coroutines.g3.a) obj).a + ']';
            }
            if (!(obj instanceof a0)) {
                if (!(obj instanceof C0348c)) {
                    throw new IllegalStateException(kotlin.u.d.l.l("Illegal state ", obj).toString());
                }
                return "Mutex[" + ((C0348c) obj).d + ']';
            }
            ((a0) obj).c(this);
        }
    }
}
