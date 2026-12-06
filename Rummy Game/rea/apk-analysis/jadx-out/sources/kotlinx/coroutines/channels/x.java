package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public class x<E> extends v {
    private final E d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.n<kotlin.q> f5892e;

    /* JADX WARN: Multi-variable type inference failed */
    public x(E e2, kotlinx.coroutines.n<? super kotlin.q> nVar) {
        this.d = e2;
        this.f5892e = nVar;
    }

    @Override // kotlinx.coroutines.channels.v
    public void C() {
        this.f5892e.y(kotlinx.coroutines.p.a);
    }

    @Override // kotlinx.coroutines.channels.v
    public E D() {
        return this.d;
    }

    @Override // kotlinx.coroutines.channels.v
    public void E(l<?> lVar) {
        kotlinx.coroutines.n<kotlin.q> nVar = this.f5892e;
        kotlin.l.a aVar = kotlin.l.a;
        Object objA = kotlin.m.a(lVar.K());
        kotlin.l.a(objA);
        nVar.resumeWith(objA);
    }

    @Override // kotlinx.coroutines.channels.v
    public e0 F(kotlinx.coroutines.internal.s.c cVar) {
        Object objD = this.f5892e.d(kotlin.q.a, cVar == null ? null : cVar.a);
        if (objD == null) {
            return null;
        }
        if (r0.a()) {
            if (!(objD == kotlinx.coroutines.p.a)) {
                throw new AssertionError();
            }
        }
        if (cVar == null) {
            return kotlinx.coroutines.p.a;
        }
        cVar.d();
        throw null;
    }

    @Override // kotlinx.coroutines.internal.s
    public String toString() {
        return s0.a(this) + '@' + s0.b(this) + '(' + D() + ')';
    }
}
