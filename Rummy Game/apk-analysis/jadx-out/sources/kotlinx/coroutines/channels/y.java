package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.z;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class y<E> extends x<E> {
    public final kotlin.u.c.l<E, kotlin.q> f;

    /* JADX WARN: Multi-variable type inference failed */
    public y(E e2, kotlinx.coroutines.n<? super kotlin.q> nVar, kotlin.u.c.l<? super E, kotlin.q> lVar) {
        super(e2, nVar);
        this.f = lVar;
    }

    @Override // kotlinx.coroutines.channels.v
    public void G() {
        z.b(this.f, D(), this.f5892e.getContext());
    }

    @Override // kotlinx.coroutines.internal.s
    public boolean x() {
        if (!super.x()) {
            return false;
        }
        G();
        return true;
    }
}
