package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l<E> extends v implements t<E> {
    public final Throwable d;

    public l(Throwable th) {
        this.d = th;
    }

    @Override // kotlinx.coroutines.channels.v
    public void C() {
    }

    @Override // kotlinx.coroutines.channels.v
    public /* bridge */ /* synthetic */ Object D() {
        I();
        return this;
    }

    @Override // kotlinx.coroutines.channels.v
    public void E(l<?> lVar) {
        if (r0.a()) {
            throw new AssertionError();
        }
    }

    @Override // kotlinx.coroutines.channels.v
    public e0 F(kotlinx.coroutines.internal.s.c cVar) {
        e0 e0Var = kotlinx.coroutines.p.a;
        if (cVar == null) {
            return e0Var;
        }
        cVar.d();
        throw null;
    }

    public l<E> H() {
        return this;
    }

    public l<E> I() {
        return this;
    }

    public final Throwable J() {
        Throwable th = this.d;
        return th == null ? new ClosedReceiveChannelException("Channel was closed") : th;
    }

    public final Throwable K() {
        Throwable th = this.d;
        return th == null ? new ClosedSendChannelException("Channel was closed") : th;
    }

    @Override // kotlinx.coroutines.channels.t
    public /* bridge */ /* synthetic */ Object b() {
        H();
        return this;
    }

    @Override // kotlinx.coroutines.channels.t
    public void h(E e2) {
    }

    @Override // kotlinx.coroutines.channels.t
    public e0 i(E e2, kotlinx.coroutines.internal.s.c cVar) {
        e0 e0Var = kotlinx.coroutines.p.a;
        if (cVar == null) {
            return e0Var;
        }
        cVar.d();
        throw null;
    }

    @Override // kotlinx.coroutines.internal.s
    public String toString() {
        return "Closed@" + s0.b(this) + '[' + this.d + ']';
    }
}
