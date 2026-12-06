package kotlinx.coroutines.channels;

import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
final class p<E> extends f<E> implements q<E> {
    public p(kotlin.t.g gVar, e<E> eVar) {
        super(gVar, eVar, true, true);
    }

    @Override // kotlinx.coroutines.a
    protected void N0(Throwable th, boolean z) {
        if (Q0().h(th) || z) {
            return;
        }
        l0.a(getContext(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.a
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public void O0(kotlin.q qVar) {
        w.a.a(Q0(), null, 1, null);
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.g2, kotlinx.coroutines.z1
    public boolean a() {
        return super.a();
    }
}
