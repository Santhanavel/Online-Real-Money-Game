package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.g2;

/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
public class f<E> extends kotlinx.coroutines.a<kotlin.q> implements e<E> {
    private final e<E> c;

    public f(kotlin.t.g gVar, e<E> eVar, boolean z, boolean z2) {
        super(gVar, z, z2);
        this.c = eVar;
    }

    @Override // kotlinx.coroutines.g2
    public void Q(Throwable th) {
        CancellationException cancellationExceptionF0 = g2.F0(this, th, null, 1, null);
        this.c.b(cancellationExceptionF0);
        O(cancellationExceptionF0);
    }

    protected final e<E> Q0() {
        return this.c;
    }

    @Override // kotlinx.coroutines.g2, kotlinx.coroutines.z1, kotlinx.coroutines.channels.s
    public final void b(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(T(), null, this);
        }
        Q(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.s
    public Object e() {
        return this.c.e();
    }

    @Override // kotlinx.coroutines.channels.s
    public Object g(kotlin.t.d<? super h<? extends E>> dVar) {
        Object objG = this.c.g(dVar);
        kotlin.coroutines.intrinsics.c.d();
        return objG;
    }

    @Override // kotlinx.coroutines.channels.w
    public boolean h(Throwable th) {
        return this.c.h(th);
    }

    @Override // kotlinx.coroutines.channels.w
    public void r(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        this.c.r(lVar);
    }

    @Override // kotlinx.coroutines.channels.w
    public Object t(E e2) {
        return this.c.t(e2);
    }

    @Override // kotlinx.coroutines.channels.w
    public Object u(E e2, kotlin.t.d<? super kotlin.q> dVar) {
        return this.c.u(e2, dVar);
    }

    @Override // kotlinx.coroutines.channels.w
    public boolean v() {
        return this.c.v();
    }
}
