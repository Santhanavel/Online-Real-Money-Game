package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
public class q extends s {
    public final boolean C() {
        return r() == this;
    }

    public final Void D() {
        throw new IllegalStateException("head cannot be removed".toString());
    }

    @Override // kotlinx.coroutines.internal.s
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.internal.s
    public /* bridge */ /* synthetic */ boolean x() {
        D();
        throw null;
    }
}
